package com.example.demo.production.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.BdPostDO;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.basic.entity.*;
import com.example.demo.basic.model.BasKniftoolsModel;
import com.example.demo.basic.service.*;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.entity.ManuSczbDJ;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.mapper.TempTaskMapper;
import com.example.demo.production.model.ManuProcessModel;
import com.example.demo.production.model.ManuSczbDJModel;
import com.example.demo.production.service.*;
import com.example.demo.station.entity.*;
import com.example.demo.station.service.*;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.service.*;
import com.example.demo.technology.service.RouteInfosService;
import com.example.demo.technology.service.RouteService;
import com.example.demo.technology.util.IPUtils;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/taskOperate")
@Slf4j
public class TaskOperateController extends BaseController {

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ISecurity iSecurity;

    @Autowired
    private IUser iUser;

    @Autowired
    private IAceCode iAceCode;

    @Autowired
    private ManuProcessService manuProcessSvr;

    @Autowired
    private ManuOrderService manuOrderSvr;

    @Autowired
    private ManuSczbDJService manuDJSvr;

    @Autowired
    private BasSingleinfoService basSingleSvr;

    @Autowired
    private PlanOrderService planOrderSvr;

    @Autowired
    private BaseDeptService basDeptSvr;

    @Autowired
    private MaterialQCodeService mCodeSvr;

    @Autowired
    private BasKniftoolsService basKniftSvr;

    @Autowired
    private MesDispatchService mesDispatchSvr;

    @Autowired
    private MesDispatchInfoService mesDispatchInfoSvr;

    @Autowired
    private getInterfaceService getInterfaceService;

    @Autowired
    private WsDevChangeService wdcSvr;

    @Autowired
    private WsWorkChangeService wwcSvr;

    @Autowired
    private WsWorkChangeLLService wwclSvr;

    @Autowired
    private WsProSingleService wpSvr;

    @Autowired
    private WsProDevService wpdSvr;

    @Autowired
    private WsProRepService wprSvr;

    @Autowired
    private WsProCheckService wspSvr;

    @Autowired
    private WsFirstCheckService wfcSvr;

    @Autowired
    private BasDevPeopleService bdpSvr;

    @Autowired
    private storageMaintenanceService smSvr;

    @Autowired
    private BasSymbolsService bsmSvr;

    @Autowired
    private WsCheckModService wcmSvr;

    @Autowired
    private WsCheckModInfoService wcmiSvr;

    @Autowired
    private WsProPauseService wppSvr;

    @Autowired
    private BasDeviceService basDevSvr;

    @Autowired
    private MaterialQCodeService mcSvr;

    @Autowired
    private ImaterialInService minSvr;

    @Autowired
    private StLostocktotalsService sltSvr;

    @Autowired
    private StStocktotalsService sstSvr;

    @Autowired
    private ManuSczbDJService msdjSvr;

    @Autowired
    private storageMaintenanceService stMaintenanceSvr;

    @Autowired
    private materialOutService malOutSvr;

    @Autowired
    private BasWorkcenterService basWorkcenterSvr;

    @Autowired
    private TempTaskService tempTaskService;

    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private static SimpleDateFormat xl = new SimpleDateFormat("yyyyMMdd");

