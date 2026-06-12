package com.example.demo.production.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aspose.slides.internal.z.r;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.basic.entity.*;
import com.example.demo.basic.model.BasDeviceModel;
import com.example.demo.basic.model.BasWorkcenterModel;
import com.example.demo.basic.service.*;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.model.ManuApartGYModel;
import com.example.demo.production.model.ManuProcessModel;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.production.util.EditDate;
import com.example.demo.station.entity.WsProRep;
import com.example.demo.station.service.WsProRepService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.entity.MesDispatch;
import com.example.demo.storage.entity.MesDispatchInfo;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.storage.service.MesDispatchInfoService;
import com.example.demo.storage.service.MesDispatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/manuProcess")
public class ManuProcessController {
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ManuProcessService manuProcessSvr;

    @Autowired
    private BasWcDeviceService basWcDeviceService;

    @Autowired
    private BaseDeptService basDeptsvr;

    @Autowired
    private BasSingleinfoService basSingleinfoSvr;

    @Autowired
    private IAceCode iAceCode;

    @Autowired
    private BasWorkcenterService basWCsvr;

    @Autowired
    private BasTestgroupService ckCsvr;

    @Autowired
    private WsProRepService wsProRepSvr;

    @Autowired
    private MesDispatchService mesDispatchSvr;

    @Autowired
    private MesDispatchInfoService mesDispatchInfoSvr;

    @Autowired
    private MaterialQCodeService materialQCodeSvr;

    @Autowired
    private BasDeviceService basDeviceSvr;

    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");

    //获取生产订单列表
    @RequestMapping(value = "/getAll",method = RequestMethod.GET)
    public R listAll(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        JSONObject searchObject = JSONObject.parseObject(search);
        //获取当前查询的部门信息
        String deptName = searchObject.getString("dept");
        //
        String deptCode="";
        if(deptName!=null&&!deptName.isEmpty())
        {
            BasDepartment basdept =  basDeptsvr.getDeptInfoByDtName(deptName);
            if(basdept!=null)
            {
                deptCode = basdept.getCode().concat("00");
            }
            else
            {
                deptCode="+";
            }
        }

        Page<ManuProcessModel> page = new Page<>(current, size);
        IPage<ManuProcessModel> pageList = manuProcessSvr.getAllManuProcessList(page,searchObject,deptCode);
        return R.ok().put("page", pageList);
    }

    //获取生产订单列表 --按部门隔离
    @RequestMapping(method = RequestMethod.GET)
    public R listByDept(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        JSONObject searchObject = JSONObject.parseObject(search);
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        Page<ManuProcessModel> page = new Page<>(current, size);
        IPage<ManuProcessModel> pageList = manuProcessSvr.getManuProcessList(page,searchObject,deptCode);
        return R.ok().put("page", pageList);
    }

