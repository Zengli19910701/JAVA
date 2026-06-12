package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.production.entity.ManufOrderDetails;
import com.example.demo.production.entity.ProcCheck;
import com.example.demo.production.entity.MotorDetail;
import com.example.demo.production.entity.Offer;
import com.example.demo.production.model.*;
import com.example.demo.production.entity.PlanMotor;
import com.example.demo.production.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

import java.util.*;

@RestController
@RequestMapping("/prodProcess")
public class ProdProcessController extends BaseController {

    @Autowired
    private ProdProcessService prodProcessService;

    @Autowired
    private ProcCheckService procCheckService;

    @Autowired
    private MotorDetailService motorDetailService;

    @Autowired
    private PlanMotorService planMotorService;

    @Autowired
    private ManufOrderDetailsService manufOrderDetailsService;

    @Autowired
    IFile iFile;
    @Autowired
    OfferService offerService;
    @Autowired
    NodeService nodeService;
    @Autowired
    private SecurityUtils securityUtils;

    //工具方法
   public String getString(Map<String,String> obj,String key) {
        return obj.get(key) != null ? obj.get(key):"";
    }

    //    @AceAuth("获取生产任务列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "prodNumber") String prodNumber,
                  @RequestParam(value = "deptName") String deptName,
                  @RequestParam(value = "clientName") String clientName,
                  @RequestParam(value = "orderState") String orderState,
                  @RequestParam(value = "needDelitimeStart") String needDelitimeStart,
                  @RequestParam(value = "needDelitimeEnd") String needDelitimeEnd) {

        Page<ProdProcessModel> page = new Page<>(current, size);
        IPage<ProdProcessModel> pageList = prodProcessService.queryProdProcessList(page, search, prodNumber, deptName, clientName, orderState, needDelitimeStart, needDelitimeEnd);
        return R.ok().put("page", pageList);
}
    //获取生产任务清单
    @RequestMapping(value = "/listMisson")
    public R listMisson(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "prodNumber") String prodNumber,
                  @RequestParam(value = "deptName") String deptName,
                  @RequestParam(value = "clientName") String clientName,
                  @RequestParam(value = "orderState") String orderState,
                  @RequestParam(value = "missState") String missState) {

        Page<ProdProcessModel> page = new Page<>(current, size);
        IPage<ProdProcessModel> pageList = prodProcessService.queryProdMissionList(page, search, prodNumber, deptName, clientName, orderState,missState);
        return R.ok().put("page", pageList);
    }

    //获取空库位信息
    @RequestMapping(value = "/listEmptyLocation")
    public R listEmptyLocation(@RequestParam(value = "current", defaultValue = "1") Integer current,
                        @RequestParam(value = "size", defaultValue = "10") Integer size,
                        @RequestParam(value = "search") String search) {

        Page<EmptyLocationModel> page = new Page<>(current, size);
        IPage<EmptyLocationModel> pageList = prodProcessService.getEmptyLocation(page, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ProdProcessModel prodProcessModel = prodProcessService.getById(id);
        return R.ok().put("instance", prodProcessModel);
    }

    @RequestMapping(value = "findProdProcessInfo/{id}", method = RequestMethod.GET)
    public R findErpOrderInfo(@PathVariable("id") String id) {
        ProdProcessModel prodProcessModel = prodProcessService.findProdProcessInfo(id);
        List<Offer> list = offerService.list(new QueryWrapper<Offer>().eq("joint_id", id).orderByAsc("sequence"));

        return R.ok().put("instance", prodProcessModel).put("list", list);
    }


    @RequestMapping(value = "/updateOrderInfo", method = RequestMethod.PUT)
    public R updateOrderInfo(@RequestBody ProdProcessModel instance) {
        if (prodProcessService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "/receiveProcess", method = RequestMethod.POST)
    public R receiveProcess(@RequestBody Map<String, Object> param) {

        Map<String, String> obj = (Map<String, String>) param.get("datas");

        Map<String,String> map = new HashMap<String,String>();


        if(obj.get("currProcnumber") != null && obj.get("batchNumber") != null
                && obj.get("missState") != null  && param.get("userName") != null){
            map.put("batchNumber",obj.get("batchNumber"));
            map.put("lineNumber",obj.get("lineNumber"));
            map.put("procnumber",obj.get("currProcnumber"));
            map.put("userName",param.get("userName").toString());
            ManufOrderDetails manufOrderDetails = new ManufOrderDetails();
            manufOrderDetails.setId(getString(obj,"id"));
            manufOrderDetails.setOrderstate("工作中");
            if(obj.get("missState").equals("未领工") && obj.get("orderState").equals("已派工")) {
                //更改订单状态
                manufOrderDetailsService.updateById(manufOrderDetails);
            }
            prodProcessService.receiveProcess(map);
            return R.ok("领工成功");

        }else{
            return R.ok("领工失败，请查看数据是否缺失！");
        }

    }

    @RequestMapping(value = "/inStorage", method = RequestMethod.POST)
    public R inStorage(@RequestBody Map<String, Object> param) {

        Map<String, String> obj = (Map<String, String>) param.get("datas");
        Map<String,String> map = new HashMap<String,String>();
        String batchNumber = getString(obj, "batchNumber");
        String deptName = getString(obj, "deptName");
        String prodNumber = getString(obj, "prodNumber");
        String modId = getString(obj, "modId");
        String mateCode = getString(obj, "mateCode");
        String dispNumber = getString(obj, "ordeNumber");//派工数量
        String lineNumber = getString(obj, "lineNumber");
        String resoNumber = getString(obj, "resoNumber");
        String userName = securityUtils.getCurrentUser().getRealName();
        String cPosCode = param.get("cPosCode") != null ? param.get("cPosCode").toString():"";
        String cwhCode = param.get("cwhCode") != null ? param.get("cwhCode").toString():"";
        String instNumber = param.get("instNumber") != null ? param.get("instNumber").toString():"";//入库数量
        String isfullinStorage = param.get("isfullinStorage") != null ? param.get("isfullinStorage").toString():"";
        ArrayList ids = (ArrayList) param.get("ids");
        //ERP生产入库单入库
        Map<String,String> inStorage = new HashMap<String,String>();
        inStorage.put("cwhCode",cwhCode);//仓库编码
        inStorage.put("deptName",deptName);//部门名称
        inStorage.put("prodNumber",prodNumber);//生产订单号
        inStorage.put("modId",modId);//生产订单子件id
        inStorage.put("mateCode",mateCode);//生产订单子件id
        inStorage.put("dispNumber",instNumber);//入库数量
        inStorage.put("lineNumber",lineNumber);//行号
        inStorage.put("resoNumber",resoNumber);//来源订单号
        inStorage.put("cposCode",cPosCode);//库位编码
        inStorage.put("userName",userName);//入库人
        prodProcessService.insertRdrecord10(inStorage);
        System.out.println("ERP入库操作");
        //MES本地入库单入库:新增入库明细表
        //生产订单状态修改：判断是否全部入库
        System.out.println("生产计划信息");
       //电机入库状态修改
        MotorDetail motorDetail = new MotorDetail();
        for (int i = 0;i <= ids.size()-1;i++){
            motorDetail.setId(ids.get(i).toString());
            motorDetail.setInstorageflag("1");
            motorDetailService.updateById(motorDetail);
        }
        //更改订单状态
        if(isfullinStorage.equals("1")){
            ManufOrderDetails manufOrderDetails = new ManufOrderDetails();
            manufOrderDetails.setId(getString(obj,"id"));
            manufOrderDetails.setOrderstate("已入库");
            if(obj.get("orderState").equals("待入库")) {
                manufOrderDetailsService.updateById(manufOrderDetails);
            }
        }
        return R.ok("操作成功");
    }

    @RequestMapping(value = "/submitProcess", method = RequestMethod.POST)
    public R submitProcess(@RequestBody Map<String, Object> param) {

        Map<String, String> obj = (Map<String, String>) param.get("datas");
        Map<String,String> map = new HashMap<String,String>();
        String currProcumber = getString(obj, "currProcnumber");
        String batchNumber = getString(obj, "batchNumber");
        String isneedCheck = getString(obj, "isneedCheck");
        String missState = getString(obj, "missState");
        String islastProcess = getString(obj, "islastProcess");
        String isneedMaterials = getString(obj, "isneedMaterials");
        String userName = param.get("userName") != null ? param.get("userName").toString():"";

        if(currProcumber != "" && batchNumber != "" && isneedCheck != ""  && missState != ""  &&
            islastProcess != ""  && isneedMaterials != ""  && userName != ""){

            map.put("batchNumber",batchNumber);
            map.put("procnumber",currProcumber);
            map.put("userName",userName);
            map.put("missState",missState);

            if(missState.equals("已开工")){
                if(isneedCheck.equals("1")) {
                    map.put("missState","提交专检");
                }else{
                    map.put("missState","任务完成");
                }
                prodProcessService.submitProcessZj(map);
            }else {
                map.put("missState","任务完成");
                prodProcessService.submitProcessWg(map);
            }

            if(islastProcess.equals("1")) {

                //更改订单状态
                ManufOrderDetails manufOrderDetails = new ManufOrderDetails();
                manufOrderDetails.setId(getString(obj,"id"));
                manufOrderDetails.setOrderstate("待入库");
                if(obj.get("orderState").equals("工作中")) {
                    //更改订单状态
                    manufOrderDetailsService.updateById(manufOrderDetails);
                }
            }
            return R.ok("操作成功");

        }
        return R.ok("操作失败，请查看数据是否缺失！");
    }

    public  String getUuid() {
        return UUID.randomUUID().toString().replace("-", "" );
    }

    //获取电机计划明细
    @RequestMapping(value = "/getprepMatedetail", method = RequestMethod.GET)
    public R getprepMatedetail(@RequestParam(value = "current", defaultValue = "1") Integer current,
                               @RequestParam(value = "size", defaultValue = "10") Integer size,
                               @RequestParam(value = "batchNumber") String batchNumber,
                               @RequestParam(value = "procName") String procName) {

        String isneedPrepmaterial = "是";
        Map<String,String> map = new HashMap<String,String>();
        if(batchNumber != null  && procName != null){

            map.put("batchNumber",batchNumber);
            map.put("procName",procName);
            Page<planMotorModel> page = new Page<>(current, size);
            IPage<planMotorModel> planMotors = prodProcessService.getprepMatedetail(page,batchNumber,procName);
            if(planMotors.getRecords().size() > 0) {
                if(planMotors.getRecords().get(0).getPrepmateName() == null || planMotors.getRecords().get(0).getPrepmateName() == ""){
                    isneedPrepmaterial = "否";
                }
            }

            return R.ok().put("page", planMotors).put("isneedPrepmaterial",isneedPrepmaterial);

        }else{
            return R.ok("报工失败，请查看数据是否缺失！");
        }

    }

    //获取自检表单条信息
    @RequestMapping(value = "/getCheckInfo/{id}", method = RequestMethod.GET)
    public R getSelfCheckInfo(@PathVariable("id") String id) {
        ProcCheck procCheck = procCheckService.getById(id);
        return R.ok().put("instance", procCheck);
    }

    //获取自检表信息
    @RequestMapping(value = "/getProcCheckList", method = RequestMethod.GET)
    public R getProcCheckList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                               @RequestParam(value = "size", defaultValue = "10") Integer size,
                               @RequestParam(value = "batchNumber") String batchNumber,
                               @RequestParam(value = "procName") String procName,
                               @RequestParam(value = "search") String search) {

        Map<String,String> map = new HashMap<String,String>();
        if(batchNumber != null  && procName != null){

            map.put("batchNumber",batchNumber);
            map.put("procName",procName);
            Page<ProcCheckModel> page = new Page<>(current, size);
            IPage<ProcCheckModel> procChecks = procCheckService.getProcCheckList(page,batchNumber,procName,search);


            return R.ok().put("page", procChecks);

        }else{
            return R.ok("报工失败，请查看数据是否缺失！");
        }

    }

    //保存自检信息表
    @RequestMapping(value = "/saveAndUpdateProcCheckInfo", method = RequestMethod.POST)
    public R saveProcCheckInfo(@RequestBody ProcCheck instance) {

        if(instance.getChecktype().equals("自检")) {
            instance.setZjtime(new Date());
            instance.setZjman(securityUtils.getCurrentUser().getRealName());
            instance.setCheckresult("合格");
        }else {
            instance.setSpectime(new Date());
            instance.setSpecman(securityUtils.getCurrentUser().getRealName());
            instance.setSpeccheckresult("合格");
        }


        if (procCheckService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //修改自检信息表
    @RequestMapping(value = "/saveAndUpdateProcCheckInfo", method = RequestMethod.PUT)
    public R updateProcCheckInfo(@RequestBody ProcCheck instance) {

        if(instance.getChecktype().equals("自检") && instance.getSpeccheckresult() != null) {
            instance.setSpectime(new Date());
            instance.setSpecman(securityUtils.getCurrentUser().getRealName());
        }

        if (procCheckService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }

    }

    //删除自检信息表
    @RequestMapping(value = "/deleteProcCheckInfo", method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (procCheckService.removeByIds(Arrays.asList(ids))) {
        return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //绑定备料信息
    @RequestMapping(value = "/updatePlanMotor", method = RequestMethod.PUT)
    public R updatePlanMotor(@RequestBody PlanMotor instance) {

        if( instance.getPrepmatecode() != null && instance.getPrepmatecode() != "") {
            instance.setIsbinding("是");
        }

        if (planMotorService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }

    }

    //获取电机明细表
    @RequestMapping(value = "/getMotorDetailList", method = RequestMethod.GET)
    public R getMotorDetailList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "10") Integer size,
                              @RequestParam(value = "batchNumber") String batchNumber,
                              @RequestParam(value = "inStorageFlag") String inStorageFlag,
                              @RequestParam(value = "search") String search) {

        Map<String,String> map = new HashMap<String,String>();
        if(batchNumber != null  && batchNumber != ""){

            map.put("batchNumber",batchNumber);
            Page<MotorDetailModel> page = new Page<>(current, size);
            IPage<MotorDetailModel> motoDetail = motorDetailService.getMotorDetailList(page,batchNumber,inStorageFlag,search);
            return R.ok().put("page", motoDetail);

        }else{
            return R.ok("失败，请查看数据是否缺失！");
        }

    }

    //修改电机明细表
    @RequestMapping(value = "/saveAndUpdateMotoDetailInfo", method = RequestMethod.PUT)
    public R updateMotoDetailInfo(@RequestBody MotorDetail instance) {

//        if(instance.getChecktype().equals("自检") && instance.getSpeccheckresult() != null) {
//            instance.setSpectime(new Date());
//            instance.setSpecman(securityUtils.getCurrentUser().getRealName());
//        }

        if (motorDetailService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }

    }




}