    //分页查询任务报工
    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                            @RequestParam(value = "size", defaultValue = "10") Integer size,
                            @RequestParam(value = "search", defaultValue = "") String search)
    {
        JSONObject searchObject = JSONObject.parseObject(search);
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        String userNum = securityUtils.getCurrentUser().getUserName();
        Page<ManuProcessModel> page = new Page<>(current, size);
        IPage<ManuProcessModel> pageList = manuProcessSvr.getManuProcListByNum(page,searchObject,deptcode,userNum);
        return R.ok().put("page", pageList);
    }

    //获取工艺备注，工艺路线，派工备注，零件备注和参与人员信息
    @RequestMapping(value = "/preInfos", method = RequestMethod.GET)
    public R getPreInfos(@RequestParam(value = "id") String id)
    {
        //工艺备注
        String gybz="";
        //工艺路线
        String gylx="";
        //派工备注
        String pgbz="";
        //零件备注
        String ljbz="";
        //参与人员
        List<String> cyryList =new ArrayList<>();
        //
        List<ManuSczbDJModel> manuDJList=new ArrayList<>();
        ManuProcess mp =manuProcessSvr.getById(id);
        if(mp!=null)
        {
            gybz=mp.getCpAttribute();
            pgbz =mp.getBz();
            String olcodice=mp.getOlCodice();
            QueryWrapper<ManuOrder> mawrapper = new QueryWrapper<ManuOrder>().eq("ol_codice",olcodice);

            ManuOrder ma = manuOrderSvr.getOne(mawrapper);
            if(ma!=null)
            {
                /*
                 **零件备注
                 */
                String rcId = ma.getRcId();
                PlanOrder po = planOrderSvr.getById(rcId);
                String ponum="";
                if(po!=null)
                {
                    ponum=po.getScnum();
                }
                ljbz = ma.getOlNote();

                //根据生产订单号获取跟道卡工序表
                QueryWrapper<ManuProcess> mpwrapper = new QueryWrapper<ManuProcess>().eq("ol_codice",olcodice)
                        .orderByAsc("la_codseq");
                List<ManuProcess> mpList = manuProcessSvr.list(mpwrapper);
                if(mpList!=null&&mpList.size()>0)
                {
                    for(int j=0;j<mpList.size();j++)
                    {
                        ManuProcess mps=mpList.get(j);
                        gylx += mps.getLaCodseq()+"."+mps.getOpname()+",";
                    }
                    //去掉尾巴
                    if(gylx.length()>1)
                    {
                        gylx = gylx.substring(0,gylx.length()-1);
                    }
                }
            }

            /*
            **获取参与人员
            */
            String deptCode = mp.getDepartmentno();
            //根据部门编码获取部门信息
            OrgDepartmentDO dept = iSecurity.getDeptByCode(deptCode);
            String deptId = dept.getId();
            //根据部门Id获取本部门及子部门下所有员工信息
            List<SysUserDO> userList = iUser.getAllUsersByDepAndSon(deptId);
            if(userList!=null&&userList.size()>0)
            {
                for(int j=0;j<userList.size();j++)
                {
                    SysUserDO u = userList.get(j);
                    //根据用户Id获取所有岗位信息
                    List<BdPostDO> postList = iSecurity.getPostsByUserId(u.getId());
                    if(postList!=null && postList.size()>0)
                    {
                        for(int k=0;k<postList.size();k++)
                        {
                            BdPostDO post = postList.get(k);
                            //如果是计调员/转运工/库管员 则添加到参与人员中
                            if(post.getName().equals("计调员")||post.getName().equals("转运工")||post.getName().equals("库管员"))
                            {
                                cyryList.add(u.getRealName());
                            }
                        }
                    }
                }
            }
            /*
             **获取单件齐套分录setERPCode
            */
            manuDJList = manuDJSvr.getManuDJQTList(id);
        }
        Map<String,Object> map = new HashMap<>();
        map.put("gybz",gybz);
        map.put("gylx",gylx);
        map.put("pgbz",pgbz);
        map.put("ljbz",ljbz);
        map.put("cyry",cyryList);
        map.put("manuDJList",manuDJList);

        return R.ok().put("instance",map);
    }

    //条码扫码
    @RequestMapping(value = "/setERPCode", method = RequestMethod.GET)
    public R setERPCode(@RequestParam(value = "ty") String ty,
                        @RequestParam(value = "cod") String cod,
                        @RequestParam(value = "smnum") String smnum,
                        @RequestParam(value = "gxseq") String seq,
                        @RequestParam(value = "laid") String laid)
    {
        ManuProcess mp=manuProcessSvr.getById(laid);
        if(mp==null)
        {
            return R.error().put("info","任务信息获取失败："+laid);
        }
        String maCodice=mp.getMaCodice()==null?"":mp.getMaCodice();
        QueryWrapper<storageMaintenance> smwrap=new QueryWrapper<>();
        smwrap.eq("k_type","0").eq("ps_note",maCodice);
        storageMaintenance sm=stMaintenanceSvr.getOne(smwrap);
        if(sm==null)
        {
            return R.error().put("info","设备虚拟库位信息获取失败："+maCodice);
        }
        //单件扫码
        if(ty.equals("1"))
        {
            if(updateByERPcode(cod,ty))
            {
                if(updateKCByERPcode(cod,laid,smnum,sm.getPsName()))
                {
                    return R.ok().put("info","扫码出库成功。");
                }
                else
                {
                    return R.error().put("info","库存不足");
                }
            }
            else
            {
                return R.error().put("info","更新物料信息出错，请稍后再试或联系管理员。");
            }

        }
        else
        {//批量扫码
            QueryWrapper<BasSingleinfo> bswrapper =new QueryWrapper<BasSingleinfo>().eq("ol_codice",smnum);
            List<BasSingleinfo> singleList = basSingleSvr.list(bswrapper);
            if(singleList!=null&&singleList.size()>0)
            {
                for(int i=0;i<singleList.size();i++)
                {
                    String erpcode = singleList.get(i).getSingleNo();
                    if(!updateByERPcode(erpcode,ty))
                    {
                        return R.error().put("info","更新物料信息出错，请稍后再试或联系管理员。");
                    }
                    else if(!updateKCByERPcode(erpcode,laid,smnum,sm.getPsName()))
                    {
                        return R.error().put("info","库存不足");
                    }
                }
                return R.ok().put("info","批量扫码出库成功。");
            }
            else
            {
                return R.ok().put("info","未找到批量单件信息。");
            }
        }
    }

    //根据ERPcode更新对照表里的确认人信息
    public boolean updateByERPcode(String cod,String ty)
    {
        QueryWrapper<MaterialQCode> mwrapper =new QueryWrapper<MaterialQCode>().eq("erp_code",cod);
        MaterialQCode merp=mCodeSvr.getOne(mwrapper);
        if(merp!=null)
        {
            merp.setQrcontent(cod);
            merp.setQrtype(ty);
            merp.setQrtime(new Date());
            merp.setQrer(iSecurity.getCurrentUser().getRealName()+"("+iSecurity.getCurrentUser().getUserName()+")");
            mCodeSvr.updateById(merp);
            return true;
        }
        else
        {
            return false;
        }
    }

    //根据ERPcode库位库存表和库存总表
    // 原库位出库1件，新库位入库1件，自动生成一个入库记录和一个出库记录
    public boolean updateKCByERPcode(String cod,String laid,String olCodeice,String psname)
    {
        String scnum="";
        if(olCodeice.indexOf("_")>0)
        {
            scnum=olCodeice.substring(0,olCodeice.indexOf("_"));
        }
        else
        {
            scnum=olCodeice;
        }

        QueryWrapper<BasSingleinfo> bswrapper =new QueryWrapper<BasSingleinfo>().eq("ol_codice",olCodeice)
                .eq("single_no",cod);
        BasSingleinfo bs=basSingleSvr.getOne(bswrapper);
        String sgno="";
        String sgid="";
        if(bs!=null)
        {
            sgno=bs.getSingleNo();
            sgid=bs.getId();
        }

        QueryWrapper<StLostocktotals> mwrapper =new QueryWrapper<StLostocktotals>().eq("erp_code",cod).gt("qty",0);
        StLostocktotals sltt=sltSvr.getOne(mwrapper);
        if(sltt!=null)
        {
            if(sltt.getQty()>0)
            {
                //新库位入库1件
                if(!addStlt(laid,sltt,psname))
                {
                    return false;
                }
                //原库位出库1件
                sltt.setQty(sltt.getQty()-1);
                sltSvr.updateById(sltt);

                //生成一条出库记录
                addCRKinfo(laid,sltt,sltt.getWhId(),sltt.getPsName(),0);

                //更新生产准备单件信息表 有则更新，无则新增
                QueryWrapper<ManuSczbDJ> msdjwrap=new QueryWrapper<>();
                msdjwrap.eq("la_id",laid).eq("singleid",sgid);
                int mscun=msdjSvr.count(msdjwrap);
                if(mscun==0)
                {//新增
                    ManuSczbDJ msdj=new ManuSczbDJ();
                    msdj.setCreatetime(new Date());
                    msdj.setLaId(laid);
                    msdj.setSmnum(olCodeice);
                    msdj.setSingleid(sgid);
                    msdj.setSinglenum(sgno);
                    msdj.setScnum(scnum);
                    msdj.setMoveman(iSecurity.getCurrentUser().getRealName()+"("+iSecurity.getCurrentUser().getUserName()+")");
                    msdjSvr.save(msdj);
                }
                else
                {//修改
                    ManuSczbDJ msdj=msdjSvr.getOne(msdjwrap);
                    msdj.setScnum(olCodeice);
                    msdj.setSinglenum(sgno);
                    msdj.setScnum(scnum);
                    msdj.setMoveman(iSecurity.getCurrentUser().getRealName()+"("+iSecurity.getCurrentUser().getUserName()+")");
                    msdjSvr.updateById(msdj);
                }

                return true;
            }
            else
            {
                return false;
            }

        }
        else
        {
            return false;
        }
    }

    //增加1件库位的库存
    private boolean addStlt(String laid,StLostocktotals sltt,String psname)
    {
        QueryWrapper<storageMaintenance> smwrap=new QueryWrapper<>();
        smwrap.eq("ps_name",psname);
        storageMaintenance sm=stMaintenanceSvr.getOne(smwrap);
        if(sm==null)
        {
            return false;
        }
        else
        {
            //根据ERPCODE和库位编码，在库位库存表中查找，没有则新增，有则修改
            QueryWrapper<StLostocktotals> stwrap=new QueryWrapper<>();
            stwrap.eq("ps_name",psname).eq("erp_code",sltt.getErpCode());
            int stnum=sltSvr.count(stwrap);
            if(stnum ==0)
            {
                StLostocktotals newsltt=new StLostocktotals();
                newsltt.setQty(1.0f);
                newsltt.setWhId(sm.getWhId());
                newsltt.setDepartment(sm.getDepartment());
                newsltt.setPsName(sm.getPsName());

                newsltt.setArCodice(sltt.getArCodice());
                newsltt.setMNo(sltt.getMNo());
                newsltt.setMName(sltt.getMName());
                newsltt.setCoCodice(sltt.getCoCodice());

                newsltt.setOlCodice(sltt.getOlCodice());
                newsltt.setErpCode(sltt.getErpCode());
                newsltt.setJldw(sltt.getJldw());
                newsltt.setCreatetime(new Date());

                newsltt.setLasttime(new Date());
                newsltt.setIspreview(0);
                newsltt.setTp(sltt.getTp());
                if(!sltSvr.save(newsltt))
                {
                    return false;
                }
                else
                {
                    //生成一条入库记录
                    addCRKinfo(laid,sltt,sm.getWhId(),psname,1);

                    return true;
                }
            }
            else
            {
                StLostocktotals upsltt=sltSvr.getOne(stwrap);
                upsltt.setQty(1.0f);
                sltSvr.updateById(upsltt);
                //生成一条入库记录
                addCRKinfo(laid,sltt,sm.getWhId(),psname,1);

                return true;
            }
        }
    }

    //新增一条出库记录
    private void addCK(String laid,StLostocktotals sslt)
    {
        String userNum = securityUtils.getCurrentUser().getUserName();
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        materialIn mi=new materialIn();
        mi.setArCodice(sslt.getArCodice());
        mi.setLaId(laid);
        mi.setFsUser(userNum);

        mi.setCreateDate(new Date());
        mi.setCreateUser(userNum);
        mi.setQty(1.0f);
        mi.setWsStatus(2);

        mi.setWhId(sslt.getWhId());
        mi.setPsName(sslt.getPsName());
        mi.setErpCode(sslt.getErpCode());
        mi.setCoCodice(sslt.getCoCodice());

        mi.setProjectnumber(sslt.getMNo());
        mi.setDepartment(deptcode);
        mi.setOlCodice(sslt.getOlCodice());
        mi.setIsvalue(1);

        mi.setDgjOutStatus(10);
        mi.setIsTemporaryStatus(0);
        mi.setIspreview(0);
        malOutSvr.save(mi);
    }

    //ty=1新增一条入库记录 ty=0 新增一条出库记录
    private void addCRKinfo(String laid,StLostocktotals sslt,String whid,String psname,int ty)
    {
        String userNum = securityUtils.getCurrentUser().getUserName();
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        materialIn mi=new materialIn();
        mi.setArCodice(sslt.getArCodice());
        mi.setLaId(laid);
        mi.setFsUser(userNum);

        mi.setCreateDate(new Date());
        mi.setCreateUser(userNum);
        mi.setQty(1.0f);

        mi.setWhId(whid);
        mi.setPsName(psname);
        mi.setErpCode(sslt.getErpCode());
        mi.setCoCodice(sslt.getCoCodice());

        mi.setProjectnumber(sslt.getMNo());
        mi.setDepartment(deptcode);
        mi.setOlCodice(sslt.getOlCodice());
        mi.setIsvalue(1);

        mi.setIsTemporaryStatus(0);
        mi.setIspreview(0);
        if(ty==1)
        {
            mi.setWsStatus(1);
            mi.setDgjOutStatus(7);
        }
        else
        {
            mi.setWsStatus(2);
            mi.setDgjOutStatus(10);
        }
        malOutSvr.save(mi);
    }

    //获取电子跟道卡信息
    @RequestMapping(value = "/eCardInfo", method = RequestMethod.GET)
    public R geteCardInfoBySno(@RequestParam(value = "singleno") String singleno,
                               @RequestParam(value = "id") String id)
    {
        Map<String ,String> eCardHead = new HashMap<>();
        Map<String, Object> map = new HashMap<>();
        //获取库位
        QueryWrapper<BasSingleinfo> swrapper = new QueryWrapper<BasSingleinfo>().eq("single_no",singleno);
        BasSingleinfo bs = basSingleSvr.getOne(swrapper);
        if(bs!=null)
        {
            String erpcode=bs.getSingleNo()==null?"":bs.getSingleNo();//判断返回值为空情况
            String kw = manuDJSvr.getECardKWByERPcode(erpcode)==null?"":manuDJSvr.getECardKWByERPcode(erpcode);
            eCardHead.put("kw",kw);
        }
        //获取项目信息
        ManuProcess mp =manuProcessSvr.getById(id);
        if(mp!=null)
        {
            //计划订单号
            String smnum = mp.getOlCodice();
            //根据部门编号获取部门信息
            String dept = mp.getDepartmentno();
            BasDepartment dt = basDeptSvr.getDeptInfoByDtCode(dept);

            QueryWrapper<ManuOrder> mowrapper = new QueryWrapper<ManuOrder>().eq("ol_codice",smnum);
            ManuOrder mo = manuOrderSvr.getOne(mowrapper);
            if(mo!=null)
            {
                String rcId = mo.getRcId();
                PlanOrder po = planOrderSvr.getById(rcId);
                if(po!=null)
                {
                    //项目信息
                    String projectnum = po.getProjectno();
                    String projectname = po.getProjectname();
                    //零件图号
                    String ljth = po.getArcodice();
                    //订单数量
                    double qty = po.getQty();
                    //BOM序号
                    String bomseq = po.getBomorder();
                    //物料信息
                    String materialnum=po.getArudm();
                    String materialname=po.getArdesart();
                    //部件图号
                    String partTH=po.getPartnum();
                    //关重属性 0/否，1/是
                    String gz=po.getArweight();
                    //炉批号
                    String batchno=po.getBatchno();

                    eCardHead.put("projectnum",projectnum);
                    eCardHead.put("projectname",projectname);
                    eCardHead.put("ljth",ljth);
                    eCardHead.put("qty",""+qty);
                    eCardHead.put("bomseq",bomseq);
                    eCardHead.put("materialnum",materialnum);
                    eCardHead.put("materialname",materialname);
                    eCardHead.put("partTH",partTH);
                    eCardHead.put("gz",gz);
                    eCardHead.put("batchno",batchno);
                    eCardHead.put("deptname",dt==null?"":dt.getName());

                    //电子跟道卡工艺资料
                    map.put("eCardHead",eCardHead);

                    //根据生产订单号获取跟道卡工序表
                    QueryWrapper<ManuProcess> mpwrapper = new QueryWrapper<ManuProcess>().eq("ol_codice",smnum)
                            .orderByAsc("la_codseq");
                    List<ManuProcess> mpList = manuProcessSvr.list(mpwrapper);
                    List<Object> resList = new ArrayList<>();
                    if(mpList!=null&&mpList.size()>0)
                    {
                        for(int i=0;i<mpList.size();i++)
                        {
                            Map<String,String> promap=new HashMap<>();
                            ManuProcess mpo = mpList.get(i);
                            //id
                            promap.put("id",mpo.getLaId());
                            //单件号
                            promap.put("singleno",singleno);
                            //序号
                            promap.put("gxseq",mpo.getLaCodseq());
                            //状态
                            promap.put("pgstatus",mpo.getLaStatus());
                            //工序名称
                            promap.put("gxname",mpo.getOpname());
                            //工序备注
                            promap.put("gxbz",mpo.getLaNote());
                            //检查结果
                            promap.put("jcjg",""+mpo.getGoodQty());
                            //操作者
                            promap.put("czz",mpo.getLaAddprv());
                            //检验员（日期）
                            String jyrq=mpo.getCheckfirstJyyEnddate()==null?"":sdf.format(mpo.getCheckfirstJyyEnddate());
                            promap.put("jyy",mpo.getChecker()+"("+jyrq+")");
                            //检验备注
                            promap.put("jybz","");
                            //强制完工人
                            promap.put("forcer",mpo.getForcer());
                            //工序表资料
                            resList.add(promap);
                        }
                        map.put("promap",resList);
                    }
                }
            }
            return R.ok().put("map",map);
        }
        else
        {
            return R.error("未获取到跟道卡信息。");
        }
    }

    //根据所属部门-刀具查询
    @RequestMapping(value = "getKniftoolsBydept", method = RequestMethod.GET)
    public R dispatchDgjInfoque(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "10") Integer size,
                                @RequestParam(value = "search", defaultValue = "") String search)
    {
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        Page<BasKniftoolsModel> page = new Page<>(current, size);
        IPage<BasKniftoolsModel> pageList = basKniftSvr.queryKniftoolByDeptList(page,search,deptcode);
        return R.ok().put("page", pageList);
    }

    //保存按钮
    @GetMapping(value = "/DGsave")
    public R saveDG(@RequestParam(value = "laId", defaultValue = "") String laId) {
        ManuProcess mp = manuProcessSvr.getById(laId);
        String olCodice = mp==null?"":mp.getOlCodice();

        //计算该批次订单生成的单件数量
        QueryWrapper<BasSingleinfo> bswrapper = new QueryWrapper<BasSingleinfo>().eq("ol_codice",olCodice);
        int cun_bs = basSingleSvr.count(bswrapper);

        //计算已准备好的订单数据
        QueryWrapper<ManuSczbDJ> mswrapper =new QueryWrapper<ManuSczbDJ>().eq("smnum",olCodice);
        int cun_ms = manuDJSvr.count(mswrapper);

        if (cun_bs == cun_ms)
        {
            mp.setSczbDjReady(1);
            mp.setSczbQtReady(1);
            mp.setAllowFlag(1);
            if(manuProcessSvr.updateById(mp))
            {
                //更新批次表中的任务状态
                setManuOrderSta(olCodice);
                return R.ok().put("save", 1);
            }
            else
            {
                return R.error().put("msg","更新派工任务的齐套信息失败，请稍后再试或联系管理员。");
            }

        }
        else
        {
            mp.setSczbDjReady(0);
            mp.setSczbQtReady(0);
            if(manuProcessSvr.updateById(mp))
            {
                return R.ok().put("save", 0);
            }
            else
            {
                return R.error().put("msg","更新派工任务的齐套信息失败，请稍后再试或联系管理员。");
            }
        }
    }

    //更新批次表中的任务状态为“15-进行中”，控制拆单
    private void setManuOrderSta(String olCodice)
    {
        QueryWrapper<ManuOrder> mowrap=new QueryWrapper<>();
        mowrap.eq("ol_codice",olCodice);
        ManuOrder mo =manuOrderSvr.getOne(mowrap);
        if(mo!=null)
        {
            String olStatus=mo.getOlStatus();
            if(olStatus.isEmpty()||olStatus==null||olStatus.equals("05")||olStatus.equals("10"))
            {
                mo.setOlStatus("15");
                manuOrderSvr.updateById(mo);
            }
        }
    }

    //点击 领取 按钮
    @RequestMapping(value = "/takeJob", method = RequestMethod.GET)
    public R takeJob(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        ManuProcess mp =manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            //1.检查  是否锁定订单任务
            int lockFlag = mp.getLockoutFlag();
            if(lockFlag == 1)
            {
                return R.error().put("info", "任务已锁定，不允许领取。");
            }
            else
            {
                //2.检查 是否单件齐套 完成  液货，燃机车间强控，其他车间不控制
                int djReady = mp.getSczbDjReady();
                String olCodice= mp.getOlCodice();
                String maCodice =mp.getMaCodice();
                String clCodice=mp.getClCodice();

                QueryWrapper<BasWorkcenter> bwwrap=new QueryWrapper<>();
                bwwrap.eq("wcno",clCodice);
                BasWorkcenter bw=basWorkcenterSvr.getOne(bwwrap);
                if(bw==null)
                {
                    return R.error().put("info", "任务工作中心编码:"+clCodice+"不存在，不允许领取。");
                }
                String wcname=bw.getWcname();
                if(!wcname.startsWith("液货")&&!wcname.startsWith("燃"))
                {
                    djReady=1;
                }

                if(djReady == 0)
                {
                    return R.error().put("info", "单件齐套未完成，无法领工!");
                }
                else
                {
                    //3.检查 任务是否绑定检验组
                    String checkGroup = mp.getCheckGroup()==null?"":mp.getCheckGroup();
                    if(checkGroup.isEmpty()||"".equals(checkGroup)||checkGroup.length()<1)
                    {
                        return R.error().put("info", "该任务未绑定检验组，不能领工!");
                    }
                    else
                    {
                        //4.检查 工序配送任务是否全部完成
                        List<String> paralist=new ArrayList<>();
                        paralist.add("1");
                        paralist.add("0");
                        QueryWrapper<MesDispatch> mdwrapper = new QueryWrapper<MesDispatch>().eq("la_id",laId)
                                .in("psr_status",paralist);
                        int cun_no = mesDispatchSvr.count(mdwrapper);
                        if(cun_no>0)
                        {
                            return R.error().put("info", "该工序配送任务未完成，不能领工!");
                        }
                        else
                        {
                            String userNum = securityUtils.getCurrentUser().getUserName();
                            //5.1 设置派工单状态为 已领取
                            mp.setLaStatus("20");
                            //设置领取人和领取时间
                            mp.setReceiveMan(userNum);
                            mp.setReceivedate(new Date());
                            if(manuProcessSvr.updateById(mp))
                            {

                                QueryWrapper<ManuOrder> mowrapper = new QueryWrapper<ManuOrder>()
                                        .eq("ol_codice",olCodice);
                                ManuOrder mo = manuOrderSvr.getOne(mowrapper);
                                if(mo!=null)
                                {
                                    //5.2 设置批次信息中当前工序信息
                                    mo.setCurrentOp(laId);
                                    mo.setCurrentMan(userNum);
                                    if(manuOrderSvr.updateById(mo))
                                    {
                                        //5.3 调用mmc接口
                                        getiInterface(laId,"20");

                                        // 5.4 更新交接班信息2
                                        setWorkChangeLBygfid(laId,maCodice);

                                        //5.5生成工序单件信息
                                        insertProSingle(laId,olCodice);

                                        //5.6 每领取一条往工序设备表中插入数据
                                        setProDevInfo(laId,maCodice);

                                        return R.ok();
                                    }
                                    else
                                    {
                                        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                                    }
                                }
                                else
                                {
                                    return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                                }
                            }
                            else
                            {
                                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                            }
                        }
                    }

                }
            }
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //调用mmc接口
    private void getiInterface(String laId,String status) {
        String str = getStr(laId,status);
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.106:8080/mmc/soa/ws/EquiMissionService",
                "EquiMission",
                "http://127.0.0.1:8080/webapp",
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            getInterface gf=new getInterface();
            gf.setText(str);
            //写日志
            gf.setCreatedate(new Date());
            gf.setTitle("发送设备任务领取状态信息接口调用");
            if (parse.get("ERRCODE").equals("0")) {
                gf.setNote("成功");
            }
            else if (parse.get("ERRCODE").equals("1"))
            {
                gf.setNote("失败");
            }
            else
            {
                gf.setNote("失败");
                gf.setText("调用MMC接口失败！");
            }
            getInterfaceService.save(gf);
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }

    //拼接字符串
    private String getStr(String laId,String status) {
        String returnValue ;
        String xmlstr ;
        //设备任务状态信息
        List<Map<String, Object>> info = manuOrderSvr.getInfo(laId);
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<LIST>";
        for (Map<String, Object> map : info)
        {
            xmlstr =xmlstr.concat("<EquiMission>") ;
            Object Rc_Codice = map.get("RC_CODICE");
            Object La_Codseq = map.get("LA_CODSEQ");
            Object Mission_State = status;
            Object State_Time = map.get("STATE_TIME");
            Object Get_Number = map.get("GET_NUMBER");
            Object La_id = map.get("LA_ID");
            Object Ol_codice = map.get("OL_CODICE");
            Object ma_codice = map.get("MA_CODICE");
            Object checkBef_startDate = map.get("CHECKBEF_STARTDATE");
            Object checkZJ_jyy_startDate = map.get("CHECKZJ_JYY_STARTDATE");
            Object good_Qty = map.get("GOOD_QTY");
            Object Check_Man = map.get("CHECK_MAN");
            xmlstr += "<Rc_Codice>" + Rc_Codice + "</Rc_Codice>";
            xmlstr += "<La_Codseq>" + La_Codseq + "</La_Codseq>";
            xmlstr += "<Mission_State>" + Mission_State + "</Mission_State>";
            xmlstr += "<State_Time>" + State_Time + "</State_Time>";
            xmlstr += "<Get_Number>" + Get_Number + "</Get_Number>";
            xmlstr += "<La_id>" + La_id + "</La_id>";
            xmlstr += "<Ol_codice>" + Ol_codice + "</Ol_codice>";
            xmlstr += "<Ma_codice>" + ma_codice + "</Ma_codice>";
            xmlstr += "<CHECKBEF_STARTDATE>" + checkBef_startDate + "</CHECKBEF_STARTDATE>";
            xmlstr += "<CHECKZJ_JYY_STARTDATE>" + checkZJ_jyy_startDate + "</CHECKZJ_JYY_STARTDATE>";
            xmlstr += "<GOOD_QTY>" + good_Qty + "</GOOD_QTY>";
            xmlstr += "<CHECK_MAN>" + Check_Man + "</CHECK_MAN>";
            xmlstr += "</EquiMission>";
        }
        xmlstr += "</LIST>";
        returnValue = xmlstr;
        return returnValue;
    }

    //生成工序单件信息
    private void insertProSingle(String laId,String olCodice)
    {
        QueryWrapper<WsProSingle> wspwrapper=new QueryWrapper<>();
        wspwrapper.eq("la_id",laId);
        //查询工序单件表是否有记录
        int bsnum = wpSvr.count(wspwrapper);
        if(bsnum == 0)
        {
            //当前工序没有单件信息，则添加,子工序批次号一致，则自动添加
            QueryWrapper<BasSingleinfo> bswrapper =new QueryWrapper<>();
            bswrapper.eq("ol_codice",olCodice).ne("is_bad",1);
            List<BasSingleinfo> bsList =basSingleSvr.list(bswrapper);
            if(bsList!=null&&bsList.size()>0)
            {
                for(int i=0;i<bsList.size();i++)
                {
                    BasSingleinfo bs = bsList.get(i);
                    WsProSingle ws =new WsProSingle();
                    ws.setOsId(bs.getId());
                    ws.setLaId(laId);
                    ws.setOlsStatus("15");
                    ws.setOlsResult("");
                    if(!wpSvr.save(ws))
                    {
                        log.error("工序单件表写入失败！");
                    }
                }
            }
        }
    }

    //更新工序设备表
    private void setProDevInfo(String laId,String maCodice)
    {
        //先移除失效数据 15≤派工状态≤45
        QueryWrapper<ManuProcess> mpwrapper =new QueryWrapper<>();
        mpwrapper.select("la_id")
                .ge("to_number(la_status)",45)
                .le("to_number(la_status)",15);
        List<ManuProcess> mpList=manuProcessSvr.list(mpwrapper);
        if(mpList!=null&&mpList.size()>0)
        {
            List<String> laids=new ArrayList<>();
            for(int i=0;i<mpList.size();i++)
            {
                laids.add(mpList.get(i).getLaId());
            }
            wpdSvr.removeByIds(laids);
        }

        //查询工序设备表中是否有记录
        QueryWrapper<WsProDev> wpdwrapper=new QueryWrapper<>();
        wpdwrapper.eq("la_id",laId).eq("macodice",maCodice);
        int wpdcun=wpdSvr.count(wpdwrapper);
        if(wpdcun == 0)
        {//没有记录，则新增
            WsProDev wpd=new WsProDev();
            wpd.setLaId(laId);
            wpd.setMacodice(maCodice);
            wpd.setAltertime(new Date());
            wpdSvr.save(wpd);
        }
        else
        {//有记录，则更新时间
            WsProDev wpd=wpdSvr.getOne(wpdwrapper);
            wpd.setAltertime(new Date());
            wpdSvr.updateById(wpd);
        }
    }

    //点击 开工 按钮 判断工号状态，判断前序是否完工
    @RequestMapping(value = "/startJob", method = RequestMethod.GET)
    public R startJob(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        ManuProcess mp =manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            int lockFlag=mp.getLockoutFlag();
            String olCodice=mp.getOlCodice();
            String maCodice=mp.getMaCodice();
            if(lockFlag==1)
            {
                return R.error().put("info", "该工号已停工，禁止开工！");
            }
            else
            {
                if(preProcessIsDone(laId))
                {
                    //更新派工单任务信息
                    mp.setLaStatus("25");
                    mp.setFactStart(new Date());
                    manuProcessSvr.updateById(mp);

                    //更新批次表

                    QueryWrapper<ManuOrder> mowrapper = new QueryWrapper<ManuOrder>()
                            .eq("ol_codice",olCodice);
                    ManuOrder mo = manuOrderSvr.getOne(mowrapper);
                    mo.setFactStart(new Date());
                    mo.setOlStatus("15");//进行中
                    manuOrderSvr.updateById(mo);

                    //调用MMC接口
                    getiInterface(laId,"25");

                    //更新交接班记录
                    setWorkChangeInfo(laId,maCodice);
                    return R.ok().put("info", "任务开工成功.");
                }
                else
                {
                    return R.error().put("info", "前序未完工，不允许开工！");
                }
            }
        }
        else{
            return R.error().put("info", "获取派工单信息失败，请稍后重试或联系管理员！");
        }
    }

    //判断前序是否完工
    private boolean preProcessIsDone(String laid)
    {
        ManuProcess mp =manuProcessSvr.getById(laid);
        if(mp!=null)
        {
            String olCodice=mp.getOlCodice();
            int gxseq=Integer.parseInt(mp.getLaCodseq());
            QueryWrapper<ManuProcess> mpwrap=new QueryWrapper<>();
            mpwrap.eq("ol_codice",olCodice);
            List<ManuProcess> mplist=manuProcessSvr.list(mpwrap);
            if(mplist!=null&&mplist.size()>0)
            {
                for(int i=0;i<mplist.size();i++)
                {
                    ManuProcess nmp=mplist.get(i);
                    int seq=Integer.parseInt(nmp.getLaCodseq());
                    if(seq<gxseq&&!nmp.getLaStatus().equals("50"))
                    {
                        return false;
                    }
                }
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return false;
        }
    }

    //任务报工 燃机任务 点击 首检/自检前必须入库，即从设备虚拟库位出库，入库到选择的车间二级库
    @RequestMapping(value = "/rjToStorage", method = RequestMethod.GET)
    public R rjToStorage(@RequestParam(value = "laid", defaultValue = "") String laId,
                           @RequestParam(value = "kw", defaultValue = "") String kw,
                         @RequestParam(value = "osid", defaultValue = "") String osidl,
                           @RequestParam(value = "singleNo", defaultValue = "") String singleNo)
    {
        ManuProcess mp=manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            String olCodice=mp.getOlCodice();
            List<String> osidlist = (List<String>)JSON.parse(osidl);
            List<String> sNoList = (List<String>)JSON.parse(singleNo);
            for(int i=0;i<sNoList.size();i++)
            {
                String erpCode=sNoList.get(i);
                String osid=osidlist.get(i);
                if(!updateKCByERPcode(erpCode,laId,olCodice,kw))
                {
                    return R.error().put("info","入库失败。");
                }
                //更新工序单件信息表中的入库数量
                QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
                wpswrap.eq("la_id",laId).eq("os_id",osid);
                WsProSingle wps= wpSvr.getOne(wpswrap);
                if(wps!=null)
                {
                    wps.setInqty(1);
                    wpSvr.updateById(wps);
                }
            }
            return R.ok().put("info","入库成功。");
        }
        else
        {
            return R.error().put("info","入库失败,未获取到任务信息。");
        }
    }
    //点击 报检 按钮 自检--首检---专检
    @RequestMapping(value = "/reportCheck", method = RequestMethod.GET)
    public R reportCheck(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        Map<String, Object> map = getReportMap(laId);
        if(!map.isEmpty())
        {
            return R.ok().put("info", map);
        }
        else
        {
            return R.error("获取该任务信息失败，请稍后重试或联系管理员。");
        }
    }

    //点击 首检/自检 按钮
    @RequestMapping(value = "/reportFirstCheck", method = RequestMethod.GET)
    public R reportFirstCheck(@RequestParam(value = "laId", defaultValue = "") String laId,
                              @RequestParam(value = "osId", defaultValue = "") String osId)
    {
        Map<String, Object> map = new HashMap<>();

        ManuProcess mp =manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            String laStatus = mp.getLaStatus();
            //更新首检时间
            mp.setCheckfirstGrdate(new Date());
            manuProcessSvr.updateById(mp);

            //首检界面数据
            List<Map<String, Object>> maps =wspSvr.getFirstCheckList(laId,osId);
            map.put("maps", maps);

            //炉批号pici
            QueryWrapper<BasSingleinfo> bswrapper=new QueryWrapper<>();
            bswrapper.eq("ol_codice",mp.getOlCodice()).last(" and rownum=1 ");
            BasSingleinfo bs=basSingleSvr.getOne(bswrapper);
            if(bs!=null)
            {
                map.put("pici", bs.getPici());
            }

            //特殊符号
            QueryWrapper<BasSymbols> bsmwrap=new QueryWrapper<>();
            bsmwrap.eq("code","1");
            List<BasSymbols> bsmList = bsmSvr.list(bsmwrap);
            map.put("symbols", bsmList);

            //派工单状态
            map.put("laStatus", laStatus);
            return R.ok().put("info", map);
        }
        else
        {
            return R.error();
        }
    }

    //首检检验新增检验要求-检验类型为“定性”
    @RequestMapping(value = "/addFirstCheck", method = RequestMethod.GET)
    public R addFirstCheck(@RequestParam(value = "laId", defaultValue = "") String laId,
                           @RequestParam(value = "osId", defaultValue = "") String osId,
                           @RequestParam(value = "requires", defaultValue = "") String requires,
                           @RequestParam(value = "rlts", defaultValue = "") String rlts)
    {
        int newSeq=1;
        QueryWrapper<WsProCheck> wpwrap=new QueryWrapper<>();
        wpwrap.eq("la_id",laId).eq("os_id",osId);
        int wpcun=wspSvr.count(wpwrap);
        if(wpcun>0)
        {
            wpwrap.select(" MAX(seq) seq");
            WsProCheck wp=wspSvr.getOne(wpwrap);
            if(wp!=null)
            {
                int maxSeq=wp.getSeq();
                newSeq = maxSeq+1;
            }
        }
        //工序检验表新增一条记录
        WsProCheck wpc=new WsProCheck();
        String wpId=UUID.randomUUID().toString();
        wpId=wpId.replace("-","");
        wpc.setId(wpId);
        wpc.setLaId(laId);
        wpc.setOsId(osId);
        wpc.setRequires(requires);
        wpc.setTy(0);
        wpc.setSeq(newSeq);
        wpc.setLx("1");
        wspSvr.save(wpc);

        QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
        wpswrap.eq("os_id",osId).eq("la_id",laId);
        int wpscun=wpSvr.count(wpswrap);
        if(wpscun ==0)
        {
            //工序单件信息表 新增一条记录
            WsProSingle wps=new WsProSingle();
            wps.setOsId(osId);
            wps.setLaId(laId);
            //自检
            wps.setOlsStatus("15");
            wps.setFgTimes(0);
            wps.setBhTimes(0);
            wpSvr.save(wps);
        }
        //首检检验表新增一条记录
        String user=securityUtils.getCurrentUser().getUserName();
        wpswrap.select("max(fg_times)");
        int fgcs=wpSvr.getOne(wpswrap)==null?0:wpSvr.getOne(wpswrap).getFgTimes();
        WsFirstCheck wfc=new WsFirstCheck();
        wfc.setPcId(wpId);
        wfc.setOsId(osId);
        wfc.setSelfer(user);
        wfc.setSelftime(new Date());
        wfc.setSelfstatus("合格");
        wfc.setSelfrst(rlts);
        wfc.setFgcs(fgcs);
        wfcSvr.save(wfc);
        return R.ok().put("info", "添加成功。");
    }


    //保存 检验结果（首检和自检）
    @RequestMapping(value = "/updtFirstCheck", method = RequestMethod.GET)
    public R updtFirstCheck(@RequestParam(value = "dtlist", defaultValue = "")  String dtl,
                            @RequestParam(value = "issj", defaultValue = "")  String issj,
                            @RequestParam(value = "laid", defaultValue = "") String laId)
    {
        JSONArray dtarray = JSONArray.parseArray(dtl);
        for(int i=0;i<dtarray.size();i++)
        {
            JSONObject dt=dtarray.getJSONObject(i);
            String wfid=dt.getString("WFID");
            String symbol="";
            String selfval="";
            String selfsta=dt.getString("SELFSTATUS");
            String selfres=dt.getString("SELFRST");
            symbol=dt.getString("SELFSYMBOL")==null?"":dt.getString("SELFSYMBOL");
            selfval=dt.getString("SELFVAL")==null?"0":dt.getString("SELFVAL");

            //1.更新检验记录表
            WsFirstCheck wf=wfcSvr.getById(wfid);
            String osId=""; //bas_singleinfo的Id
            if(wf!=null)
            {
                osId=wf.getOsId();
                wf.setSelfsymbol(symbol);
                wf.setSelfval(Double.valueOf(selfval));
                wf.setSelfstatus(selfsta);
                wf.setIsfirst(issj);
                wf.setSelfrst(selfres);
                if(wfcSvr.updateById(wf))
                {
                    //根据OSId判断是否都自检合格
                    selfCheckAllDone(osId,laId);
                }
                else
                {
                    return R.error().put("info", "保存失败：检验记录表更新失败id="+wfid);
                }
            }
            else
            {
                return R.error().put("info", "保存失败：未找到相应的检验记录id="+wfid);
            }
        }
        return R.ok().put("info", "保存成功。");
    }

    //根据OSId判断是否都自检完成 都完成则设置工序单件表自检状态，任意未完成，不设置
    private void selfCheckAllDone(String osId,String laId)
    {
        QueryWrapper<WsProCheck> wpcwrap=new QueryWrapper<>();
        wpcwrap.eq("la_id",laId);
        List<WsProCheck> wpslist=wspSvr.list(wpcwrap);
        List<String> pclist=new ArrayList<>();
        for(int i=0;i<wpslist.size();i++)
        {
            pclist.add(wpslist.get(i).getId());
        }

        QueryWrapper<WsFirstCheck> wfcwrap=new QueryWrapper<>();
        wfcwrap.eq("os_id",osId).in("pc_id",pclist);
        List<WsFirstCheck> wfcList=wfcSvr.list(wfcwrap);
        int doneOKNum=0;
        int doneERRNum=0;
        if(wfcList!=null)
        {
            for(int i=0;i<wfcList.size();i++)
            {
                if(wfcList.get(i).getSelfrst()!=null&&wfcList.get(i).getSelfrst().equals("合格"))
                {
                    doneOKNum++;
                }
                else if(wfcList.get(i).getSelfrst()==null||
                        wfcList.get(i).getSelfrst().isEmpty()||
                        wfcList.get(i).getSelfrst().equals("不合格"))
                {
                    doneERRNum++;
                }
                else{
                    break;
                }
            }

            QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
            wpswrap.eq("os_id",osId).eq("la_id",laId);
            WsProSingle wps=wpSvr.getOne(wpswrap);
            if(wps==null) return;
            String userNum = securityUtils.getCurrentUser().getUserName();

            if(doneOKNum == wfcList.size())
            {//都合格
                wps.setOlsStatus("16");//自检完
                wps.setSelfchecker(userNum);
                wps.setSelfresult("合格");
            }
            else if(doneERRNum>0 && doneOKNum+doneERRNum == wfcList.size())
            {//有个一不合格
                wps.setOlsStatus("16");//自检完
                wps.setSelfchecker(userNum);
                wps.setSelfresult("不合格");
            }
            wpSvr.updateById(wps);
        }

    }

    //自检-合并保存
    @RequestMapping(value = "/mergeSaveCheck", method = RequestMethod.GET)
    public R mergeSaveCheck(@RequestParam(value = "laId", defaultValue = "") String laId,
                            @RequestParam(value = "osId", defaultValue = "") String osId)
    {
        //获取源工序单件信息表
        QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
        wpswrap.eq("la_id",laId).eq("os_id",osId);
        WsProSingle wpsOra=wpSvr.getOne(wpswrap);
        if(wpsOra!=null)
        {
            String olStatus=wpsOra.getOlsStatus();
            String selfresult=wpsOra.getSelfresult();
            String selfCheck=wpsOra.getSelfchecker();
            //反写到同批次其他未检工序单件表上  未自检完，同批次不同单件码
            QueryWrapper<WsProSingle> wpswrapT=new QueryWrapper<>();
            wpswrapT.eq("la_id",laId).eq("ols_status","15").ne("os_id",osId);
            List<WsProSingle>wpsTlist=wpSvr.list(wpswrapT);
            if(wpsTlist!=null)
            {
                for(int i=0;i<wpsTlist.size();i++)
                {
                    WsProSingle w = wpsTlist.get(i);
                    w.setOlsStatus(olStatus);
                    w.setSelfresult(selfresult);
                    w.setSelfchecker(selfCheck);
                    wpSvr.updateById(w);
                }
            }

            //工序检验表和检验记录表 根据批次，单件id和序号逐一赋值
            QueryWrapper<WsProCheck> wpcwrap=new QueryWrapper<>();
            wpcwrap.eq("la_id",laId).eq("os_id",osId);
            List<WsProCheck> wpclist=wspSvr.list(wpcwrap);
            if(wpclist!=null)
            {
                for(int i=0;i<wpclist.size();i++)
                {
                    //获取源工序检验表记录
                    WsProCheck wpc=wpclist.get(i);
                    String wpid=wpc.getId();
                    double val=wpc.getVal();
                    int seq=wpc.getSeq();
                    //获取源检验记录
                    double selfval=0;
                    String selfsymbol="";
                    Date selftime=new Date();
                    String selfrst="";
                    String selfstatus="";
                    QueryWrapper<WsFirstCheck> wfcwrap=new QueryWrapper<>();
                    wfcwrap.eq("pc_id",wpid);
                    WsFirstCheck wfc=wfcSvr.getOne(wfcwrap);
                    if(wfc!=null)
                    {
                        selfval=wfc.getSelfval();
                        selfsymbol=wfc.getSelfsymbol();
                        selftime=wfc.getSelftime();
                        selfrst=wfc.getSelfrst();
                        selfstatus=wfc.getSelfstatus();
                    }

                    //查找目标 工序检验表和检验记录表 同批次不同单件码
                    QueryWrapper<WsProCheck> wpcwrapT=new QueryWrapper<>();
                    wpcwrapT.eq("la_id",laId).eq("seq",seq).ne("os_id",osId);
                    List<WsProCheck> wpcTlist=wspSvr.list(wpcwrapT);
                    if(wpcTlist!=null)
                    {
                        for(int j=0;j<wpcTlist.size();j++)
                        {
                            //先更新工序检验表
                            WsProCheck wpcT=wpcTlist.get(j);
                            String wpTid=wpcT.getId();
                            wpcT.setVal(val);
                            wspSvr.updateById(wpcT);

                            //再更新检验记录表
                            QueryWrapper<WsFirstCheck> wfcTwrap=new QueryWrapper<>();
                            wfcTwrap.eq("pc_id",wpTid);
                            WsFirstCheck wfcT=wfcSvr.getOne(wfcTwrap);
                            if(wfcT!=null)
                            {
                                wfcT.setSelfval(selfval);
                                wfcT.setSelfsymbol(selfsymbol);
                                wfcT.setSelftime(selftime);
                                wfcT.setSelfrst(selfrst);
                                wfcT.setSelfstatus(selfstatus);
                                wfcSvr.updateById(wfcT);
                            }
                        }
                    }
                }
            }
        }
        return R.ok();
    }

    //首检 提交专检
    @RequestMapping(value = "/setAuditorFirstCheck", method = RequestMethod.GET)
    public R setAuditorFirstCheck(@RequestParam(value = "laId", defaultValue = "") String laId,
                             @RequestParam(value = "osId", defaultValue = "") String osId)
    {
        QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
        wpswrap.eq("la_id",laId).eq("os_id",osId);
        WsProSingle wps=wpSvr.getOne(wpswrap);
        if(wps ==null)
        {
            return R.ok().put("info", "请先保存检验结果再提交!");
        }
        else
        {
            //更新派工任务单上的状态和首检时间
            ManuProcess mp = manuProcessSvr.getById(laId);
            if(mp!=null)
            {
                mp.setLaStatus("30");
                mp.setCheckfirstdate(new Date());
                mp.setCheckbefdate(new Date());
                manuProcessSvr.updateById(mp);
            }

            wps.setOlsStatus("0");
            wpSvr.updateById(wps);
            //调用mmc接口
            getiInterface(laId,"30");
            return R.ok().put("info", "提交成功。");
        }
    }

    //自检 批量提交专检
    @RequestMapping(value = "/setAuditorSelfCheck", method = RequestMethod.GET)
    public R setAuditorSelfCheck(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        List<String> parlist=new ArrayList<>();
        parlist.add("15");
        parlist.add("16");
        QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
        wpswrap.eq("la_id",laId).in("ols_status",parlist);
        List<WsProSingle> wpsList=wpSvr.list(wpswrap);
        if(wpsList ==null)
        {
            return R.ok().put("info", "请先保存检验结果再提交!");
        }
        else
        {
            //更新派工任务单上的状态和首检时间
            ManuProcess mp = manuProcessSvr.getById(laId);
            if(mp!=null)
            {
                mp.setLaStatus("45");
                //报检时间（提交专检时间
                mp.setCheckbefdate(new Date());
                manuProcessSvr.updateById(mp);
            }

            //非首检的全部提交专检
            for(int i=0;i<wpsList.size();i++)
            {
                WsProSingle wps=wpsList.get(i);
                wps.setOlsStatus("20");
                wpSvr.updateById(wps);
            }
            //调用mmc接口
            getiInterface(laId,"30");
            return R.ok().put("info", "提交成功。");
        }
    }

    //点击 保存为模板 按钮
    @RequestMapping(value = "/addCheckMod", method = RequestMethod.GET)
    public R addCheckMod(@RequestParam(value = "wpids", defaultValue = "") String[] ids,
                         @RequestParam(value = "laId", defaultValue = "") String laId)
    {
        //根据laId获取 工序编码 工序名称 零件图号
        String opCodice="";
        String opName="";
        String arCodice="";
        String gxseq="";

        ManuProcess mp=manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            opCodice=mp.getOpCodice();
            opName=mp.getOpname();
            gxseq=mp.getLaCodseq();
            String olCodice=mp.getOlCodice();
            QueryWrapper<ManuOrder> mowrap=new QueryWrapper<>();
            mowrap.eq("ol_codice",olCodice);
            ManuOrder mo=manuOrderSvr.getOne(mowrap);
            if(mo!=null)
            {
                arCodice=mo.getArCodice()==null?"#":mo.getArCodice();
            }
        }
        //删除原模板
        QueryWrapper<WsCheckMod> wcmwrap=new QueryWrapper<>();
        wcmwrap.eq("arcodice",arCodice).eq("opcodice",opCodice).eq("gxseq",gxseq);
        List<WsCheckMod> wcmList=wcmSvr.list(wcmwrap);
        List<String> cmidList=new ArrayList<>();
        for(int i=0;i<wcmList.size();i++)
        {
            cmidList.add(wcmList.get(i).getId());
        }
        //先删除子项
        if(cmidList.size()>0)
        {
            QueryWrapper<WsCheckModInfo> wcmiwrap=new QueryWrapper<>();
            wcmiwrap.in("cmid",cmidList);
            wcmiSvr.remove(wcmiwrap);
        }
        //删除表头
        wcmSvr.remove(wcmwrap);
        //新增新模板
        String id=UUID.randomUUID().toString().replace("-","");
        String sx=iAceCode.getNextNum("znzz-szf-a", "wsCheckMod");
        String code="MOD".concat(xl.format(new Date())).concat(sx);
        String userNum = securityUtils.getCurrentUser().getUserName();
        //先新增表头
        WsCheckMod wcm=new WsCheckMod();
        wcm.setId(id);
        wcm.setModelcode(code);
        wcm.setModelname(opName.concat("检验模板"));
        wcm.setArcodice(arCodice);
        wcm.setOpcodice(opCodice);
        wcm.setCreater(userNum);
        wcm.setCreatetime(new Date());
        wcm.setGxseq(gxseq);
        if(wcmSvr.save(wcm))
        {
            //再新增详细信息
            //根据Ids获取工序检验表记录

            List<String> idList = Arrays.asList(ids);
            ids[0]=ids[0].substring(1,ids[0].length());
            ids[ids.length-1]=ids[ids.length-1].substring(0,ids[ids.length-1].length()-1);
            QueryWrapper<WsProCheck> wrapper = new QueryWrapper<>();
            wrapper.in("id", ids);
            List<WsProCheck> wpcList=wspSvr.list(wrapper);
            for(int j=0;j<wpcList.size();j++)
            {
                WsProCheck wpc=wpcList.get(j);
                WsCheckModInfo wcmi=new WsCheckModInfo();
                wcmi.setCmid(id);
                wcmi.setTy(wpc.getTy());
                wcmi.setSeq(wpc.getSeq());
                wcmi.setRequires(wpc.getRequires());
                wcmi.setStandards(wpc.getStandards());
                wcmi.setMaxval(wpc.getMaxval());
                wcmi.setMinval(wpc.getMinval());
                if(!wcmiSvr.save(wcmi))
                {
                    return R.error().put("info", "模板详细信息保存失败。");
                }
            }
            return R.ok().put("info", "模板保存成功。");
        }
        else
        {
            return R.error().put("info", "模板信息保存失败。");
        }
    }

    //点击 加载模板 按钮
    @RequestMapping(value = "/getCheckModList", method = RequestMethod.GET)
    public R getCheckModList(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        //根据laId获取 工序编码 工序名称 零件图号
        String opCodice="";
        String arCodice="";
        String gxseq="";

        ManuProcess mp=manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            opCodice=mp.getOpCodice();
            gxseq=mp.getLaCodseq();
            String olCodice=mp.getOlCodice();
            QueryWrapper<ManuOrder> mowrap=new QueryWrapper<>();
            mowrap.eq("ol_codice",olCodice);
            ManuOrder mo=manuOrderSvr.getOne(mowrap);
            if(mo!=null)
            {
                arCodice=mo.getArCodice();
            }
        }
        QueryWrapper<WsCheckMod> wcmwrap=new QueryWrapper<>();
        wcmwrap.eq("arcodice",arCodice).eq("opcodice",opCodice).eq("gxseq",gxseq);
        List<WsCheckMod> wcmList=wcmSvr.list(wcmwrap);
        return R.ok().put("maps", wcmList);
    }

    //点击 单个模板行，加载详细子项信息
    @RequestMapping(value = "/getCheckModInfoList", method = RequestMethod.GET)
    public R getCheckModInfoList(@RequestParam(value = "id", defaultValue = "") String modId)
    {
        QueryWrapper<WsCheckModInfo> wcmiwrap=new QueryWrapper<>();
        wcmiwrap.eq("cmid",modId);
        List<WsCheckModInfo> wcmiList=wcmiSvr.list(wcmiwrap);
        return R.ok().put("maps", wcmiList);
    }

    //点击 单个模板，并确认加载到当前检验记录中
    @RequestMapping(value = "/setCheckMod", method = RequestMethod.GET)
    public R setCheckMod(@RequestParam(value = "laId", defaultValue = "") String laId,
                         @RequestParam(value = "id", defaultValue = "") String modId,
                         @RequestParam(value = "osId", defaultValue = "") String osId)
    {
        int newSeq=1;
        QueryWrapper<WsProCheck> wpwrap=new QueryWrapper<>();
        wpwrap.eq("la_id",laId).eq("os_id",osId);
        int wpcun=wspSvr.count(wpwrap);
        if(wpcun>0)
        {
            wpwrap.select(" MAX(seq) seq");
            WsProCheck wp=wspSvr.getOne(wpwrap);
            if(wp!=null)
            {
                int maxSeq=wp.getSeq();
                newSeq = maxSeq+1;
            }
        }


        QueryWrapper<WsCheckModInfo> wcmiwrap=new QueryWrapper<>();
        wcmiwrap.eq("cmid",modId);
        List<WsCheckModInfo> wcmiList=wcmiSvr.list(wcmiwrap);
        for(int i=0;i<wcmiList.size();i++)
        {
            WsCheckModInfo wcmi=wcmiList.get(i);
            // 工序检验表新增记录
            WsProCheck wpc=new WsProCheck();
            String wpId=UUID.randomUUID().toString().replace("-","");
            wpc.setId(wpId);
            wpc.setLaId(laId);
            wpc.setOsId(osId);
            wpc.setTy(wcmi.getTy());
            wpc.setSeq(newSeq+i);
            wpc.setRequires(wcmi.getRequires());
            wpc.setStandards(wcmi.getStandards());
            wpc.setMaxval(wcmi.getMaxval());
            wpc.setMinval(wcmi.getMinval());
            wpc.setLx("1");
            if(!wspSvr.save(wpc))
            {
                return R.error().put("info", "模板信息加载失败。");
            }

            //检验记录表新增相应记录
            WsFirstCheck wfc=new WsFirstCheck();
            wfc.setPcId(wpId);
            wfc.setOsId(osId);
            if(!wfcSvr.save(wfc))
            {
                return R.error().put("info", "模板信息加载失败。");
            }
        }
        return R.ok().put("info", "模板信息加载成功。");
    }


    //删除单条检验记录 非工艺指定
    @RequestMapping(value = "/delCheckMod", method = RequestMethod.GET)
    public R delCheckMod(@RequestParam(value = "wpid", defaultValue = "")  String wpid)
    {
        //删除工序检验表记录
        if(wspSvr.removeById(wpid))
        {
            //再删除检验记录表记录
            QueryWrapper<WsFirstCheck> wfcwrap=new QueryWrapper<>();
            wfcwrap.eq("pc_id",wpid);
            if(wfcSvr.remove(wfcwrap))
            {
                return R.ok().put("info", "检验记录删除成功。");
            }
            else
            {
                return R.error().put("info", "检验记录删除失败。");
            }
        }
        else
        {
            return R.error().put("info", "检验记录删除失败。");
        }

    }

    //点击 报工 按钮 燃机先入库，再报工时
    @RequestMapping(value = "/reportProcess", method = RequestMethod.GET)
    public R reportProcess(@RequestParam(value = "laId", defaultValue = "") String laId)
    {
        Map<String, Object> map = getReportMap(laId);
        if(!map.isEmpty())
        {
            return R.ok().put("info", map);
        }
        else
        {
            return R.error("获取该任务信息失败，请稍后重试或联系管理员。");
        }
    }

    //根据派工任务单Id获取报工报检记录
    private Map<String, Object> getReportMap(String laId)
    {
        Map<String, Object> map = new HashMap<>();
        String issj="0";

        ManuProcess mp =manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            //单件已检记录数量
            int checkednum=basSingleSvr.getSingleCheckedCount(laId);
            //单件定额工时
            double cpRaTime=mp.getCpRaTime();
            //数量
            double laQntprv=mp.getLaQntprv();
            //返工工时
            double fgTime=mp.getFgTimes();
            //报工工时
            double fbTime=0;
            //设备编码
            String maCodice=mp.getMaCodice();
            //批次编码
            String olCodoce=mp.getOlCodice();

            //查询是否有已报工记录
            QueryWrapper<WsProRep> wprwrapper=new QueryWrapper<>();
            wprwrapper.eq("la_id",laId);
            int wprcun = wprSvr.count(wprwrapper);
            if(wprcun>0)
            {
                //如有报工记录
                List<WsProRep> wpList = wprSvr.list(wprwrapper);
                if(wpList!=null&&wpList.size()>0)
                {
                    for(int i=0;i<wpList.size();i++)
                    {
                        fbTime+=wpList.get(i).getFbTime();
                        String code=wpList.get(i).getFbMan();
                        String username=iUser.getUserByStaffNo(code).getRealName();
                        wpList.get(i).setFbMan(code.concat(username));
                    }
                    map.put("map1", wpList);
                }
            }
            //任务单总工时
            double sumCpRaTime=cpRaTime * laQntprv;
            //剩余未报工时
            double sygs = sumCpRaTime-fbTime;
            //加入返回列表
            map.put("SY_time", sygs);
            //根据laId查询报检信息
            List<Map<String, Object>> maps =basSingleSvr.getCheckListByLaid(laId);
            for (Map<String, Object> m : maps)
            {
                m.put("cpRaTime",cpRaTime);
                m.put("laQntprv",laQntprv);
                m.put("fgTime",fgTime);
                m.put("flag",checkednum);
                int fg_times = m.get("FG_TIMES") == null ? 0 : Integer.parseInt(m.get("FG_TIMES").toString());
                String bsid = m.get("ID") == null ? "":m.get("ID").toString();
                int laStatus =m.get("LA_STATUS")== null ? 0:Integer.parseInt(m.get("LA_STATUS").toString());
                int olsStatus=m.get("OLS_STATUS")== null ? -1:Integer.parseInt(m.get("OLS_STATUS").toString());
                int olQta=m.get("OL_QTA")== null ? 0:Integer.parseInt(m.get("OL_QTA").toString());
                int seq=m.get("ORDERNO")==null?0:Integer.parseInt(m.get("ORDERNO").toString());
                String singleNo=m.get("SINGLE_NO") == null ? "":m.get("SINGLE_NO").toString();

                //判断是否可以首检
                if(olQta>2&&seq == 1)
                {
                    issj="1";
                }
                else
                {
                    issj="0";
                }
                m.put("issj", issj);

                //判断是否可以自检
                m.put("iszj", "1");
            }
            map.put("maps", maps);

            //1 获取跨月工时
            double kygs=0;
            //2 判断是否提交了专检
            int zjFlag=0;
            String cpFlag=mp.getCpFlag();//工序/工步标识
            int laSta=Integer.parseInt(mp.getLaStatus()) ;//任务状态
            if(cpFlag.equals("工序")&&laSta>=45)
            {
                zjFlag=1;
            }
            else
            {
                zjFlag=0;
            }
            map.put("kygs", kygs);
            map.put("sumCpRaTime", sumCpRaTime);
            map.put("zjFlag", zjFlag);
        }
        return map;
    }

    //根据派工任务获取设备信息及设备绑定加工人员，获取报工人列表
    @RequestMapping(value = "/getBgrList", method = RequestMethod.GET)
    public R getBgrList(@RequestParam(value = "maCodice", defaultValue = "") String maCodice)
    {
        QueryWrapper<BasDevPeople> bdpwrapper=new QueryWrapper<>();
        bdpwrapper.select("personid","personname").eq("devnum",maCodice);
        List<BasDevPeople> bdpList= bdpSvr.list(bdpwrapper);
        return R.ok().put("info",bdpList);
    }

    //工时汇报(含跨月)-保存
    @RequestMapping(value = "/saveProcessRep", method = RequestMethod.GET)
    public R saveProcessRep(@RequestParam(value = "laid", defaultValue = "") String laId,
                            @RequestParam(value = "osid", defaultValue = "") String osId,
                            @RequestParam(value = "sl", defaultValue = "") int sl,
                            @RequestParam(value = "gs", defaultValue = "") double gs,
                            @RequestParam(value = "bgr", defaultValue = "") String bgr,
                            @RequestParam(value = "singleNo", defaultValue = "") String singleNo,
                            @RequestParam(value = "ty", defaultValue = "0") int ty)
    {
        //获取当前用户信息
        String usernum = securityUtils.getCurrentUser().getUserName();
        int laqty=0;

        ManuProcess mp = manuProcessSvr.getById(laId);
        if(mp!=null)
        {
            String isPause=mp.getStopStatus()==null||mp.getStopStatus().isEmpty()?"0":mp.getStopStatus();
            if(isPause.equals("1"))
            {
                return R.ok().put("info", "该任务已暂停，无法报工!");
            }

            laqty= (int) mp.getLaQntprv();
        }
        WsProRep wpr=new WsProRep();
        String wprId=UUID.randomUUID().toString().replace("-","");
        wpr.setId(wprId);
        wpr.setLaId(laId);
        wpr.setOsId(osId);
        wpr.setQty(sl);
        wpr.setFbTime(gs);
        wpr.setFbMan(bgr);
        wpr.setFbDate(new Date());
        wpr.setSingleno(singleNo);
        wpr.setCreater(usernum);
        wpr.setLaqty(laqty);
        wpr.setIsky(ty);
        if(wprSvr.save(wpr))
        {
            List<String> parse = (List<String>) JSON.parse(osId);
            for(String osid : parse)
            {
                //查询该单件在工序单件表中记录是否有记录，无则新增，有则更新
                QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
                wpswrap.eq("os_id",osid).eq("la_id",laId);
                int wpscun=wpSvr.count(wpswrap);
                if(wpscun>0)
                {
                    List<WsProSingle> wpsList=wpSvr.list(wpswrap);
                    for(WsProSingle wps : wpsList)
                    {
                        wps.setFbId(wprId);
                        if(!wpSvr.updateById(wps))
                        {
                            return R.error().put("msg","工序单件表更新失败："+wprId);
                        }
                    }
                }
                else
                {
                    WsProSingle wps=new WsProSingle();
                    wps.setOsId(osid);
                    wps.setLaId(laId);
                    wps.setOlsStatus("16");
                    wps.setFgTimes(0);
                    wps.setBhTimes(0);
                    wps.setFbId(wprId);

                    if(!wpSvr.save(wps))
                    {
                        return R.error().put("msg","工序单件表新增保存失败："+wprId);
                    }
                }
            }
            return R.ok();
        }
        else
        {
            return R.error().put("msg","工序报工表新增保存失败："+wprId);
        }
    }

    //撤销工时汇报-保存
    @RequestMapping(value = "/cancelProcessRep", method = RequestMethod.GET)
    public R cancelProcessRep(@RequestParam(value = "wpids", defaultValue = "") String wpids)
    {
        List<String> wpidList = (List<String>) JSONArray.parse(wpids);
        //获取当前用户信息
        String usernum=securityUtils.getCurrentUser().getUserName();
        boolean isContainKy=false;
        for(String wpid : wpidList)
        {
            QueryWrapper<WsProRep> wprwrap=new QueryWrapper<>();
            wprwrap.eq("id",wpid).eq("creater",usernum);
            int wpcun=wprSvr.count(wprwrap);
            if(wpcun == 0)
            {
                return R.ok().put("msg","非当前用户提交的报工记录，无法撤销。");
            }
            else
            {
                WsProRep wpr=wprSvr.getOne(wprwrap);
                int isKy=wpr.getIsky();
                if(isKy==1)
                {
                    isContainKy=true;
                }
                wprSvr.removeById(wpid);
            }
        }
        if(isContainKy)
        {
            return R.ok().put("msg","跨月汇报工时无法撤销，其他已撤销。");
        }
        else
        {
            return R.ok().put("msg","已撤销。");
        }
    }

    //任务管理 点击 暂停
    @RequestMapping(value = "/pauseReport", method = RequestMethod.GET)
    public R PauseReport(@RequestParam("laId") String laId,
                         @RequestParam("reas") String reas,
                         @RequestParam("maco") String maco)
    {
        //获取当前用户信息
        String usernum=securityUtils.getCurrentUser().getUserName();
        String oldSta="";
        ManuProcess mp=manuProcessSvr.getById(laId);
        if(mp==null)
        {
            return R.error().put("stat", "获取任务信息失败，请稍后再试或联系管理员。");
        }
        oldSta=mp.getLaStatus();
        //是否有暂停未恢复记录
        QueryWrapper<WsProPause> wppwrap=new QueryWrapper<>();
        wppwrap.eq("la_id",laId).isNull("hfsj");
        int wppcun=wppSvr.count(wppwrap);
        if(wppcun>0)
        {
            return R.error().put("stat", "暂停过，表La_zanting有重复记录.");
        }
        else
        {
            WsProPause wpp=new WsProPause();
            wpp.setLaId(laId);
            wpp.setMacodiec(maco);
            wpp.setOldstatus(oldSta);
            wpp.setZtsj(new Date());
            wpp.setZtyy(reas);
            wpp.setZter(usernum);
            if(wppSvr.save(wpp))
            {
                //更新任务单信息
                mp.setLaStatus("23");
                mp.setStopStatus("1");
                manuProcessSvr.updateById(mp);

                //释放 设备正在加工的任务ID
                QueryWrapper bdevwrap=new QueryWrapper();
                bdevwrap.eq("deviceid",maco);
                BasDevice dev=basDevSvr.getOne(bdevwrap);
                if(dev!=null)
                {
                    dev.setLaid("");
                    basDevSvr.updateById(dev);
                }

                //暂停 设置设备使用记录
                int res = setChangeInfos(laId, maco);
                if (res == 0) {
                    //调用mmc接口
                    getiInterface(laId,"23");
                    return R.ok().put("stat", "任务已暂停。");
                } else if (res == 1) {
                    return R.error().put("stat", "设置原纪录的结束时间失败");
                } else if (res == 2){
                    return R.error().put("stat", "新增交接纪录失败。");
                }
                else
                {
                    return R.error().put("stat", "未找到设备交接纪录。");
                }
            }
            else {
                return R.error().put("stat", "暂停失败。");
            }
        }
    }

    //工艺查看
