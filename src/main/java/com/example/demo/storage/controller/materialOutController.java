package com.example.demo.storage.controller;
import com.example.demo.storage.service.MesDispatchService;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.service.BasProjectService;
import com.example.demo.demoApi.DemoService;
import com.example.demo.demoApi.WebServiceDemoImplService;
import com.example.demo.storage.entity.ElectornicLabelQueue;
import com.example.demo.storage.entity.LikuOpenlamp;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.service.ElectornicLabelQueueService;
import com.example.demo.storage.service.LikuOpenlampService;
import com.example.demo.storage.service.materialOutService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import com.example.demo.aiControl.service.getInterfaceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/materialOut")
@Slf4j
public class materialOutController extends BaseController {

    @Autowired
    private materialOutService materialoutservice;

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


    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "userId") String userId,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {

        String PARENTID = materialoutservice.selectDepartNo1(userId);
        String department = materialoutservice.selectDepartNo(PARENTID);
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        fsearchModel.setDEPARTMENT(department);
        List<materialOutModel> InfoList = materialoutservice.getList(fsearchModel);
        Integer total = materialoutservice.totalList(fsearchModel);
        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "preList", method = RequestMethod.GET)
    public R preList(@RequestParam(value = "userId") String userId) {
        boolean depart = true;
        String PARENTID = materialoutservice.selectDepartNo1(userId);
        String department = materialoutservice.selectDepartNo(PARENTID);
        List<materialOutPreModel> preList = materialoutservice.getPreList(userId, department);

        List<Map<String, Object>> andonuser = materialoutservice.andonuser();
        for (Map<String, Object> user : andonuser) {
            if (userId.equals(user.get("USERID").toString()))
                depart = false;
        }

        Map<String, Object> map = new HashMap<>();
        map.put("preList", preList);
        map.put("depart", depart);
        return R.ok().put("map", map);
    }

