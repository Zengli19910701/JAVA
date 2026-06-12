package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.service.BasKniftoolsService;
import com.example.demo.basic.service.BasProjectService;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.demoApi.DemoService;
import com.example.demo.demoApi.WebServiceDemoImplService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.*;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import com.example.demo.wsdl.IERPService;
import com.example.demo.wsdl.RESULT;
import com.example.demo.wsdl.SERPService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Distribution")
@Slf4j
public class DistributionController extends BaseController {

    @Autowired
    private MesDispatchService mesDispatchService;
    @Autowired
    private materialOutService materialOutService;
    @Autowired
    private MesDispatchInfoService mesDispatchInfoService;
    @Autowired
    private IAceCode iAceCode;
    @Autowired
    private BasProjectService basProjectService;
    @Autowired
    private ElectornicLabelQueueService electornicLabelQueueService;
    @Autowired
    private LikuOpenlampService likuOpenlampService;
    @Autowired
    private getInterfaceService getInterfaceService;
    @Autowired
    private kniftoolsManageService kniftoolsmanageService;
    @Autowired
    private WCSService wcsService;


    @RequestMapping(value = "getList", method = RequestMethod.GET)
    public R getList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                     @RequestParam(value = "size", defaultValue = "10") Integer size,
                     @RequestParam(value = "userId") String userId,
                     @RequestParam(value = "searchModel1", defaultValue = "") String searchModel1) {
        DSerchModel fsearchModel = JSONObject.parseObject(searchModel1, DSerchModel.class);
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        fsearchModel.setDEPARTMENT(department);
        Page<MesDispatchModel> page = new Page<>(current, size);
        IPage<MesDispatchModel> pageList = mesDispatchService.getDList(page, fsearchModel);
        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "manulist", method = RequestMethod.GET)
    public R manulist(@RequestParam(value = "id") String id,
                      @RequestParam(value = "userId") String userId) {
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        List<MesDispatchInfoModel> dispatchInfoList = mesDispatchInfoService.getDispatchByid(id);
        for (MesDispatchInfoModel map : dispatchInfoList) {
            String OLCodice = map.getOlcodice();
            if (OLCodice == null)
                OLCodice = "无";
            if (OLCodice.equals(""))
                OLCodice = "无";
            List<StLostocktotals> wcList = mesDispatchService.getCodeInfo(map.getArcodice(), department, map.getProjectno(), OLCodice);
            map.setCodelist(wcList);
            Object[] objects = wcList.toArray();
            //map.setCodeList1(objects);
        }
        return R.ok().put("instance", dispatchInfoList);
    }

    @RequestMapping(value = "sendList", method = RequestMethod.GET)
    public R sendList(@RequestParam(value = "id", defaultValue = "空") String id,
                      @RequestParam(value = "userId") String userId) {
        String msg = "";
        if (id.equals("空")) {
            return R.error("参数id为空！");
        }
        MesDispatch dispatch = mesDispatchService.getOne(new QueryWrapper<MesDispatch>().eq("ID", id));
        if (dispatch == null)
            return R.error("找不到配送任务！");
        dispatch.setPsrStatus(1);
        mesDispatchService.updateById(dispatch);
        List<MesDispatchInfo> dispatchInfoList = mesDispatchInfoService.list(new QueryWrapper<MesDispatchInfo>().eq("PS_MAINID", id));
        if (dispatchInfoList.size() > 0) {
            for (MesDispatchInfo map : dispatchInfoList) {
                map.setPsman(userId);
                map.setPsdate(new Date());
                map.setPsrStatus(1);
                if (!mesDispatchInfoService.updateById(map))
                    msg = msg + "清单中物料：" + map.getArDesart() + "配送失败。" + "\n";
            }
        }
        if (msg.equals(""))
            return R.ok("配送成功！");
        else
            return R.error(msg);
    }

    @RequestMapping(value = "/codeInfo", method = RequestMethod.GET)
    public R codeInfo(@RequestParam("arCodice") String arCodice, @RequestParam("projectno") String projectno,
                      @RequestParam("erpcode") String erpcode, @RequestParam("macodice") String macodice,
                      @RequestParam("userId") String userId, @RequestParam("olcodice") String olcodice) {
        if (olcodice == null)
            olcodice = "无";
        if (olcodice.equals(""))
            olcodice = "无";
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        List<StLostocktotalsModel> kwList = mesDispatchService.getCodeInfo1("0", arCodice, department, erpcode, projectno, olcodice, "");
        List<BasDevPeople> jsrlist = mesDispatchService.getfsmanlist(macodice);
        Map<String, Object> maplist = new HashMap<>();
        maplist.put("kwList", kwList);
        maplist.put("jsrlist", jsrlist);
        return R.ok().put("maplist", maplist);
    }