    //获取单个生产订单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ManuProcessModel manuProcess = manuProcessSvr.getManuProcessByID(id);
        return R.ok().put("instance", manuProcess);
    }

    //保存工作中心，设备信息
    @RequestMapping(value = "/upWcDevInfo", method = RequestMethod.GET)
    public R takeApartWcDev(@RequestParam(value = "id") String id,
                       @RequestParam(value = "devid") String devnum,
                       @RequestParam(value = "wcno") String wcno)
    {
        ManuProcess manuProcess = manuProcessSvr.getById(id);
        if(manuProcess!=null)
        {
            try
            {
                String dname="";
                QueryWrapper<BasDevice> bdwrap =new QueryWrapper<>();
                bdwrap.eq("deviceid",devnum);
                BasDeviceModel bd = basDeviceSvr.getDevinfoByNum(devnum);
                if(bd!=null)
                {
                    dname=bd.getFname();
                }
                manuProcess.setMaCodice(devnum);
                manuProcess.setDevname(dname);
                manuProcess.setClCodice(wcno);
                if(manuProcessSvr.updateById(manuProcess))
                {
                    return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
                } else {
                    return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                }

            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }
        }

        return R.error(InternationUtils.getInternationalMsg(id+"无此记录，无法更新"));
    }

    //保存计划开工时间，计划完工时间，检验组，备注信息
    @RequestMapping(value = "/upTimeInfo", method = RequestMethod.GET)
    public R takeApartTime(@RequestParam(value = "id") String id,
                           @RequestParam(value = "planstime") String planstime,
                           @RequestParam(value = "planetime") String planetime,
                           @RequestParam(value = "ckno") String ckno,
                           @RequestParam(value = "remark") String remark)
    {
        ManuProcess manuProcess = manuProcessSvr.getById(id);
        if(manuProcess!=null)
        {
            try
            {
                Date scdti = sdf.parse(planstime);
                Date scdtc = sdf.parse(planetime);

                manuProcess.setLaDtinprv(scdti);
                manuProcess.setLaDtfiprv(scdtc);
                manuProcess.setCheckGroup(ckno);
                manuProcess.setBz(remark);

                if(manuProcessSvr.updateById(manuProcess))
                {
                    return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
                } else {
                    return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                }

            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }

        }
        return R.error(InternationUtils.getInternationalMsg(id+",无此记录，无法更新"));
    }

    //根据设备信息，查询已派工或开工任务的该设备占用时间
    @RequestMapping(value = "/getSETimeByDev", method = RequestMethod.GET)
    public R getSETimeByDev(@RequestParam(value = "id") String laid,
                            @RequestParam(value = "devid") String devnum)
    {
        //根据设备编号获取设备最后使用时间
        Date etime=manuProcessSvr.getManuProcessByDevnum(laid,devnum);
        Date dt=new Date();
        long l_etime=etime.getTime();
        long l_dt=dt.getTime();
        long diff = l_dt-l_etime; //毫秒 冗余5秒
        //工作时间段 8:00-12:00 13:30-17:30
        if(diff>=0)//该设备没有任务占用或有任务占用，任务结束时间早于当前时间，当前时间+1小时作为计划开始时间,不在工作时间段，则设置起始时间
        {
            int hour=EditDate.getHour(etime);
            int min=EditDate.getMin(etime);
            if(hour<7)
            {//占用结束时间在7点以前，则设置为8点开始
                etime=EditDate.setHMS(etime,8,0,0);
            }
            else if(hour>10&&hour<13)
            {//占用结束时间在11点和12点的，则设置下午13:30开始
                etime=EditDate.setHMS(etime,13,30,0);
            }
            else if(hour>17&&min>29)
            {//占用结束时间在17:30以后的，第二天早上8点开始
                etime=EditDate.addDays(etime,1);
                etime=EditDate.setHMS(etime,8,0,0);
            }else
            {//其他情况，结束时间+1
                etime=EditDate.addHours(dt,1);
            }
        }
        else //有任务占用，任务结束时间晚于当前时间，任务结束时间+1小时作为计划开始时间
        {
            int hour=EditDate.getHour(etime);
            int min=EditDate.getMin(etime);
            if(hour<7)
            {//占用结束时间在7点以前，则设置为8点开始
                etime=EditDate.setHMS(etime,8,0,0);
            }
            else if(hour>10&&hour<13)
            {//占用结束时间在11点和12点的，则设置下午13:30开始
                etime=EditDate.setHMS(etime,13,30,0);
            }
            else if(hour>17&&min>29)
            {//占用结束时间在17:30以后的，第二天早上8点开始
                etime=EditDate.addDays(etime,1);
                etime=EditDate.setHMS(etime,8,0,0);
            }else
            {//其他情况，结束时间+1
                etime=EditDate.addHours(etime,1);
            }
        }

        return R.ok().put("etime",etime);
    }

    //根据任务id，移除当前任务的计划时间
    @RequestMapping(value = "/removeTimeByid", method = RequestMethod.GET)
    public R removeTimeByid(@RequestParam(value = "id") String laid)
    {
        ManuProcess manuProcess = manuProcessSvr.getById(laid);
        if(manuProcess!=null)
        {
            manuProcessSvr.removeTimeById(laid);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg(laid+",无此记录，无法更新"));
    }

    //根据部门编码获取工作中心信息
    @RequestMapping(value = "/wcInfoByDept", method = RequestMethod.GET)
    public R getwcInfoByDept(@RequestParam("deptnum") String deptnum) {
        List<BasWorkcenterModel> wcList = basWCsvr.getWCByDeptNo(deptnum);
        return R.ok().put("wcList",wcList);
    }

    //根据工作中心编码获取设备信息
    @RequestMapping(value = "/devInfoByWC", method = RequestMethod.GET)
    public R getdevInfoByWC(@RequestParam("wcnum") String wcnum) {
        List<BasWcDevice> wcDevList = basWcDeviceService.list(new QueryWrapper<BasWcDevice>().eq("wcno", wcnum));
        return R.ok().put("devlist",wcDevList);
    }

    //获取检验组信息
    @RequestMapping(value = "/ckInfo", method = RequestMethod.GET)
    public R getckInfo() {
        QueryWrapper<BasTestgroup> queryWrapper = new QueryWrapper<BasTestgroup>()
                .select("testgroupno","testgroupname")
                .groupBy("testgroupno","testgroupname")
                .orderByAsc("testgroupno");
        List<BasTestgroup> ckList = ckCsvr.list(queryWrapper);
        return R.ok().put("ckList",ckList);
    }

    //派工
    @RequestMapping(value = "/setPGById", method = RequestMethod.PUT)
    public R setPG(@RequestBody String idList)
    {
        if(idList!=null && !idList.isEmpty())
        {
            JSONObject idObject = JSONObject.parseObject(idList);
            if(idObject!=null)
            {
                JSONArray idArray = idObject.getJSONArray("idList");
                for(int i=0;i<idArray.size();i++)
                {
                    String id = idArray.get(i).toString();
                    ManuProcess manuProcess = manuProcessSvr.getById(id);
                    if(manuProcess!=null)
                    {
                        //计划开工时间晚于当前时间7天以上，则设置为 “已计划”，否则设置为“已派工”
                        String sta = "10";
                        Date stime = manuProcess.getLaDtinprv();
                        Date dt = new Date();
                        long diff = (stime.getTime()-dt.getTime())/(1000*3600*24);
                        if(diff<7)
                        {
                            sta = "15";
                        }
                        manuProcess.setPgstatus("3");
                        manuProcess.setLaStatus(sta);
                        manuProcess.setPaigongren(securityUtils.getCurrentUser().getUserName());
                        String docid = securityUtils.getCurrentUser().getPersonDocId();
                        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
                        if(basdept!=null)
                        {
                            //生成单件表记录
                            /*
                            //派工数量
                            int qty = (int)manuProcess.getLaQntprv();
                            //每个数量生成一个单件码
                            for(int k=0;k<qty;k++)
                            {
                                String singelNo="P"+iAceCode.getNextNum("znzz-szf-a", "singleInfos");
                                BasSingleinfo bs = new BasSingleinfo();
                                bs.setOlCodice(manuProcess.getOlCodice());
                                bs.setSingleNo(singelNo);
                                bs.setOrderno(k+1);
                                bs.setIsVaild("1");
                                basSingleSvr.save(bs);
                            }
                            */

                            //新增一个配送任务，写数据到任务配送表
                            insertDispatch(id,basdept.getCode());
                        }
                        if(!manuProcessSvr.updateById(manuProcess))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                    }
                    else
                    {
                        return R.error(InternationUtils.getInternationalMsg("无此记录id："+id));
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //新增一个配送任务，写数据到任务配送表
    private void insertDispatch(String laid,String deptcode)
    {
        ManuProcess mp = manuProcessSvr.getById(laid);
        if(mp==null) return;
        MesDispatch md=new MesDispatch();
        String id=UUID.randomUUID().toString().replace("-","");
        String psnum= iAceCode.getNextNum("znzz-szf-a", "disPatchCode");
        //获取当前用户登录名
        String usernum=securityUtils.getCurrentUser().getUserName();

        md.setId(id);
        md.setLaId(laid);
        md.setPsCode(psnum);
        md.setCreateman(usernum);
        md.setCreatetime(new Date());

        md.setPsType("YCL");
        md.setIspreview(0);
        md.setLaDtinprv(mp.getLaDtinprv());
        md.setPsrStatus(0);
        md.setDepartment(deptcode);

        if(mesDispatchSvr.save(md))
        {
            //新增分录
            String olCodice=mp.getOlCodice();
            double qyt=mp.getLaQntprv();
            QueryWrapper<BasSingleinfo> bswrap=new QueryWrapper<>();
            bswrap.eq("ol_codice",olCodice);
            List<BasSingleinfo> bslist=basSingleinfoSvr.list(bswrap);
            if(bslist!=null&&bslist.size()>0)
            {
                for(int i=0;i<bslist.size();i++)
                {
                    String singleno=bslist.get(i).getSingleNo()==null?"":bslist.get(i).getSingleNo();
                    QueryWrapper<MaterialQCode> mqwrap=new QueryWrapper<>();
                    mqwrap.eq("erp_code",singleno).eq("ol_codice",olCodice).eq("dept",deptcode);
                    MaterialQCode mq=materialQCodeSvr.getOne(mqwrap);
                    if(mq!=null)
                    {
                        MesDispatchInfo mdi=new MesDispatchInfo();
                        mdi.setPsMainid(id);
                        mdi.setQty(1);
                        mdi.setQtyPs(1);
                        mdi.setCreateman(usernum);

                        mdi.setCreatetime(new Date());
                        mdi.setHujiaoman(usernum);
                        mdi.setHujiaodate(new Date());
                        mdi.setLaDtinprv(mp.getLaDtinprv());

                        mdi.setLaId(laid);
                        mdi.setPstype("YCL");
                        mdi.setArcodice(mq.getMNum());
                        mdi.setArDesart(mq.getMName());

                        mdi.setDrawno(mq.getArCodice());
                        mdi.setMaterialSpec(mq.getGgxh());
                        mdi.setBomClph(mq.getClph());
                        mdi.setPsrStatus(0);

                        mdi.setIspreview(0);
                        mdi.setDepartment(deptcode);
                        mesDispatchInfoSvr.save(mdi);
                    }
                }
            }
        }
    }

    //回滚 校验逻辑：主承制是当前用户所在部门，任务状态小于35，无报工记录
    @RequestMapping(value = "/setRollBack", method = RequestMethod.PUT)
    public R setRollBack(@RequestBody String idList)
    {
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        if(idList!=null && !idList.isEmpty())
        {
            JSONObject idObject = JSONObject.parseObject(idList);
            if(idObject!=null)
            {
                JSONArray idArray = idObject.getJSONArray("idList");
                String msg="";
                int ok=0;
                int er=0;

                for(int i=0;i<idArray.size();i++)
                {
                    String id = idArray.get(i).toString();
                    //查询是否有报工记录
                    QueryWrapper<WsProRep> wprwrap=new QueryWrapper<>();
                    wprwrap.eq("la_id",id);
                    int numwpr=wsProRepSvr.count(wprwrap);
                    if(numwpr>0)
                    {
                        msg+="任务："+id+"已报工，不允许回滚。";
                        er++;
                        continue;
                    }
                    else
                    {
                        ManuProcess manuProcess = manuProcessSvr.getById(id);
                        if(manuProcess!=null)
                        {
                            String dept=manuProcess.getDepartmentno()==null?"00":manuProcess.getDepartmentno();
                            if(!deptCode.equals(dept))
                            {
                                msg+="任务："+id+"主制部门不是当前登录人所在部门，不允许回滚。";
                                er++;
                                continue;
                            }
                            else
                            {
                                int numLastatus=Integer.parseInt(manuProcess.getLaStatus());
                                if(numLastatus>30)
                                {
                                    msg+="任务："+id+"已有检验记录，不允许回滚。";
                                    er++;
                                    continue;
                                }
                                else
                                {
                                    manuProcessSvr.rollBackById(id);
                                    ok++;
                                }
                            }
                        }
                        else
                        {
                            return R.error().put("msg","无此记录："+id);
                        }
                    }

                }
                msg +="回滚成功："+ok+"条，失败："+er+"条";
                return R.ok().put("msg",msg);
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //强制完工--只能完工本部门任务
    @RequestMapping(value = "/setDoneList", method = RequestMethod.PUT)
    public R setDoneList(@RequestBody String idList)
    {
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        if(idList!=null && !idList.isEmpty())
        {
            JSONObject idObject = JSONObject.parseObject(idList);
            if(idObject!=null)
            {
                JSONArray idArray = idObject.getJSONArray("idList");
                String msg="";
                int ok=0;
                int er=0;

                for(int i=0;i<idArray.size();i++)
                {
                    String id = idArray.get(i).toString();
                    ManuProcess manuProcess = manuProcessSvr.getById(id);
                    if(manuProcess!=null)
                    {
                        if(manuProcess.getDepartmentno().equals(deptCode))
                        {
                            manuProcess.setLaStatus("50");
                            manuProcess.setFactEnd(new Date());
                            manuProcess.setForcer(securityUtils.getCurrentUser().getUserName());
                            manuProcess.setBz(securityUtils.getCurrentUser().getRealName()+"强制完工");
                            if(!manuProcessSvr.updateById(manuProcess))
                            {
                                er++;
                                msg+=manuProcess.getOlCodice()+"强制完工保存失败，请稍后再试或联系管理员。";
                            }
                            ok++;
                        }
                        else
                        {
                            er++;
                        }
                    }
                    else
                    {
                        er++;
                        msg+=manuProcess.getOlCodice()+"强制完工失败，无此记录id:"+id;
                    }
                }
                msg+="强制完工成功："+ok+"条，失败："+er+"条";
                return R.ok().put("msg",msg);
            }
        }
        return R.error().put("msg","参数接收异常idList："+idList);
    }

    //获取派工单单号
    @RequestMapping(value = "getPGRequestNo", method = RequestMethod.GET)
    public R getPGRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "pgRequestCode");
        Date dt =new Date();
        String pgNum = "PG"+sdf1.format(dt)+code;
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String dept = basdept.getName();
        String deptCode = basdept.getCode();
        return R.ok().put("pgNum",pgNum).put("dept",dept).put("deptcode",deptCode);
    }

    //获取内协申请单号
    @RequestMapping(value = "getNxRequestNo", method = RequestMethod.GET)
    public R getNxRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "nxRequestCode");
        Date dt =new Date();
        String reqNum = "NX"+sdf1.format(dt)+code;
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String dept = basdept.getName();
        String deptCode = basdept.getCode();
        return R.ok().put("reqNum",reqNum).put("dept",dept).put("deptcode",deptCode);
    }

    //获取内协部门
    @RequestMapping(value = "getNxDept", method = RequestMethod.GET)
    public R getNxDeptList()
    {
        List<BasWorkcenterModel> basWC = basWCsvr.getDeptListByAll();
        if(basWC!=null)
        {
            return R.ok().put("deptlist",basWC);
        }
        else
        {
            return R.error("工作中心无部门信息.");
        }
    }

    //获取内协部门的工作中心
    @RequestMapping(value = "getNxWC", method = RequestMethod.GET)
    public R getNxWCList(@RequestParam("deptno") String deptno)
    {
        List<BasWorkcenterModel> basWC = basWCsvr.getWCByDeptNo(deptno);
        if(basWC!=null)
        {
            return R.ok().put("wclist",basWC);
        }
        else
        {
            return R.error("该部门无工作中心信息.");
        }
    }

    //获取外协申请单号
    @RequestMapping(value = "getWxRequestNo", method = RequestMethod.GET)
    public R getWxRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "wxRequestCode");
        Date dt =new Date();
        String reqNum = "WX"+sdf1.format(dt)+code;
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String dept = basdept.getName();
        String deptCode = basdept.getCode();
        return R.ok().put("reqNum",reqNum).put("dept",dept).put("deptcode",deptCode);
    }

    //根据批次号获取该批次下所有任务信息
    @RequestMapping(value = "/getProcessByPici", method = RequestMethod.GET)
    public R getProcessByPici(@RequestParam("olcodice") String olcodice)
    {
        List<ManuApartGYModel> maglist=manuProcessSvr.getApartGYByLJ(olcodice);
        return R.ok().put("dtlist",maglist);
    }

}