//    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
//    public R getFSUserData(@RequestParam(value = "userId") String userId) {
//        List<Map<String, Object>> FSUsernlist = materialoutservice.selectFSUsern();
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("FSUsernlist", FSUsernlist);
//        return R.ok().put("map", map);
//    }

    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "usercard", defaultValue = "") String usercard) {
        Map<String, Object> FSUsernlist = materialoutservice.selectFSUsern(usercard);
        String fsusern = FSUsernlist.get("FSUSERN").toString();
        String code = FSUsernlist.get("CODE").toString();

        Map<String, Object> map = new HashMap<>();
        map.put("fsusern", fsusern);
        map.put("code", code);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getNoteData", method = RequestMethod.GET)
    public R getNoteData(@RequestParam(value = "userId") String userId,
                         @RequestParam(value = "wllb", defaultValue = "") String wllb) {
        // userId = "16791"; //测试用
        if (wllb.equals("材料"))
            wllb = "4";
        else if (wllb.equals("成品/配套件"))
            wllb = "6";
        else if (wllb.equals("成品件"))
            wllb = "7";
        else if (wllb.equals("刀具工装"))
            wllb = "8";
        else if (wllb.equals("设备备件"))
            wllb = "9";
        else if (wllb.equals("半成品"))
            wllb = "11";
        else if (wllb.equals("废品"))
            wllb = "14";
        else if (wllb.equals("售后备件"))
            wllb = "17";
        String PARENTID = materialoutservice.selectDepartNo1(userId);
        String department = materialoutservice.selectDepartNo(PARENTID);
        List<Map<String, Object>> psNotelist = materialoutservice.selectpsNote(wllb, department);

        Map<String, Object> map = new HashMap<>();
        map.put("psNotelist", psNotelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "addToprelist", method = RequestMethod.GET)
    public R addToprelist(@RequestParam(value = "userId") String userId,
                          @RequestParam(value = "ARCODICE") String ARCODICE,
                          @RequestParam(value = "qty") String qty,
                          @RequestParam(value = "wllb") String wllb,
                          @RequestParam(value = "psName") String psName,
                          @RequestParam(value = "erpCode") String erpCode,
                          @RequestParam(value = "COCODICE") String COCODICE,
                          @RequestParam(value = "PROJECTNUMBER") String PROJECTNUMBER,
                          @RequestParam(value = "OLCodice", defaultValue = "无") String OLCodice) {
        // userId = "16791"; //测试用
        String PARENTID = materialoutservice.selectDepartNo1(userId);
        String department = materialoutservice.selectDepartNo(PARENTID);
        String nowdate = materialoutservice.getnow();
        int a = materialoutservice.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice);
        if (a == 1)
            return R.ok().put("msg", "保存成功!");
        return R.ok().put("msg", "保存失败!");
    }

    //出库提交
    @RequestMapping(value = "Submitpreinfo", method = RequestMethod.GET)
    public R Submitinfo(@RequestParam(value = "userId") String userId,
                        @RequestParam(value = "tempID") String tempID,
                        @RequestParam(value = "TOPOSITION") String TOPOSITION,
                        @RequestParam(value = "FSUSER") String FSUSER,
                        @RequestParam(value = "OUTSTATUS") String OUTSTATUS,
                        @RequestParam(value = "TOOL") String TOOL) {
        //  userId = "16791"; //测试用
        String meg = "";
        int a = 0, n = 0, fcount = 0, fscount = 0;
        String nowdate = materialoutservice.getnow();
        String nowno = materialoutservice.getnow2();
        String OrderWms = "";
        //1.生成入库单号
        String type = "CK";
        String count = "0000";
        OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialoutservice.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        String PARENTID = materialoutservice.selectDepartNo1(userId);
        String department = materialoutservice.selectDepartNo(PARENTID);
        String PARENTIDr = materialoutservice.selectDepartNo1(FSUSER);
        String departmentr = materialoutservice.selectDepartNo(PARENTIDr);
        HashSet<String> addressSet = new HashSet<String>();
        if (tempID.length() == 0)
            tempID = UUID.randomUUID().toString();
        Map<String, Object> map = new HashMap<>();
        map.put("tempID", tempID);
        List<materialOutPreModel> preList = materialoutservice.getPreList(userId, department);
        for (materialOutPreModel list : preList) {
            String wsId = list.getWSID();
            String wllb = list.getWHID().toString();
            String arDesart2 = list.getMName();
            String psName = list.getPSNAME();
            String COCODICE = list.getCOCODICE();
            String erpCode = list.getERPCODE();
            String ARCODICE = list.getMNUM(); //物料编码
            String MNAME = list.getMName();
            String MNO = list.getMNO();
            String OLCodice = list.getOLCODICE();
            if (OLCodice == null)
                OLCodice = "无";
            if (OLCodice.equals(""))
                OLCodice = "无";
            String qty = list.getQTY().toString();
            String JLDW = list.getJLDW();
            String reciveman = FSUSER;
            //Andon 16#
            if (wllb.equals("6") && department.equals("01600") && psName.contains("J")) { //&& departmentr.equals("01600")
                String kwId = iAceCode.getNextNum("znzz-szf-a", "andonLiku");
                BasProject project = basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NO", COCODICE));
                if (project == null) {
                    map.put("meg", "找不到工号:" + COCODICE);
                    return R.ok().put("map", map);
                }
                String projectname = project.getProjectName();
                LikuOpenlamp openlamp = new LikuOpenlamp();
                openlamp.setKwId(kwId);
                openlamp.setPsName(psName);
                openlamp.setArCodice(ARCODICE);
                openlamp.setCoCodice(projectname);
                openlamp.setErpCode(erpCode);
                openlamp.setLingliaoren(FSUSER);
                openlamp.setKuguanyuan(userId);
                openlamp.setQty(Float.valueOf(qty));
                openlamp.setCreateDate(new Date());
                openlamp.setLastDate(new Date());
                openlamp.setStatus(0);
                openlamp.setOlCodice(OLCodice);
                openlamp.setCode(OrderWms);
                if (likuOpenlampService.save(openlamp)) {
                    meg = meg + "条码为" + erpCode + "的数据提交成功！" + "\n";
                    fcount = fcount + 1;
                    QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
                    wrapper.in("WS_ID", wsId);
                    materialoutservice.remove(wrapper);
                } else {
                    meg = meg + "条码为" + erpCode + "的数据提交失败！" + "\n";
                }
            }
            //Andon 3#
            else if (wllb.equals("6") && department.equals("00300") && (psName.contains("PT2") || psName.contains("LT1"))) {
                //记录最后一次查询的时间
                if (materialoutservice.acount(reciveman) > 0)
                    materialoutservice.upAndonCheck(nowdate, reciveman);
                else
                    materialoutservice.insAndonCheck(nowdate, reciveman);
                //判断是否在拍灯操作执行后进行过重新查询
//                if (materialoutservice.acount2(reciveman) == 0) {
//                    meg = meg + "旧的查询结果，请重新查询！" + "\n";
//                    map.put("meg", meg);
//                    return R.ok().put("map", map);
//                }
                if (materialoutservice.countConfig(psName) == 0) {
                    meg = meg + "找不到库位" + psName + "对应的电子标签地址" + "\n";
                    map.put("meg", meg);
                    return R.ok().put("map", map);
                } else {
                    Map<String, Object> config = materialoutservice.getConfig(psName);
                    String address = config.get("ADADDRESS").toString();
                    String controllerID = config.get("KF").toString();
                    int addressSetLength = addressSet.size();
                    addressSet.add(address + "-" + controllerID);
                    String display = psName.substring(psName.lastIndexOf("-") + 1);
                    display = StringUtils.leftPad(display, 2, "0") + StringUtils.leftPad(qty, 4, "0");
                    String dtAddress = materialoutservice.getDT(address, controllerID);
                    if (dtAddress.length() <= 0) {
                        meg = meg + "找不到库位" + psName + "对应的灯塔地址" + "\n";
                        map.put("meg", meg);
                        return R.ok().put("map", map);
                    }
                    //新增队列
                    String seQueue = iAceCode.getNextNum("znzz-szf-a", "electornicSeQueue");
                    ElectornicLabelQueue electornicLabelQueue = new ElectornicLabelQueue();
                    electornicLabelQueue.setAddress(address);
                    electornicLabelQueue.setSequence(Integer.parseInt(seQueue));
                    electornicLabelQueue.setDisplay(display);
                    electornicLabelQueue.setDatetime(new Date());
                    electornicLabelQueue.setPsName(psName);
                    electornicLabelQueue.setArCodice(ARCODICE);
                    electornicLabelQueue.setQty(Float.valueOf(qty));
                    BasProject project = basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NO", COCODICE));
                    electornicLabelQueue.setCoCodice(project.getProductName());
                    electornicLabelQueue.setCreateDate(new Date());
                    electornicLabelQueue.setLastDate(new Date());
                    electornicLabelQueue.setStatus(0);
                    electornicLabelQueue.setErpCode(erpCode);
                    electornicLabelQueue.setLingliaoren(FSUSER);
                    electornicLabelQueue.setLaId("1111");
                    electornicLabelQueue.setKuguanyuan(userId);
                    electornicLabelQueue.setSignalAddress(dtAddress + "-" + controllerID);
                    electornicLabelQueue.setControllerId(Integer.parseInt(controllerID));
                    electornicLabelQueue.setKcId(list.getKCID());
                    if (!electornicLabelQueueService.save(electornicLabelQueue)) {
                        meg = meg + "新增安灯队列失败!" + "\n";
                    }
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
                                meg = meg + "调用安灯接口失败，请重置安灯！";
                                map.put("meg", meg);
                                return R.ok().put("map", map);
                            } else {
                                savelog("假海安灯接口调用", str, "成功");
                                QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
                                wrapper.in("WS_ID", wsId);
                                materialoutservice.remove(wrapper);
                                fcount = fcount + 1;
                            }
                        }
                    }
                }
            } else {
                //2.库位库存
                int counta = materialoutservice.counta(wllb, department, psName, COCODICE, erpCode, qty, OLCodice);
                if (counta == 0)
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "库位库存不足,提交失败！" + "\n";
                else
                    a = materialoutservice.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                if (a == 0)
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "更新库位库存失败,提交失败！" + "\n";
                //3.总库存
                int countb = materialoutservice.countb(ARCODICE, department, wllb, qty);
                if (countb == 0)
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "总库存不足,提交失败！" + "\n";
                else
                    a = a + materialoutservice.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
                if (a == 2) {
                    //4.库存明细
                    n = materialoutservice.uppreSTOCKINFO(wsId, OrderWms, TOOL, FSUSER, OUTSTATUS, TOPOSITION);
                    if (n == 1) {
                        meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交成功！" + "\n";
                        fcount = fcount + 1;
                    } else {
                        //失败加库位库存
                        materialoutservice.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                        //失败减总库存
                        materialoutservice.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                        meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交失败！" + "\n";
                    }
                } else {
                    //失败减库位库存
                    materialoutservice.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "更新总库存失败,提交失败！" + "\n";
                }
            }
            fscount = fscount + 1;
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
                    meg = meg + "安灯接口调用失败,提交失败！" + "\n";
                    likuOpenlampService.remove(wrapper);
                }
            } catch (Exception e) {
                savelog("液货安灯接口调用", e.getMessage(), "失败");
                meg = meg + e.getMessage() + "\n";
                likuOpenlampService.remove(wrapper);
                map.put("meg", meg);
                return R.ok().put("map", map);
               // e.printStackTrace();
            }
        }
        if (fcount > 0) {//fcount == fscount
            if (fcount == fscount)
                meg = fcount + "条数据提交成功！";
            else
                meg = meg + fcount + "条数据提交成功！";
            map.put("meg", meg);
            return R.ok().put("map", map);
        } else {
            map.put("meg", meg);
            return R.ok().put("map", map);
        }
    }

    @AceAuth("撤销")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
        wrapper.in("WS_ID", ids);
        materialoutservice.remove(wrapper);
        if (materialoutservice.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //重置安灯
    @RequestMapping(value = "initAndon", method = RequestMethod.GET)
    public R initAndon(@RequestParam(value = "userId") String userId) {
        Integer result = 0, controllerID = 1;
        for (; controllerID < 4; controllerID++) {
            String string = "{\"ControllerID\": " + controllerID + ", \"Asyn\":true}";
            result = WSSoapClient.doPost("http://192.168.7.7:8086/LightstepPlusAPI/v1/SendZ", string);
            if (!result.equals(200)) {
                savelog("假海安灯接口调用", "控制器" + controllerID + "关闭失败", "失败");
                return R.error("控制器" + controllerID + "关闭失败，请联系管理员！");
            }
        }
        electornicLabelQueueService.remove(new QueryWrapper<ElectornicLabelQueue>().isNotNull("ID"));
        savelog("假海安灯接口调用", "已熄灭所有电子标签和信号塔", "成功");
        return R.ok("已熄灭所有电子标签和信号塔");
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

