package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.ERPPickingService;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/ERPPicking")
@Slf4j
public class ERPPickingController extends BaseController {

    @Autowired
    private ERPPickingService erpPickingService;
    @Autowired
    private ImaterialInService imaterialInService;
    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    @RequestMapping(value = "ListInfo", method = RequestMethod.GET)
    public R ListInfo(@RequestParam(value = "current", defaultValue = "1") Integer current,
                      @RequestParam(value = "size", defaultValue = "10") Integer size,
                      @RequestParam(value = "userId") String userId,
                      @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        //userId = "16791"; //测试用
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        fsearchModel.setAPPLYDEPTMENT(department);
        String war = fsearchModel.getWAR();
        List<ERPPreModel> InfoList = erpPickingService.getTList(fsearchModel);
        Integer total = erpPickingService.totalTList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "PreInfo", method = RequestMethod.GET)
    public R PreInfo(@RequestParam(value = "tempID", defaultValue = "") String tempID,
                     @RequestParam(value = "userId") String userId,
                     @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        fsearchModel.setCREATEMAN(userId);
        fsearchModel.setTempID(tempID);
        List<ERPPreModel> pageList = erpPickingService.getPList(fsearchModel);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "pickingListInfo", method = RequestMethod.GET)
    public R pickingListInfo(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "10") Integer size,
                             @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<ERPPreModel> InfoList = erpPickingService.selectpinglist(fsearchModel);
        Integer total = erpPickingService.totalpinglist(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "pickingListRK", method = RequestMethod.GET)
    public R pickingListRK(@RequestParam(value = "current", defaultValue = "1") Integer current,
                           @RequestParam(value = "size", defaultValue = "10") Integer size,
                           @RequestParam(value = "userId") String userId,
                           @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        fsearchModel.setAPPLYDEPTMENT(department);
        List<ERPPreModel> InfoList = erpPickingService.selectpingRK(fsearchModel);
        Integer total = erpPickingService.totalpingRK(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "pickingRKpreList", method = RequestMethod.GET)
    public R pickingRKpreList(@RequestParam(value = "userId") String userId) {
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        List<materialOutPreModel> preList = erpPickingService.getPreList(userId, department);

        Map<String, Object> map = new HashMap<>();
        map.put("preList", preList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "Submitinfo", method = RequestMethod.GET)
    public R Submitinfo(@RequestParam(value = "userId") String userId) {
        String meg = "";
        int a = 0, n = 0, fcount = 0, fscount = 0;
        String nowdate = imaterialInService.getnow();
        String nowno = imaterialInService.getnow2();
        String OrderWms = "";
        //1.生成入库单号
        String type = "RK";
        String count = "0000";
        OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = imaterialInService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        List<materialInModel> preList = erpPickingService.getPreList11(userId, department);
        for (materialInModel list : preList) {
            String wsId = list.getWsId();
            String wllb = list.getWHID().toString();
            String arDesart2 = list.getArDesart2();
            String psName = list.getPsName();
            String COCODICE = list.getCOCODICE();
            String erpCode = list.getErpCode();
            String ARCODICE = list.getMNum();
            String MNAME = list.getMName();
            String MNO = list.getMNO();
            String OLCodice = list.getOLCodice();
            String qty = list.getQty().toString();
            String JLDW = list.getJLDW();
            String plid = list.getPLID();
            if (OLCodice == null)
                OLCodice = "无";
            if (OLCodice.equals(""))
                OLCodice = "无";

            //2.库位库存
            int counta = imaterialInService.counta(wllb, department, psName, COCODICE, erpCode, OLCodice);
            if (counta == 0)
                a = imaterialInService.insLOSTOCKTOTALS(wllb, department, psName, ARCODICE, MNO, MNAME, COCODICE, OLCodice, erpCode, qty, JLDW, nowdate);
            else
                a = imaterialInService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
            if (a == 0)
                meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "更新库位库存失败,提交失败！" + "\n";
            //return R.ok().put("msg", "条码为" + erpCode + "的物料" + arDesart2 + "更新库位库存失败！");
            //3.总库存
            int countb = imaterialInService.countb(ARCODICE, department, wllb);
            if (countb == 0)
                a = a + imaterialInService.insSTOCKTOTALS(wllb, ARCODICE, qty, nowdate, department);
            else
                a = a + imaterialInService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
            if (a == 2) {
                //4.库存明细
                n = imaterialInService.uppreSTOCKINFO(wsId, OrderWms);
                if (n == 1) {
                    erpPickingService.uppickingrksend(plid);
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交成功！" + "\n";
                    fcount = fcount + 1;
                } else {
                    //失败减库位库存
                    imaterialInService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                    //失败减总库存
                    imaterialInService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交失败！" + "\n";
                    //return R.ok().put("msg", "条码为" + erpCode + "的物料" + arDesart2 + "提交失败！");
                }
            } else {
                //失败减库位库存
                imaterialInService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "更新总库存失败,提交失败！" + "\n";
                //return R.ok().put("msg", "条码为" + erpCode + "的物料" + arDesart2 + "更新总库存失败！");
            }
            fscount = fscount + 1;
        }
        if (fcount > 0) {//fcount == fscount
            if (fcount == fscount)
                meg = fcount + "条数据提交成功！";
            else
                meg = meg + fcount + "条数据提交成功！";
            return R.ok().put("msg", meg);
        } else
            return R.ok().put("msg", meg);
    }

    @AceAuth("撤销")
    @RequestMapping(value = "delete", method = RequestMethod.GET)
    public R delete(@RequestParam(value = "ids") String ids, @RequestParam(value = "plid") String plid) {
        QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
        wrapper.in("WS_ID", ids);
        imaterialInService.remove(wrapper);
        if (imaterialInService.remove(wrapper)) {
            erpPickingService.uppickingrkdel(plid);
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "pickingListRKPre", method = RequestMethod.GET)
    public R pickingListRKPre(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                              @RequestParam(value = "userId") String userId) {
        //userId = "16791"; //测试用
        Integer sqty = 0;
        String erpCode = "", COCODICE = "", PROJECTNUMBER = "", OLCodice = "";
        Map<String, Object> parse = (Map<String, Object>) JSON.parse(paramss);
        String ARCODICE = parse.get("hideflag").toString(); //物料编码
        String psName = parse.get("pdpsname").toString();
        String qty = parse.get("qty").toString();
        String wllb = parse.get("whid").toString();
        String plid = parse.get("plid").toString();
        String pickingno = parse.get("pickingno").toString();
        if (wllb.equals("材料库"))
            wllb = "4";
        else if (wllb.equals("成品/配套库"))
            wllb = "6";
        else if (wllb.equals("成品库"))
            wllb = "7";
        else if (wllb.equals("刀具工装库"))
            wllb = "8";
        else if (wllb.equals("设备备件库"))
            wllb = "9";
        else if (wllb.equals("半成品库"))
            wllb = "11";
        else if (wllb.equals("废品库"))
            wllb = "14";
        else if (wllb.equals("售后备件库"))
            wllb = "17";
        //判断库位数量、批次是否超出
        Map<String, Object> ktype = imaterialInService.selectktype(psName);
        Float kType = Float.valueOf(ktype.get("K_TYPE").toString());
        Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
        if (kType == 0)
            maxQty = Float.valueOf("2");
        if (imaterialInService.countqty(psName) > 0)
            sqty = imaterialInService.selecttqty(psName);
        if ((Float.valueOf(qty) + sqty) > maxQty)
            return R.ok().put("msg", "库位最大存放数量/批次为" + maxQty + "！");
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        String nowdate = imaterialInService.getnow();
        if (erpPickingService.countForerpcode(ARCODICE) > 0) {
            Map<String, Object> forerpcode = erpPickingService.selectForerpcode(ARCODICE);
            erpCode = (String) forerpcode.get("ERP_CODE");
            COCODICE = (String) forerpcode.get("CO_CODICE");
            PROJECTNUMBER = (String) forerpcode.get("AR_CODICE");
            OLCodice = (String) forerpcode.getOrDefault("OL_CODICE", "无");
        } else
            return R.ok().put("msg", "未找到条码，入库预览失败！");
        if (OLCodice == null)
            OLCodice = "无";
        if (OLCodice.equals(""))
            OLCodice = "无";
        //明细表
        int n = erpPickingService.insSTOCKINFO(ARCODICE, userId, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, "7", pickingno, plid);
        n += erpPickingService.uppickingrk(plid);
        if (n == 2) {
            return R.ok().put("msg", "入库预览成功！");
        }
        return R.ok().put("msg", "入库预览失败！");
    }

    @RequestMapping(value = "selpsNameData", method = RequestMethod.GET)
    public R selpsNameData(@RequestParam(value = "userId") String userId,
                           @RequestParam(value = "wllb") String wllb,
                           @RequestParam(value = "selps") String selps) {
        // userId = "16791"; //测试用
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        if (wllb.equals("材料库"))
            wllb = "4";
        else if (wllb.equals("成品/配套库"))
            wllb = "6";
        else if (wllb.equals("成品库"))
            wllb = "7";
        else if (wllb.equals("刀具工装库"))
            wllb = "8";
        else if (wllb.equals("设备备件库"))
            wllb = "9";
        else if (wllb.equals("半成品库"))
            wllb = "11";
        else if (wllb.equals("废品库"))
            wllb = "14";
        else if (wllb.equals("售后备件库"))
            wllb = "17";
        List<Map<String, Object>> psNamelist = erpPickingService.selectpsName2(department, wllb, selps);
        Map<String, Object> map = new HashMap<>();
        map.put("psNamelist", psNamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getpsNameData", method = RequestMethod.GET)
    public R getpsNameData(@RequestParam(value = "userId") String userId,
                           @RequestParam(value = "wllb") String wllb) {
        //userId = "16791"; //测试用
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        if (wllb.equals("材料库"))
            wllb = "4";
        else if (wllb.equals("成品/配套库"))
            wllb = "6";
        else if (wllb.equals("成品库"))
            wllb = "7";
        else if (wllb.equals("刀具工装库"))
            wllb = "8";
        else if (wllb.equals("设备备件库"))
            wllb = "9";
        else if (wllb.equals("半成品库"))
            wllb = "11";
        else if (wllb.equals("废品库"))
            wllb = "14";
        else if (wllb.equals("售后备件库"))
            wllb = "17";
        List<Map<String, Object>> psNamelist = erpPickingService.selectpsName(department, wllb);
        Map<String, Object> map = new HashMap<>();
        map.put("psNamelist", psNamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "pickingPre", method = RequestMethod.GET)
    public R pickingPre(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                        @RequestParam(value = "tempID", defaultValue = "") String tempID,
                        @RequestParam(value = "userId") String userId) {
        int count = 0;
        String ll = getll();//一批
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        if (tempID.length() == 0)
            tempID = UUID.randomUUID().toString();
        String nowdate = imaterialInService.getnow();
        for (Map<String, Object> map : parse) {
            String id = (String) map.get("id");
            String hideflag = (String) map.get("hideflag");
            String bomqty = (String) map.get("rcqta");
            String ERPWAR = (String) map.get("erpwar");
            String ISVIRTUAL = (String) map.get("isvirtual");
            String ISCHECK = (String) map.get("ischeck");
            int count1 = erpPickingService.count1(tempID, ERPWAR, ISVIRTUAL, ISCHECK);
            if (count1 > 0) { //判断BOM中是否存在领料单号
                //存在领料单号，更新当前BOM记录的tempID、领料单号、库房
                //查询本次操作与当前行具有相同库房、是否虚拟库、是否检验项的BOM记录中是否已存在已生成的领料单号
                String pickingno = erpPickingService.getpickingno(ERPWAR, tempID, ISVIRTUAL, ISCHECK);
                //更新当前BOM记录的记录的tempID、领料单号、库房
                erpPickingService.upbom(tempID, pickingno, ERPWAR, id);
                //插入领料单记录
                int count2 = erpPickingService.count2(id);
                if (count2 == 0)
                    erpPickingService.inspl(pickingno, bomqty, userId, nowdate, hideflag, id);
            } else { //产生新的领料单
                int count2 = erpPickingService.count2(id);
                if (count2 == 0) {
                    erpPickingService.inspl(ll, bomqty, userId, nowdate, hideflag, id);
                    erpPickingService.upbom(tempID, ll, ERPWAR, id);
                }
            }
            count++;
        }
        Map<String, Object> info = new HashMap<>();
        info.put("msg", count + "条数据预览成功！");
        info.put("tempID", tempID);
        return R.ok().put("info", info);
    }


    @RequestMapping(value = "pickingDel", method = RequestMethod.GET)
    public R pickingDel(@RequestParam(value = "paramss1", defaultValue = "") String paramss1,
                        @RequestParam(value = "tempID", defaultValue = "") String tempID) {
        int count1 = 0, count2 = 0;
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss1);
        for (Map<String, Object> map : parse) {
            String id = (String) map.get("id");
            String plid = (String) map.get("plid");
            int a = erpPickingService.upbom2(id);
            a += erpPickingService.delpl(id);
            if (a == 2)
                count1++;
            else
                count2++;
        }
        return R.ok().put("info", count1 + "条数据撤回成功！" + count2 + "条数据撤回失败！");
    }

    @RequestMapping(value = "pickingSend", method = RequestMethod.GET)
    public R pickingSend(@RequestParam(value = "dataList1", defaultValue = "") String dataList1,
                         @RequestParam(value = "tempID", defaultValue = "") String tempID) {
        int count1 = 0, count2 = 0;
        String error = "";
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(dataList1);
        for (Map<String, Object> map : parse) {
            String id = (String) map.get("id");
            String plid = (String) map.get("plid");
            String pickingno = (String) map.get("pickingno");
            int a = erpPickingService.count3(pickingno);
            if (a > 0) {
                return R.ok().put("info", "保存失败，该编号的领料单已提交过！");
            }
            //调用接口
            String str = returnLLXml(pickingno);
            String config = "{\"interfaceId\":\"addlltl\"}";
            Map<String, Object> info = new LinkedHashMap<>();
            info.put("config", config);
            info.put("data", str);
            if (str.equals("无数据"))
                return R.ok().put("info", "无数据,调用接口失败！");
            String xml = WSSoapClient.SoapClientParams("http://192.168.7.15:7800/wmmp-zs/services/WmmpWebservice",
                    "bussnessAdapter",
                    "http://services.wmmp.com", info);
            try {
                Map<String, Object> code = XmlUtils.parse(xml);
                if ("0".equals(code.get("ERRCODE"))) {
                    //写日志
                    savelog("ERP领料接口调用", str, "成功");
                    erpPickingService.upsuccess1(pickingno);
                    erpPickingService.upsuccess2(pickingno);
                    count1++;
                } else {
                    //写日志
                    String ERRTEXT = code.get("ERRTEXT").toString();
                    savelog("ERP领料接口调用", ERRTEXT, "失败");
                    count2++;
                    error += "*" + pickingno;
                    return R.ok().put("info", "调用ERP退料接口异常，目前有" + count1 + "条数据保存成功！" + "失败退料单号为" + error);
                }
            } catch (DocumentException e1) {
                e1.printStackTrace();
            }

        }
        if (count2 > 0)
            return R.ok().put("info", count1 + "条数据保存成功！" + count2 + "条数据保存失败！" + "失败领料单号为" + error);
        return R.ok().put("info", count1 + "条数据保存成功！");
    }


    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> FSUsernlist = imaterialInService.selectFSUsern();

        Map<String, Object> map = new HashMap<>();
        map.put("FSUsernlist", FSUsernlist);
        return R.ok().put("map", map);
    }

    public String getll() {
        String type = "LL";
        String count = "00001";
        String nowno = imaterialInService.getnow2();
        String PICKINGNO = type + nowno + count;
        //判断PICKINGNO是否从00001开始
        String PICKINGNON = erpPickingService.selectPICKINGNO(nowno);
        if (PICKINGNON != null && PICKINGNON.length() != 0) {
            int pc = Integer.parseInt(PICKINGNON.substring(PICKINGNON.length() - 5)) + 1;
            PICKINGNO = PICKINGNON.substring(0, (PICKINGNON.length() - Integer.toString(pc).length())) + pc;
            return PICKINGNO;
        }
        return PICKINGNO;
    }

    public String returnLLXml(String pickingno) {
        String returnXml = "";
        int i = 0;
        if (erpPickingService.getxml1(pickingno) > 0) {
            Map<String, Object> xml1 = erpPickingService.xml1(pickingno);
            String xnumber = (String) xml1.get("NUMBER");
            String xcostCoreNumber = (String) xml1.get("COSTCORENUMBER");
            String xcreatTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(xml1.get("CREATTIME"));
            String xcreater = (String) xml1.get("CREATER");
            String xisPicking = (String) xml1.get("ISPICKING");
            //创建document对象
            org.dom4j.Document document = DocumentHelper.createDocument();
            document.setXMLEncoding("UTF-8");
            //创建根节点
            Element ROOT = DocumentHelper.createElement("ROOT");
            document = DocumentHelper.createDocument(ROOT);
            //HEAD节点
            Element HEAD = ROOT.addElement("HEAD");
            Element number = HEAD.addElement("number");
            number.setText(xnumber);
            Element costCoreNumber = HEAD.addElement("costCoreNumber");
            costCoreNumber.setText(xcostCoreNumber);
            Element creatTime = HEAD.addElement("creatTime");
            creatTime.setText(xcreatTime);
            Element creater = HEAD.addElement("creater");
            creater.setText(xcreater);
            Element isPicking = HEAD.addElement("isPicking");
            isPicking.setText(xisPicking);
            //ENTRYS节点
            Element ENTRYS = ROOT.addElement("ENTRYS");
            List<Map<String, Object>> xml2 = erpPickingService.xml2(pickingno);
            for (Map<String, Object> map : xml2) {
                String xfprojectNumber = (String) map.get("FPROJECTNUMBER");
                String xfsourceNumber = (String) map.get("FSOURCENUMBER");
                String xcostCoreObj = (String) map.get("COSTCOREOBJ");
                String xmaterNumber = (String) map.get("MATERNUMBER");
                String xmaterName = (String) map.get("MATERNAME");
                String xmaterModel = (String) map.get("MATERMODEL");
                String xmaterUnit = (String) map.get("MATERUNIT");
                String xqty = map.get("QTY").toString();
                String xdepot = (String) map.get("DEPOT");
                String xisInvented = (String) map.get("ISINVENTED");
                String xbaitingSize = (String) map.get("BAITINGSIZE");
                String xbaitingQty = (String) map.get("BAITINGQTY");
                String xLbjMark = (String) map.get("LBJMARK");
                String xischeck = (String) map.get("ISCHECK");
                String xbeizhu = (String) map.get("BEIZHU");
                String xmesrowno = (String) map.get("MESROWNO");
                String xBT_type = (String) map.get("BT_TYPE");
                //ENTRY节点
                Element ENTRY = ENTRYS.addElement("ENTRY");
                Element fprojectNumber = ENTRY.addElement("fprojectNumber");
                fprojectNumber.setText(xfprojectNumber);
                Element fsourceNumber = ENTRY.addElement("fsourceNumber");
                fsourceNumber.setText(xfsourceNumber);
                Element costCoreObj = ENTRY.addElement("costCoreObj");
                costCoreObj.setText(xcostCoreObj);
                Element materNumber = ENTRY.addElement("materNumber");
                materNumber.setText(xmaterNumber);
                Element materName = ENTRY.addElement("materName");
                materName.setText(xmaterName);
                Element materModel = ENTRY.addElement("materModel");
                materModel.setText(xmaterModel);
                Element materUnit = ENTRY.addElement("materUnit");
                materUnit.setText(xmaterUnit);
                Element qty = ENTRY.addElement("qty");
                qty.setText(xqty);
                Element depot = ENTRY.addElement("depot");
                depot.setText(xdepot);
                Element isInvented = ENTRY.addElement("isInvented");
                isInvented.setText(xisInvented);
                Element baitingSize = ENTRY.addElement("baitingSize");
                baitingSize.setText(xbaitingSize);
                Element baitingQty = ENTRY.addElement("baitingQty");
                baitingQty.setText(xbaitingQty);
                Element LbjMark = ENTRY.addElement("LbjMark");
                LbjMark.setText(xLbjMark);
                Element ischeck = ENTRY.addElement("ischeck");
                ischeck.setText(xischeck);
                Element beizhu = ENTRY.addElement("beizhu");
                beizhu.setText(xbeizhu);
                Element mesrowno = ENTRY.addElement("mesrowno");
                mesrowno.setText(xmesrowno);
                Element BT_type = ENTRY.addElement("BT_type");
                BT_type.setText(xBT_type);
            }

            returnXml = document.asXML();
            return returnXml;

        } else {
            returnXml = "无数据";
            return returnXml;
        }
    }


    //    -------------------------------
//
//    @RequestMapping(value = "detailList", method = RequestMethod.GET)
//    public R detailList(@RequestParam(value = "current", defaultValue = "1") Integer current,
//                        @RequestParam(value = "size", defaultValue = "10") Integer size,
//                        @RequestParam(value = "userId") String userId,
//                        @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
//        userId = "16791"; //测试用
//        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
//        Integer startNum = (current - 1) * size + 1;
//        Integer endNum = current * size;
//        fsearchModel.setStartNum(startNum);
//        fsearchModel.setEndNum(endNum);
//        List<materialOutPreModel> InfoList = inventoryQueryService.getdetailList(fsearchModel);
//        Integer total = inventoryQueryService.totaldetailList(fsearchModel);
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("InfoList", InfoList);
//        map.put("total", total);
//        return R.ok().put("map", map);
//    }
//
//    @RequestMapping(value = "departData", method = RequestMethod.GET)
//    public R departData(@RequestParam(value = "userId") String userId) {
//        List<Map<String, Object>> depart = inventoryQueryService.getDepart();
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("depart", depart);
//        return R.ok().put("map", map);
//    }
//
//
//    @RequestMapping(value = "rescindData", method = RequestMethod.GET)
//    public R rescindData(@RequestParam(value = "userId") String userId,
//                         @RequestParam(value = "wsId") String wsId,
//                         @RequestParam(value = "qty") String qty,
//                         @RequestParam(value = "wllb") String wllb,
//                         @RequestParam(value = "department") String department,
//                         @RequestParam(value = "psName") String psName,
//                         @RequestParam(value = "COCODICE") String COCODICE,
//                         @RequestParam(value = "erpCode") String erpCode,
//                         @RequestParam(value = "ARCODICE") String ARCODICE) {
//        userId = "16791"; //测试用
//        int n = 0;
//        Map<String, Object> wlist = inventoryQueryService.getwsid(wllb, department, psName, COCODICE, erpCode);
//        String wsId1 = wlist.get("WS_ID").toString();
//        Integer wsStatus = Integer.parseInt(wlist.get("WS_STATUS").toString());
//        String nowdate = inventoryQueryService.getnow();
//        if (!wsId1.equals(wsId)) {
//            return R.ok().put("msg", "只能对最后一次出入库记录进行撤销！");
//        }
//        if (wsStatus.equals(1)) {//入库撤销
//            n = inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//            if (n == 1) {
//                n = n + inventoryQueryService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
//                if (n == 2) {
//                    n = n + inventoryQueryService.uppreSTOCKINFO(wsId, userId, nowdate);
//                    if (n == 3)
//                        return R.ok().put("msg", "撤销成功！");
//                    else {
//                        inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//                        inventoryQueryService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
//                        return R.ok().put("msg", "撤销失败！");
//                    }
//                } else {
//                    inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//                    return R.ok().put("msg", "更新总库存失败，撤销失败！");
//                }
//            } else {
//                return R.ok().put("msg", "更新库位库存失败，撤销失败！");
//            }
//        } else { //出库撤销
//            n = inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//            if (n == 1) {
//                n = n + inventoryQueryService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
//                if (n == 2) {
//                    n = n + inventoryQueryService.uppreSTOCKINFO(wsId, userId, nowdate);
//                    if (n == 3) {
//                        return R.ok().put("msg", "撤销成功！");
//                    } else {
//                        inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//                        inventoryQueryService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
//                        return R.ok().put("msg", "撤销失败！");
//                    }
//                } else {
//                    inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
//                    return R.ok().put("msg", "更新总库存失败，撤销失败！");
//                }
//            } else {
//                return R.ok().put("msg", "更新库位库存失败，撤销失败！");
//            }
//        }
//    }
    public void savelog(String title, String str, String result) {
        getInterface gf = new getInterface();
        gf.setCreatedate(new Date());
        gf.setTitle(title);
        gf.setText(str);
        gf.setNote(result);
        getInterfaceService.save(gf);
    }

}

