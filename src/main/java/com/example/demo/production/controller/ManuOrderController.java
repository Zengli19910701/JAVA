package com.example.demo.production.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.basic.service.BasProjectService;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.basic.service.BaseDeptService;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.model.ManuApartsModel;
import com.example.demo.production.model.ManuOrderModel;
import com.example.demo.production.model.PlanOrderModel;
import com.example.demo.production.service.ManuOrderService;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.production.service.PlanOrderService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/manuOrder")
public class ManuOrderController {

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private BaseDeptService basDeptsvr;

    @Autowired
    private BasProcessService basProcessSvr;

    @Autowired
    private ManuOrderService manuOrderSvr;

    @Autowired
    private PlanOrderService planOrderSvr;

    @Autowired
    private BasSingleinfoService basSingleSvr;

    @Autowired
    private ManuProcessService manuProcessSvr;

    @Autowired
    private ISecurity iSecurity;

    //MES单件 基础数据-单件信息BAS_SINGLEINFO
    @Autowired
    private BasSingleinfoService basSingleinfoService;
    //ERP条码关系对照表 库房管理-物料条码信息ST_MATERIALQCODE
    @Autowired
    private MaterialQCodeService materialQCodeService;

    @Autowired
    private IAceCode iAceCode;


    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    //获取生产订单列表-按部门隔离
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        JSONObject searchObject = JSONObject.parseObject(search);
        String btflag = "0";
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        Page<ManuOrderModel> page = new Page<>(current, size);
        Map<String, Object> maplist = new HashMap<>();