//    @RequestMapping(value = "savepre", method = RequestMethod.GET)
//    public R savepre1(@RequestParam(value = "arCodice") String arCodice,
//                      @RequestParam(value = "projectno") String projectno,
//                      @RequestParam(value = "erpcode") String erpcode,
//                      @RequestParam(value = "userId") String userId,
//                      @RequestParam(value = "olcodice") String olcodice,
//                      @RequestParam(value = "zd") String zd,
//                      @RequestParam(value = "psname") String psname,
//                      @RequestParam(value = "fsman") String fsman,
//                      @RequestParam(value = "outqty", defaultValue = "1") String outqty,
//                      @RequestParam(value = "drawno") String drawno,
//                      @RequestParam(value = "id") String id) {
//        String wsid = "无";
//        String PARENTID = materialOutService.selectDepartNo1(userId);
//        String department = materialOutService.selectDepartNo(PARENTID);
//        List<StLostocktotalsModel> kwList = mesDispatchService.getCodeInfo1(arCodice, department, erpcode, projectno, olcodice, psname);
//        if (kwList.size() > 0) {
//            materialIn material = materialOutService.getOne(new QueryWrapper<materialIn>().eq("WH_ID", kwList.get(0).getWhId()).eq("AR_CODICE", arCodice)
//                    .eq("FS_USER", fsman).eq("QTY", Float.valueOf(outqty)).eq("CREATE_USER", userId).eq("WS_STATUS", 2)
//                    .eq("PS_NAME", psname).eq("ERP_CODE", erpcode).eq("CO_CODICE", projectno).eq("DGJ_OUT_STATUS", 10)
//                    .eq("IS_TEMPORARY_STATUS", 0).eq("ISVALUE", 1).eq("TO_POSITION", zd).eq("ISPREVIEW", 1)
//                    .eq("NOTE", "配送出库"));
//            if (material == null) {
//                String code = iAceCode.getNextNum("znzz-szf-a", "wsid");
//                materialIn materialin = new materialIn();
//                materialin.setArCodice(arCodice);
//                materialin.setWsId(code);
//                materialin.setFsUser(fsman);
//                materialin.setCreateDate(new Date());
//                materialin.setQty(Float.valueOf(outqty));
//                materialin.setCreateUser(userId);
//                materialin.setWsStatus(2);
//                materialin.setWhId(kwList.get(0).getWhId());
//                materialin.setPsName(psname);
//                materialin.setErpCode(erpcode);
//                materialin.setCoCodice(projectno);
//                materialin.setProjectnumber(drawno);
//                materialin.setDepartment(department);
//                materialin.setOlCodice(olcodice);
//                materialin.setNote("配送出库");
//                materialin.setDgjOutStatus(10);
//                materialin.setIsTemporaryStatus(0);
//                materialin.setIsvalue(1);
//                materialin.setToPosition(zd);
//                materialin.setIspreview(2);
//                materialOutService.save(materialin);
//                if (materialOutService.save(materialin)) {
//                    MesDispatchInfo dispatchInfo = mesDispatchInfoService.getOne(new QueryWrapper<MesDispatchInfo>().eq("ID", id));
//                    dispatchInfo.setWsId(code);
//                    dispatchInfo.setPsCkMan(userId);
//                    dispatchInfo.setPsCkDate(new Date());
//                    mesDispatchInfoService.save(dispatchInfo);
//                    wsid = code;
//                    Map<String, Object> maplist = new HashMap<>();
//                    maplist.put("wsid", wsid);
//                    return R.ok().put("maplist", maplist);
//                } else
//                    return R.error("出库明细保存失败！");
//            }
//        }
//        return R.error("找不到库位库存！");
//    }

    @RequestMapping(value = "Submitinfo", method = RequestMethod.GET)
    public R Submitinfo(@RequestParam(value = "arCodice") String arCodice,
                        @RequestParam(value = "projectno") String projectno,
                        @RequestParam(value = "erpcode") String erpcode,
                        @RequestParam(value = "userId") String userId,
                        @RequestParam(value = "olcodice") String olcodice,
                        @RequestParam(value = "psname") String psname,
                        @RequestParam(value = "fsman") String fsman,
                        @RequestParam(value = "outqty", defaultValue = "1") String outqty,
                        @RequestParam(value = "drawno") String drawno,
                        @RequestParam(value = "id") String id) {
        if (olcodice == null)
            olcodice = "无";
        if (olcodice.equals(""))
            olcodice = "无";
        if (psname.equals("00300-1602-B-LK-01") || psname.equals("00300-1602-B-LK-04") || psname.equals("00300-1602-D-LK-02") || psname.equals("00300-1602-D-LK-05") || psname.equals("00300-1602-C-LK-03") || psname.equals("00300-1602-C-LK-06")) {
            return R.error("该库位为智能立体库，请在“智能立体库出库”界面出库！");
        }
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        List<StLostocktotalsModel> kwList = mesDispatchService.getCodeInfo1(outqty, arCodice, department, erpcode, projectno, olcodice, psname);
        if (kwList.size() > 0) {//库位库存有
            int countb = materialOutService.countb(arCodice, department, kwList.get(0).getWhId().toString(), outqty);
            if (countb > 0) { //总库存有
                String nowdate = materialOutService.getnow();
                String nowno = materialOutService.getnow2();
                HashSet<String> addressSet = new HashSet<String>();
                String OrderWms = "";
                //1.生成入库单号
                String type = "CK";
                String count = "0000";
                OrderWms = type + nowno + count;
                //判断OrderWms是否从0000开始
                String OrderWmsN = materialOutService.selectOrderWms(nowno);
                if (OrderWmsN != null && OrderWmsN.length() != 0) {
                    int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
                    OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
                }
                //出入库明细
                String code = iAceCode.getNextNum("znzz-szf-a", "wsid");
                materialIn materialin = new materialIn();
                materialin.setArCodice(arCodice);
                materialin.setWsId(code);
                materialin.setFsUser(fsman);
                materialin.setCreateDate(new Date());
                materialin.setQty(Float.valueOf(outqty));
                materialin.setCreateUser(userId);
                materialin.setWsStatus(2);
                materialin.setWhId(kwList.get(0).getWhId().toString());
                materialin.setPsName(psname);
                materialin.setErpCode(erpcode);
                materialin.setCoCodice(projectno);
                materialin.setProjectnumber(drawno);
                materialin.setDepartment(department);
                materialin.setOlCodice(olcodice);
                materialin.setNote("配送出库");
                materialin.setDgjOutStatus(10);
                materialin.setIsTemporaryStatus(0);
                materialin.setIsvalue(1);
                materialin.setIspreview(1);
                materialin.setOrderWms(OrderWms);
                materialOutService.save(materialin);
                String wsId = code;
                String wllb = kwList.get(0).getWhId().toString();
                String arDesart2 = kwList.get(0).getMName();
                String psName = psname;
                String COCODICE = projectno;
                String erpCode = erpcode;
                String ARCODICE = arCodice;//物料编码
                String reciveman = fsman;
                //Andon 16#
                if (wllb.equals("6") && department.equals("01600") && psName.contains("J")) { //&& departmentr.equals("01600")
                    String kwId = iAceCode.getNextNum("znzz-szf-a", "andonLiku");
                    BasProject project = basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NO", COCODICE));
                    if (project == null)
                        return R.error("工号不存在！");
                    String projectname = project.getProjectName();
                    LikuOpenlamp openlamp = new LikuOpenlamp();
                    openlamp.setKwId(kwId);
                    openlamp.setPsName(psName);
                    openlamp.setArCodice(ARCODICE);
                    openlamp.setCoCodice(projectname);
                    openlamp.setErpCode(erpCode);
                    openlamp.setLingliaoren(fsman);
                    openlamp.setKuguanyuan(userId);
                    openlamp.setQty(Float.valueOf(outqty));
                    openlamp.setCreateDate(new Date());
                    openlamp.setLastDate(new Date());
                    openlamp.setStatus(0);
                    openlamp.setOlCodice(olcodice);
                    openlamp.setCode(OrderWms);
                    if (likuOpenlampService.save(openlamp)) {
                        QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
                        wrapper.in("WS_ID", wsId);
                        materialOutService.remove(wrapper);
                        return R.ok("安灯出库数据提交成功！");
                    } else
                        return R.error("安灯出库数据提交失败！");
                }
                //Andon 3#
                else if (wllb.equals("6") && department.equals("00300") && (psName.contains("PT2") || psName.contains("LT1"))) {
                    //记录最后一次查询的时间
                    if (materialOutService.acount(reciveman) > 0)
                        materialOutService.upAndonCheck(nowdate, reciveman);
                    else
                        materialOutService.insAndonCheck(nowdate, reciveman);
                    //判断是否在拍灯操作执行后进行过重新查询
//                if (materialoutservice.acount2(reciveman) == 0) {
//                    meg = meg + "旧的查询结果，请重新查询！" + "\n";
//                    map.put("meg", meg);
//                    return R.ok().put("map", map);
//                }
                    if (materialOutService.countConfig(psName) == 0)
                        return R.error("找不到库位" + psName + "对应的电子标签地址,出库失败！");
                    else {
                        Map<String, Object> config = materialOutService.getConfig(psName);
                        String address = config.get("ADADDRESS").toString();
                        String controllerID = config.get("KF").toString();
                        int addressSetLength = addressSet.size();
                        addressSet.add(address + "-" + controllerID);
                        String display = psName.substring(psName.lastIndexOf("-") + 1);
                        display = StringUtils.leftPad(display, 2, "0") + StringUtils.leftPad(outqty, 4, "0");
                        String dtAddress = materialOutService.getDT(address, controllerID);
                        if (dtAddress.length() <= 0)
                            return R.error("找不到库位" + psName + "对应的灯塔地址,出库失败！");
                        //新增队列
                        String seQueue = iAceCode.getNextNum("znzz-szf-a", "electornicSeQueue");
                        ElectornicLabelQueue electornicLabelQueue = new ElectornicLabelQueue();
                        electornicLabelQueue.setAddress(address);
                        electornicLabelQueue.setSequence(Integer.parseInt(seQueue));
                        electornicLabelQueue.setDisplay(display);
                        electornicLabelQueue.setDatetime(new Date());
                        electornicLabelQueue.setPsName(psName);
                        electornicLabelQueue.setArCodice(ARCODICE);
                        electornicLabelQueue.setQty(Float.valueOf(outqty));
                        BasProject project = basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NO", COCODICE));
                        electornicLabelQueue.setCoCodice(project.getProductName());
                        electornicLabelQueue.setCreateDate(new Date());
                        electornicLabelQueue.setLastDate(new Date());
                        electornicLabelQueue.setStatus(0);
                        electornicLabelQueue.setErpCode(erpCode);
                        electornicLabelQueue.setLingliaoren(fsman);
                        electornicLabelQueue.setLaId("1111");
                        electornicLabelQueue.setKuguanyuan(userId);
                        electornicLabelQueue.setSignalAddress(dtAddress + "-" + controllerID);
                        electornicLabelQueue.setControllerId(Integer.parseInt(controllerID));
                        electornicLabelQueue.setKcId(kwList.get(0).getKcId());
                        if (!electornicLabelQueueService.save(electornicLabelQueue))
                            return R.error("新增安灯队列失败,出库失败！");
                        if (addressSetLength + 1 == addressSet.size()) {
                            String signalAddress = "0";
                            //亮灯
                            List<Object> queue = electornicLabelQueueService.listObjs(new QueryWrapper<ElectornicLabelQueue>().eq("ADDRESS", address).eq("CONTROLLER_ID", controllerID));
                            if (queue.size() > 1) {
                                //该address已经亮灯（除自己以外还存在数据），入队列不亮标签，即不更新display
                            } else {//该address未亮灯
                                signalAddress = dtAddress;
                                String str = "{\"Light\":[{\"AddrAndMsgList\":[{\"Address\":\"" + address + "\",\"Message\":\"" + display + "\"}],\"LMDigitNumber\":6,\"M1ModeInfo\":{\"LightModuleBuzzer\":2,\"LightModuleBuzzerTime\":2,\"ConfirmColor\":2,\"ConfirmStyle\":2,\"DisplayStyle\":2},\"M2ModeInfo\":{\"ConfirmColor\":1,\"ConfirmStyle\":1,\"DisplayStyle\":1},\"M3ModeInfo\":{\"ConfirmColor\":1,\"ConfirmStyle\":2,\"DisplayStyle\":2}}],\"Signal\":[{\"Addresses\":[" + signalAddress + "],\"SignalType\":1,\"SignalColor\":1,\"SignalStyle\":2,\"SignalBuzzer\":1,\"SignalBuzzerTime\":0}],\"ControllerID\":" + controllerID + ",\"Asyn\":true}";
                                Integer result = WSSoapClient.doPost("http://192.168.7.7:8086/LightstepPlusAPI/v1/SendLighting", str);
                                if (!result.equals(200)) {
                                    savelog("假海安灯接口调用", str, "失败");
                                    return R.error("调用安灯接口失败，请在\"物料出库\"界面重置安灯！");
                                } else {
                                    savelog("假海安灯接口调用", str, "成功");
                                    QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
                                    wrapper.in("WS_ID", wsId);
                                    materialOutService.remove(wrapper);
                                }
                            }
                        }
                    }
                } else {
                    //2.库位库存
                    int a = materialOutService.upLOSTOCKTOTALS(outqty, nowdate, wllb, department, psName, COCODICE, erpCode, olcodice);
                    if (a == 0)
                        return R.error("更新库位库存失败,出库失败！");
                    //3.总库存
                    a = a + materialOutService.upSTOCKTOTALS(outqty, nowdate, ARCODICE, department, wllb);
                    if (a == 2) {
                        //4.库存明细
                        int n = materialOutService.uppreSTOCKINFO(wsId, OrderWms, "", fsman, "10", "");
                        if (n == 1) {
                        } else {
                            //失败加库位库存
                            materialOutService.upLOSTOCKTOTALS2(outqty, nowdate, wllb, department, psName, COCODICE, erpCode, olcodice);
                            //失败加总库存
                            materialOutService.upSTOCKTOTALS2(outqty, nowdate, ARCODICE, department, wllb);
                            return R.error("更新库存明细失败,出库失败！");
                        }
                    } else {
                        //失败减库位库存
                        materialOutService.upLOSTOCKTOTALS2(outqty, nowdate, wllb, department, psName, COCODICE, erpCode, olcodice);
                        return R.error("更新总库存失败,出库失败！");
                    }
                }
                if (wllb.equals("8")) {
                    //向燃机车间智能工具库的WCS系统下发托盘出库指令
                    String temp1 = psname.split("-")[0];//00300
                    String temp2 = psname.split("-")[1];//1602
                    String temp4 = psname.split("-")[3];//GJ
                    if (temp1.equals("00300") && temp2.equals("1602") && temp4.equals("GJ")) {
                        String temp5 = psname.split("-")[4];//01
                        String temp6 = psname.split("-")[5];//xx
                        String temp7 = psname.split("-")[6];//xx
                        String bh = "";
                        if (temp1.equals("00300") && temp2.equals("1602") && temp4.equals("GJ") && temp5.equals("01") && (temp6.length() + temp7.length() == 4)) {
                            bh = temp5 + "-" + temp6 + "-" + temp7;
                            kniftoolsmanageService.inswcs(bh, nowdate, OrderWms);
                            wcsService.inswcs(bh, nowdate, OrderWms);
                        }
                    }
                }
                //调用接口
                List<LikuOpenlamp> lulist = likuOpenlampService.list(new QueryWrapper<LikuOpenlamp>().eq("STATUS", 0));
                if (lulist.size() > 0) {
                    String jsonStr = "\"data\":[";
                    String jsonStr2 = "{";
                    String laid = "";
                    List<String> idlist = new ArrayList<>();
                    QueryWrapper<LikuOpenlamp> wrapper = new QueryWrapper<>();
                    for (LikuOpenlamp likuOpenlamp : lulist) {
                        laid = likuOpenlamp.getLaId();
                        Integer sl = (int) (float) likuOpenlamp.getQty();
                        String kwbm = likuOpenlamp.getPsName();
                        String kw_id = likuOpenlamp.getKwId();
                        idlist.add(likuOpenlamp.getKwId());
//                likuOpenlamp.setStatus(1);
                        wrapper.in("KW_ID", kw_id);
                        jsonStr += "{\"sl\":" + sl + ",";
                        jsonStr += "\"kwbm\":\"" + kwbm + "\",";
                        jsonStr += "\"kw_id\":" + kw_id;
                        jsonStr += "},";
                    }
                    jsonStr2 += "\"la_id\":" + laid + ",";
                    String json_last = jsonStr2 + jsonStr + "}";
                    String arg0 = json_last.substring(0, json_last.lastIndexOf(",")) + "]}";
                    //调用接口
                    try {
                        WebServiceDemoImplService demoImplService = new WebServiceDemoImplService();
                        DemoService demoService = demoImplService.getDemoServicePort();
                        String result = demoService.openLamp(arg0);
                        JSONObject jsinfos = JSONObject.parseObject(result);
                        String status = jsinfos.getString("status");
                        if (status.equals("true")) {
                            savelog("液货安灯接口调用", arg0, "成功");
                            likuOpenlampService.uplk(idlist);
                        } else {
                            savelog("液货安灯接口调用", arg0, "失败");
                            likuOpenlampService.remove(wrapper);
                            return R.error("安灯接口调用失败,出库失败！");
                        }
                    } catch (Exception e) {
                        savelog("液货安灯接口调用", e.getMessage(), "失败");
                        likuOpenlampService.remove(wrapper);
                        return R.error(e.getMessage() + ",出库失败！");
                    }
                }
                MesDispatchInfo dispatchInfo = mesDispatchInfoService.getOne(new QueryWrapper<MesDispatchInfo>().eq("ID", id));
                dispatchInfo.setWsId(code);
                dispatchInfo.setPsCkMan(userId);
                dispatchInfo.setPsCkDate(new Date());
                mesDispatchInfoService.updateById(dispatchInfo);
                return R.ok("出库成功！");
            } else
                return R.error("总库存不足！");
        } else
            return R.error("库位库存不足！");

    }


    public void savelog(String title, String str, String result) {
        getInterface gf = new getInterface();
        gf.setCreatedate(new Date());
        gf.setTitle(title);
        gf.setText(str);
        gf.setNote(result);
        getInterfaceService.save(gf);
    }

}