//    @DS("slave_4")
    @RequestMapping(value = "/ProcessView", method = RequestMethod.GET)
    public R RecoveryReport(@RequestParam("laId") String laId,
                            @RequestParam("maco") String maco,
                            @RequestParam("laCodseq") String laCodseq,
                            @RequestParam("projectno") String projectno,
                            @RequestParam("snodeid") String snodeid,
                            @RequestParam("arcodice") String arcodice,
                            HttpServletRequest request){
        String clientIpAddress = IPUtils.getClientIpAddress(request);
        Map<String,String> param = new HashMap<>();
        param.put("projectno",projectno);
        param.put("snodeid",snodeid);
        param.put("arcodice",arcodice);
        param.put("laCodseq",laCodseq);
        param.put("ip",clientIpAddress);
        //tempTaskService.insertPdmFile(param);
        return R.ok().put("info", clientIpAddress);
    }

    //任务管理 点击 恢复
    @RequestMapping(value = "/recoveryReport", method = RequestMethod.GET)
    public R RecoveryReport(@RequestParam("laId") String laId,
                            @RequestParam("maco") String maco)
    {
        //查询暂停前状态
        QueryWrapper<WsProPause> wppwrap=new QueryWrapper<>();
        wppwrap.eq("la_id",laId).isNull("hfsj");
        WsProPause wpp =wppSvr.getOne(wppwrap);
        String oldSta="15";
        if(wpp!=null)
        {
            oldSta=wpp.getOldstatus();
            //设置恢复时间
            wpp.setHfsj(new Date());
            wppSvr.updateById(wpp);
        }

        //更新任务订单状态，释放暂停状态
        ManuProcess mp=manuProcessSvr.getById(laId);
        if(mp==null)
        {
            return R.error().put("stat", "获取任务信息失败，请稍后再试或联系管理员。");
        }
        mp.setLaStatus(oldSta);
        mp.setStopStatus("0");
        manuProcessSvr.updateById(mp);

        //更新设备正在加工的任务ID
        QueryWrapper bdevwrap=new QueryWrapper();
        bdevwrap.eq("deviceid",maco);
        BasDevice dev=basDevSvr.getOne(bdevwrap);
        if(dev!=null)
        {
            dev.setLaid(laId);
            basDevSvr.updateById(dev);
        }

        //恢复 设置设备使用记录
        int res = setChangeInfos(laId, maco);
        if (res == 0) {
            //调用mmc接口
            getiInterface(laId,oldSta);
            return R.ok().put("stat", "交接记录新增成功");
        } else if (res == 1) {
            return R.error().put("stat", "设置原纪录的结束时间失败");
        } else if (res == 2){
            return R.error().put("stat", "新增交接纪录失败。");
        }
        else
        {
            return R.error().put("stat", "未找到设备交接纪录。");
        }
    }

    //根据gfId，交接班记录表2是否有记录，没有则新增一条记录
    private boolean setWorkChangeLBygfid(String laId, String macodice)
    {
        String gfId=wdcSvr.getMaxIdByma(macodice);
        if(gfId==null ||gfId.isEmpty())
        {
            return false;
        }
        else
        {
            //根据gfid在交接班记录表2中查找记录，如果没有，则新增一条
            QueryWrapper<WsWorkChangeLL> wwclwrap=new QueryWrapper<>();
            wwclwrap.eq("gf_id",gfId).isNotNull("time_begin").isNull("time_end");
            int wwclcun=wwclSvr.count(wwclwrap);
            if(wwclcun==0)
            {
                WsWorkChangeLL wwcl=new WsWorkChangeLL();
                wwcl.setGfId(gfId);
                wwcl.setLaId(laId);
                wwcl.setTimeBeginLa(new Date());
                wwcl.setTimeEndLa(null);
                wwcl.setTimeBegin(new Date());
                wwcl.setTimeEnd(null);
                wwcl.setTimeDuration(null);
                wwcl.setAcquireHour(null);
                wwcl.setDiMatricoBegin("0");
                wwcl.setType("0");
                wwclSvr.save(wwcl);
            }
            return true;
        }
    }
    //更新交接班信息表
    private void setWorkChangeInfo(String laId,String maCodice)
    {
        if(setWorkChangeByLaid(laId,maCodice))
        {
            //更新交接班任务信息2 Type=0，下班时间
            wwclSvr.upWorkChangeLs(laId);
            //新增 交接班任务信息2
            wwcSvr.insWorkChangesByLaid(laId);
            //更新交接班任务信息2的Type=1
            wwclSvr.upWorkChangeLTypeBylaid(laId);
        }
    }

    //更新交接班记录
    private int setChangeInfos(String laId, String macodice)
    {
        //查找设备交接表最近的交接记录
        QueryWrapper<WsDevChange> wdcwrap=new QueryWrapper<>();
        wdcwrap.eq("ma_codice",macodice).isNull("time_end")
                .isNotNull("time_begin");
        int wdccun=wdcSvr.count(wdcwrap);
        if(wdccun>0)
        {
            if(setWorkChangeByLaid(laId,macodice))
            {
                return 0;//成功
            }
            else
            {
                return 2;//新增纪录失败
            }
        }
        else
        {
            return 0;//未找到设备交接纪录
        }
    }

    //根据任务Id，处理交接班记录信息，有记录则先更新，再新增一条记录
    private boolean setWorkChangeByLaid(String laId, String macodice)
    {
        String gfId=wdcSvr.getMaxIdByma(macodice);
        if(gfId==null ||gfId.isEmpty())
        {
            return false;
        }
        else
        {
            //根据该记录查询交接班记录
            QueryWrapper<WsWorkChange> wwcwrap=new QueryWrapper<>();
            wwcwrap.eq("gf_id",gfId).isNotNull("time_begin").isNull("time_end");
            int wwccun=wwcSvr.count(wwcwrap);
            //有记录则设置原纪录的结束时间，并新增一条记录，没有，则直接新增一条记录
            if(wwccun>0)
            {
                wwcSvr.upWorkChanges(gfId);
            }

            //交接班记录 添加一条数据
            WsWorkChange wwc =new WsWorkChange();
            wwc.setGfId(gfId);
            wwc.setLaId(laId);
            wwc.setTimeBeginLa(new Date());
            wwc.setTimeEndLa(null);
            wwc.setTimeBegin(new Date());
            wwc.setTimeEnd(null);
            wwc.setTimeDuration(null);
            wwc.setAcquireHour(null);
            wwc.setDiMatricoBegin("0");
            if(wwcSvr.save(wwc))
            {
                return true;
            }
            else
            {
                return false;
            }
        }
    }

    //根据当前登录人,获取当前用户所在部门的库位信息
    @RequestMapping(value = "/getKwList", method = RequestMethod.GET)
    public R getKwList(@RequestParam(value = "maCodice", defaultValue = "") String maCodice)
    {
        //获取当前用户所在部门的库位信息
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();
        QueryWrapper<storageMaintenance> smwrapper=new QueryWrapper<>();
        smwrapper.select("ps_name","ps_desc").eq("department",deptcode)
                .eq("wh_id",11).eq("k_type",1);
        List<storageMaintenance> smList=smSvr.list(smwrapper);
        return R.ok().put("info",smList);
    }

    //任务报工 点击 完工入库
    @RequestMapping(value = "/doneToStorage", method = RequestMethod.GET)
    public R doneToStorage(@RequestParam(value = "laid", defaultValue = "") String laId,
                           @RequestParam(value = "osid", defaultValue = "") String osId,
                           @RequestParam(value = "sl", defaultValue = "") int sl,
                           @RequestParam(value = "kw", defaultValue = "") String kw,
                           @RequestParam(value = "singleNo", defaultValue = "") String singleNo)
    {
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept = basDeptSvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        //获取当前登录人用户名
        String userNum=securityUtils.getCurrentUser().getUserName();
        String sNoList[] = singleNo.split(";");
        List<String> isIdList=(List<String>)JSON.parse(osId);
        int num = 0;
        for (int i = 0; i < sNoList.length; i++)
        {
            String sno = sNoList[i];
            String osid=isIdList.get(i);
            //判断半成品条码
            QueryWrapper<BasSingleinfo> wswrap=new QueryWrapper<>();
            wswrap.eq("single_no",sno);
            int bscun = basSingleSvr.count(wswrap);
            if(bscun == 0)
            {
                return R.error().put("msg","非半成品条码，无法入半成品库!");
            }
            else
            {
                //根据单件号查询物料条码信息
                QueryWrapper<MaterialQCode> mcwrap=new QueryWrapper<>();
                mcwrap.eq("erp_code",sno);
                MaterialQCode mc=mcSvr.getOne(mcwrap);
                if(mc!=null)
                {
                    String mNum = mc.getMNum();
                    String mNo = mc.getMNo();
                    String ljth=mc.getArCodice();
                    String coCodice = mc.getCoCodice();
                    String olCodice = mc.getOlCodice();
                    String mName = mc.getMName();
                    String jldw = mc.getJldw();

                    //根据单号和部门查询物料库存明细
                    QueryWrapper<materialIn> miwrap=new QueryWrapper<>();
                    miwrap.eq("wh_id",11).eq("ps_name",kw).eq("erp_code",sno);
                    int micun=minSvr.count(miwrap);
                    if(micun>0)
                    {
                        //已入库一次
                        continue;
                    }
                    else
                    {
                        //入库--先更新库存明细表，再更新库位库存总表，最后更新库存总表
                        //更新库存明细表
                        materialIn mi=new materialIn();
                        mi.setArCodice(mNum);
                        mi.setFsUser(userNum);
                        mi.setCreateDate(new Date());
                        mi.setCreateUser(userNum);
                        mi.setQty((float)1);
                        mi.setWsStatus(1);
                        mi.setWhId("11");
                        mi.setPsName(kw);

                        mi.setErpCode(sno);
                        mi.setCoCodice(coCodice);
                        mi.setProjectnumber(ljth);
                        mi.setOlCodice(olCodice);
                        mi.setDepartment(deptcode);
                        mi.setLaId(laId);
                        minSvr.save(mi);

                        //更新库位库存总表 根据库位和物料编码，有记录，则更新，没有则新增一条
                        QueryWrapper<StLostocktotals> swrap=new QueryWrapper<>();
                        swrap.eq("ps_name",kw).eq("ar_codice",mNum);
                        int sltcun=sltSvr.count(swrap);
                        if(sltcun>0)
                        {
                            StLostocktotals slt=sltSvr.getOne(swrap);
                            slt.setQty(slt.getQty()+sl);
                            slt.setLasttime(new Date());
                            sltSvr.updateById(slt);
                        }
                        else{
                            StLostocktotals slt=new StLostocktotals();
                            slt.setWhId("11");
                            slt.setDepartment(deptcode);
                            slt.setPsName(kw);
                            slt.setArCodice(mNum);
                            slt.setMNo(mNo);
                            slt.setMName(mName);
                            slt.setCoCodice(coCodice);
                            slt.setOlCodice(olCodice);
                            slt.setErpCode(sno);
                            slt.setQty((float)1);
                            slt.setJldw(jldw);
                            slt.setCreatetime(new Date());
                            slt.setLasttime(new Date());
                            slt.setIspreview(0);

                            sltSvr.save(slt);
                        }

                        //更新库存总表
                        QueryWrapper<StStocktotals> sstwrap =new QueryWrapper<>();
                        sstwrap.eq("wh_id",11).eq("ar_codice",mNum).eq("department",deptcode);
                        int sstcun=sstSvr.count(sstwrap);
                        if(sstcun>0)
                        {
                            StStocktotals sst=sstSvr.getOne(sstwrap);
                            sst.setQty(sst.getQty()+sl);
                            sst.setLastDate(new Date());
                            sstSvr.updateById(sst);
                        }
                        else
                        {
                            StStocktotals sst=new StStocktotals();
                            sst.setWhId("11");
                            sst.setArCodice(mNum);
                            sst.setQty((float)1);
                            sst.setCreateDate(new Date());
                            sst.setLastDate(new Date());
                            sst.setDepartment(deptcode);
                            sstSvr.save(sst);
                        }

                        //更新工序单件信息表中的入库数量
                        QueryWrapper<WsProSingle> wpswrap=new QueryWrapper<>();
                        wpswrap.eq("la_id",laId).eq("os_id",osid);
                        WsProSingle wps= wpSvr.getOne(wpswrap);
                        if(wps!=null)
                        {
                            wps.setInqty(1);
                            wpSvr.updateById(wps);
                        }
                    }
                }
            }
            num++;
        }
        return R.ok().put("msg", num);
    }

    //点击 呼叫 按钮 更新配送时间
    @RequestMapping(value = "/setpstime", method = RequestMethod.GET)
    public R setPStime(@RequestParam(value = "laId", defaultValue = "") String laId,
                       @RequestParam(value = "ty", defaultValue = "") String ty)
    {
        //获取当前用户登录名
        String usernum=securityUtils.getCurrentUser().getUserName();

        QueryWrapper<MesDispatch> mdwrap=new QueryWrapper<>();
        mdwrap.eq("la_id",laId).eq("ps_type",ty);
        MesDispatch md=mesDispatchSvr.getOne(mdwrap);
        if(md!=null)
        {
            md.setLaDtinprv(new Date());
            md.setHujiaoman(usernum);
            md.setHujiaodate(new Date());
            if(mesDispatchSvr.updateById(md))
            {
                //更新分录
                QueryWrapper<MesDispatchInfo> mdiwrap=new QueryWrapper<>();
                mdiwrap.eq("ps_mainid",md.getId());
                List<MesDispatchInfo> mdilist=mesDispatchInfoSvr.list(mdiwrap);
                if(mdilist!=null&&mdilist.size()>0)
                {
                    for(int i=0;i<mdilist.size();i++)
                    {
                        MesDispatchInfo mdi=mdilist.get(i);
                        mdi.setLaDtinprv(new Date());
                        if(!mesDispatchInfoSvr.updateById(mdi))
                        {
                            return R.error().put("msg", "配送任务分录更新失败，请稍后重新或联系管理员。");
                        }
                    }
                    return R.ok().put("msg", "呼叫成功，已更新配送任务计划开始时间。");
                }
                else
                {
                    return R.error().put("msg", "未找到配送任务分录信息，请稍后重新或联系管理员。");
                }
            }
            else
            {
                return R.error().put("msg", "配送任务主表更新失败，请稍后重新或联系管理员。");
            }
        }
        else
        {
            return R.error().put("msg", "未找到配送任务信息，请稍后重新或联系管理员。");
        }
    }
}