        //判断是否管理员角色
        if (iSecurity.hasRoleByRoleCode("admin")) {
            btflag = "1";
            IPage<ManuOrderModel> pageList = manuOrderSvr.getManuOrderListadmin(page, searchObject);
            maplist.put("btflag", btflag);
            maplist.put("page", pageList);
            return R.ok().put("maplist", maplist);
        } else {
            IPage<ManuOrderModel> pageList = manuOrderSvr.getManuOrderList(page, searchObject, deptCode);
            maplist.put("btflag", btflag);
            maplist.put("page", pageList);
            return R.ok().put("maplist", maplist);
//            return R.ok().put("page", pageList);
        }
    }

    //获取单个生产订单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ManuOrderModel manuOrder = manuOrderSvr.getManuOrderByID(id);
        return R.ok().put("instance", manuOrder);
    }

    //生产订单拆单 已计划不允许拆单
    @RequestMapping(value = "/takeApart", method = RequestMethod.GET)
    public R takeApart(@RequestParam(value = "id") String id,
                       @RequestParam(value = "size", defaultValue = "1") Integer size
    ) {
        ManuOrder yoder = manuOrderSvr.getById(id);
        if (yoder == null) {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        } else {
            //校验
            QueryWrapper<ManuProcess> mpwrap = new QueryWrapper<>();
            mpwrap.eq("ol_codice", yoder.getOlCodice());
            List<ManuProcess> mpList = manuProcessSvr.list(mpwrap);
            if (mpList != null) {
                for (int i = 0; i < mpList.size(); i++) {
                    ManuProcess mp = mpList.get(i);
                    int numLastatus = Integer.parseInt(mp.getLaStatus());
                    if (numLastatus > 5) {
                        return R.error().put("msg", "任务已领取，不允许拆单。");
                    }
                }
            }

            //拆单
            String rcId = yoder.getRcId();
            QueryWrapper<ManuOrder> mowrapper = new QueryWrapper<>();
            mowrapper.eq("rc_id", rcId);
            int mocun = manuOrderSvr.count(mowrapper);
            //新增生产订单的单据编号+_02的生产订单，数量为原数量-拆单数量
            ManuOrder manuOrder = new ManuOrder();
            //设置ID
            //manuOrder.setId(UUID.randomUUID().toString().replace("-","").toLowerCase());
            manuOrder.setRcId(rcId);
            manuOrder.setOlCodice(yoder.getOlCodice() + "_02");
            manuOrder.setOlDtinprv(yoder.getOlDtinprv());
            manuOrder.setOlDtfiprv(yoder.getOlDtfiprv());
            manuOrder.setOlQta(yoder.getOlQta() - size);
            manuOrder.setOlDesodl(yoder.getOlDesodl());
            manuOrder.setOlStatus(yoder.getOlStatus());
            manuOrder.setCreateDate(new Date());
            manuOrder.setArCodice(yoder.getArCodice());
            manuOrder.setToCodice(yoder.getToCodice());
            manuOrder.setIsValue(yoder.getIsValue());
            manuOrder.setLockoutFlag(yoder.getLockoutFlag());
            manuOrder.setBatchno(yoder.getBatchno());
            manuOrder.setSx(mocun + 1);
            if (manuOrderSvr.save(manuOrder)) {
                //更新当前生产订单的单据编号+_01，数量更新为拆单数量
                ManuOrder mo = manuOrderSvr.getById(id);
                if (mo != null) {
                    double qta = mo.getOlQta();
                    String olCodice = mo.getOlCodice() == null ? "" : mo.getOlCodice();
                    //更新单件信息表的批次和顺序号
                    changeSingleInfo(olCodice, size);
                    //拆分派工任务信息
                    apartManuProcess(olCodice, size, qta);

                    mo.setOlQta(size);
                    mo.setOlCodice(mo.getOlCodice().concat("_01"));
                    mo.setSx(mocun);
                    manuOrderSvr.updateById(mo);
                }
                return R.ok();
            } else {
                return R.error().put("msg", "新增订单失败，请稍后再试或联系管理员。");
            }
        }

    }

    @RequestMapping(value = "supplementOrder", method = RequestMethod.GET)
    public R supplementOrder(@RequestParam(value = "params") String params,
                             @RequestParam(value = "userId") String userId,
                             @RequestParam(value = "badqty") String badqty) {
        JSONObject js_infos = JSONObject.parseObject(params);
        String rcId = js_infos.get("rcId").toString();
        PlanOrderModel planOrderModel = planOrderSvr.getPlanOrderByID(rcId);
        String seq = planOrderSvr.getMaxSeq(planOrderModel.getProjectno());
        if (seq == null)
            seq = "1";
        String arcodice = planOrderModel.getArcodice();
        PlanOrder planOrder = planOrderSvr.getOne(new QueryWrapper<PlanOrder>().eq("PROJECTNO", planOrderModel.getProjectno()).eq("ARCODICE", arcodice)
                .notLike("SCNUM", "BT").orderByDesc("CREATETIME"));
        //PlanOrderModel planOrder = planOrderSvr.getTopPlanOrder(planOrderModel.getProjectno(), arcodice);
        if (planOrder == null)
            return R.error("计划订单不存在！");
        String newrccodice = "BT" + planOrder.getScnum() + "_0" + seq;
        String oldrcId = planOrder.getId();
        //String oldqty=String.valueOf(planOrder.getQty());
        ManuOrder manuOrder = manuOrderSvr.getOne(new QueryWrapper<ManuOrder>().eq("RC_ID", oldrcId));
        String oldolcodice = manuOrder.getOlCodice();
        //新增订单
        PlanOrder newplanOrder = planOrder;
        String newrcid = UUID.randomUUID().toString();
        newplanOrder.setId(newrcid);
        newplanOrder.setSeq(Integer.parseInt(seq));
        newplanOrder.setQty(Float.valueOf(badqty));
        newplanOrder.setScnum(newrccodice);
        newplanOrder.setYxj("0");
        newplanOrder.setSourcetype("不合格补投");
        planOrderSvr.save(newplanOrder);
        String newolcodice = newrccodice + "_01";
        //新增单件
        for (int i = 1; i <= Integer.parseInt(badqty); i++) {
            //新增单件表信息
            List<BasSingleinfo> listSingle = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().like("ol_codice", newolcodice)
                    .eq("orderno", i));
            if (listSingle.size() == 0) {
                //获取单件编号
                String singleNo = iAceCode.getNextNum("znzz-szf-a", "singleInfos");
                BasSingleinfo basSingleinfo = new BasSingleinfo();
                basSingleinfo.setOlCodice(newolcodice);
                basSingleinfo.setOrderno(i);
                basSingleinfo.setIsVaild("1");
                basSingleinfo.setSingleNo("P" + singleNo);
                basSingleinfoService.save(basSingleinfo);

                //条码对照表
                MaterialQCode materialQCode = new MaterialQCode();
                materialQCode.setMNo(arcodice);
                materialQCode.setMNum(planOrder.getArudm());
                materialQCode.setMName(planOrder.getArdesart());
                materialQCode.setCoCodice(planOrder.getProjectno());
                materialQCode.setCoDescom(planOrder.getProjectname());
                materialQCode.setCreateDate(new Date());
                materialQCode.setErpCode("P" + singleNo);
                materialQCode.setArCodice(arcodice);
                materialQCode.setPartname(planOrder.getArdesart());
                materialQCode.setQty("1");
                materialQCode.setOlCodice(newolcodice);
                materialQCode.setPici(planOrder.getBatchno());
                materialQCode.setDept(planOrder.getDeptname());
                materialQCode.setQrcontent("P" + singleNo);
                materialQCode.setQrtype("P");
                materialQCode.setQrtime(new Date());
                materialQCodeService.save(materialQCode);
            }
        }
        //更新批次
        ManuOrder newmanuOrder = manuOrder;
        String newolid = UUID.randomUUID().toString();
        newmanuOrder.setOlId(newolid);
        newmanuOrder.setOlCodice(newolcodice);
        newmanuOrder.setRcId(newrcid);
        newmanuOrder.setOlQta(Float.valueOf(badqty));
        newmanuOrder.setOlDesodl(newolcodice);
        newmanuOrder.setOlStatus("05");
        newmanuOrder.setCreateDate(new Date());
        manuOrderSvr.save(newmanuOrder);
        try {
            //更新任务
            manuOrderSvr.insOrderJobs(newolcodice, badqty, oldolcodice);
            //更新BOM
            manuOrderSvr.insBom(badqty, newolcodice, oldolcodice);
            //更新工序工装
            manuOrderSvr.insLafafm(userId, newolcodice, oldolcodice);
            //更新工序检验
            manuOrderSvr.insLapartOpInfo(newolcodice, oldolcodice);
        } catch (Exception ex) {
            return R.error(ex.getMessage());
        }
        return R.ok("新增成功，新生产订单号：" + newolcodice);
    }

    //根据批次号，将单件信息表中的记录更新拆单后的批次号及顺序号
    private void changeSingleInfo(String olCodice, int size) {
        QueryWrapper<BasSingleinfo> bswrap = new QueryWrapper<>();
        bswrap.eq("ol_codice", olCodice).orderByAsc("orderno");
        List<BasSingleinfo> bsList = basSingleSvr.list(bswrap);
        if (bsList != null) {
            for (int i = 0; i < bsList.size(); i++) {
                BasSingleinfo bs = bsList.get(i);
                if (i < size) {//前段加后缀_01
                    bs.setOlCodice(bs.getOlCodice().concat("_01"));
                } else {//后端后缀加_02,orderno从1开始
                    bs.setOlCodice(bs.getOlCodice().concat("_02"));
                    bs.setOrderno(i - size + 1);
                }
                basSingleSvr.updateById(bs);
            }
        }
    }

    //根据批次号，拆分派工任务信息
    private void apartManuProcess(String olCodice, int size, double qta) {
        QueryWrapper<ManuProcess> mpwrap = new QueryWrapper<>();
        mpwrap.eq("ol_codice", olCodice);
        List<ManuProcess> mplist = manuProcessSvr.list(mpwrap);
        //原任务批次号+“_01”，数量设置为size 新任务批次号+"_02",数量设置为原数量-size
        for (int i = 0; i < mplist.size(); i++) {
            ManuProcess mp = mplist.get(i);
            ManuProcess newmp = mplist.get(i);

            mp.setOlCodice(olCodice.concat("_01"));
            mp.setLaQntprv(size);
            manuProcessSvr.updateById(mp);

            String uuid = UUID.randomUUID().toString().replace("-", "");
            newmp.setLaId(uuid);
            newmp.setOlCodice(olCodice.concat("_02"));
            newmp.setLaQntprv(qta - size);
            manuProcessSvr.save(newmp);
        }

    }

    //手动新增生产订单
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody String info) throws ParseException {
        JSONObject js_infos = JSONObject.parseObject(info);
        JSONObject js_dataform = js_infos.getJSONObject("dataform");
        if (js_infos != null) {
            //获取当前登录人的部门信息
            String docid = securityUtils.getCurrentUser().getPersonDocId();
            BasDepartment basdept = basDeptsvr.getDeptInfoByCode(docid);
            String deptCode = basdept.getCode();

            String olCodice = js_dataform.getString("olCodice");
            String newolCodice = olCodice.concat("_01");
            String prono = js_dataform.getString("projectno");
            String proname = js_dataform.getString("projectname");
            String olNote = js_dataform.getString("olNote");
            List<Object> manuOrder = manuOrderSvr.listObjs(new QueryWrapper<ManuOrder>().eq("ol_codice", olCodice));
            if (manuOrder.size() > 0) {
                return R.error().put("info", "生产订单编码已存在 不可重复使用");
            } else {
                //转换零件数组
                JSONArray dataLJArray = js_dataform.getJSONArray("dataListlj");
                //派工任务工艺信息
                JSONArray dataArray = js_dataform.getJSONArray("dataList");
                for (int i = 0; i < dataLJArray.size(); i++) {
                    //遍历数组，筛选需要新增的数据
                    JSONObject dtLJ = dataLJArray.getJSONObject(i);
                    String isnewlj = dtLJ.getString("isnew");
                    int olQta = dtLJ.getIntValue("qty");
                    String oldolcodice = dtLJ.getString("olcodice");
                    //先判断零件是否是新增的
                    if (isnewlj.equals("1")) {
                        String arudm = dtLJ.getString("arudm");
                        String ardesart = dtLJ.getString("ardesart");
                        String arcodice = dtLJ.getString("arcodice");

                        String jhq = dtLJ.getString("codtconfprv");
                        Date d_jhq = sdf.parse(jhq);

                        //先写计划订单
                        PlanOrder po = new PlanOrder();
                        String spoId = UUID.randomUUID().toString().replace("-", "").toLowerCase();
                        po.setId(spoId);
                        po.setSeq(1);
                        po.setProjectno(prono);
                        po.setProjectname(proname);

                        po.setCodtconfprv(d_jhq);
                        po.setScnum(oldolcodice.substring(0, oldolcodice.indexOf("_")));
                        po.setBomorder("");
                        po.setArcodice(arcodice);

                        po.setArudm(arudm);
                        po.setArdesart(ardesart);
                        po.setQty(olQta);
                        po.setWeights(1);

                        po.setDeptname(deptCode);
                        po.setYxj("0");
                        po.setBatchno("");
                        po.setRemarks(olNote);

                        po.setSourcetype("手工新增");
                        po.setOrgnum(oldolcodice.substring(0, oldolcodice.indexOf("_")));
                        po.setStatus("2");

                        if (planOrderSvr.save(po)) {
                            //计划订单新增成功后，新增生产订单
                            ManuOrder mo = new ManuOrder();
                            mo.setOlId(UUID.randomUUID().toString().replace("-", "").toLowerCase());
                            mo.setRcId(spoId);
                            mo.setOlCodice(oldolcodice);

                            mo.setOlQta(olQta);
                            mo.setOlDesodl(oldolcodice.substring(0, oldolcodice.indexOf("_")));
                            mo.setOlStatus("05");

                            mo.setCreateDate(new Date());
                            mo.setOlNote(olNote);
                            mo.setArCodice(arcodice);
                            mo.setToCodice("1");

                            mo.setBatchno("");

                            if (manuOrderSvr.save(mo)) {
                                for (int j = 0; j < dataArray.size(); j++) {
                                    //遍历任务，筛选出需要新增的信息
                                    JSONObject dt = dataArray.getJSONObject(j);

                                    String isnew = dt.getString("isnew");
                                    //判断工艺是否有新增的
                                    if (isnew.equals("1")) {
                                        String sequence = dt.getString("sequence");
                                        String processnum = dt.getString("processnum");
                                        String processname = basProcessSvr.getMcByNum(processnum);
                                        String deptnum = dt.getString("deptnum").concat("00");
                                        String wcnum = dt.getString("wcnum");
                                        double degs = dt.getDouble("degs");

                                        ManuProcess mp = new ManuProcess();
                                        mp.setOlCodice(oldolcodice);
                                        mp.setLaCodseq(sequence);
                                        mp.setOpCodice(processnum);
                                        mp.setOpname(processname);

                                        mp.setClCodice(wcnum);
                                        mp.setLaQntprv(olQta);
                                        mp.setLaStatus("05");
                                        mp.setDepartmentno(deptnum);

                                        mp.setLaQntbch(olQta);
                                        mp.setCpIsKey("0");
                                        mp.setCpRaReTime(0);
                                        mp.setCpRaTime(degs);

                                        mp.setCpPcReTime(0);
                                        mp.setCpPcTime(degs);
                                        mp.setCpFlag("工序");
                                        mp.setCpSynergic("");
                                        manuProcessSvr.save(mp);
                                    }
                                }
                            }
                        } else {
                            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                        }
                    } else {//零件没有新增，判断工艺是否有新增
                        for (int j = 0; j < dataArray.size(); j++) {
                            //遍历任务，筛选出需要新增的信息
                            JSONObject dt = dataArray.getJSONObject(j);

                            String isnew = dt.getString("isnew");
                            if (isnew.equals("1")) {
                                String sequence = dt.getString("sequence");
                                String processnum = dt.getString("processnum");
                                String processname = basProcessSvr.getMcByNum(processnum);
                                String deptnum = dt.getString("deptnum").concat("00");
                                String wcnum = dt.getString("wcnum");
                                double degs = dt.getDouble("degs");

                                ManuProcess mp = new ManuProcess();
                                mp.setOlCodice(oldolcodice);
                                mp.setLaCodseq(sequence);
                                mp.setOpCodice(processnum);
                                mp.setOpname(processname);

                                mp.setClCodice(wcnum);
                                mp.setLaQntprv(olQta);
                                mp.setLaStatus("05");
                                mp.setDepartmentno(deptnum);

                                mp.setLaQntbch(olQta);
                                mp.setCpIsKey("0");
                                mp.setCpRaReTime(0);
                                mp.setCpRaTime(degs);

                                mp.setCpPcReTime(0);
                                mp.setCpPcTime(degs);
                                mp.setCpFlag("工序");
                                mp.setCpSynergic("");
                                manuProcessSvr.save(mp);
                            }
                        }
                    }
                }
                return R.ok().put("info", "保存成功。");
            }
        } else {
            return R.error().put("info", "保存失败，传输数据解析失败。");
        }

    }

    //获取所有工序，所有部门信息
    @RequestMapping(value = "/getGxDeptList", method = RequestMethod.GET)
    public R getGxDeptList() {
        Map<String, Object> map = new HashMap<>();
        //获取所有工序信息
        List<BasProcess> bplist = basProcessSvr.getAllProcess();
        map.put("bplist", bplist);
        //获取所有部门信息
        List<BasDepartment> bdlist = basDeptsvr.getAlldepts();
        map.put("bdlist", bdlist);

        return R.ok().put("map", map);
    }

    //根据项目信息获取生产订单中所有零件信息
    @RequestMapping(value = "/getApartByPro", method = RequestMethod.GET)
    public R getApartByPro(@RequestParam(value = "pronum") String pronum) {
        List<ManuApartsModel> malist = manuOrderSvr.getApartByProject(pronum);
        return R.ok().put("dtlist", malist);
    }
}
