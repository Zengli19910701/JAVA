package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.storage.model.ERPPreModel;
import com.example.demo.storage.model.ERPSerchModel;
import com.example.demo.storage.service.ERPbackingService;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/ERPbacking")
@Slf4j
public class ERPbackingController extends BaseController {


    @Autowired
    private ERPbackingService pbackingService;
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
        fsearchModel.setCREATEMAN(userId);
        List<ERPPreModel> InfoList = pbackingService.getTList(fsearchModel);
        Integer total = pbackingService.totalTList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> FSUsernlist = imaterialInService.selectFSUsern();

        Map<String, Object> map = new HashMap<>();
        map.put("FSUsernlist", FSUsernlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "PreInfo", method = RequestMethod.GET)
    public R PreInfo(@RequestParam(value = "backingno", defaultValue = "") String backingno,
                     @RequestParam(value = "userId") String userId) {
        //userId = "16791"; //测试用
        List<ERPPreModel> pageList = pbackingService.getPList(userId);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "backingListInfo", method = RequestMethod.GET)
    public R backingListInfo(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "10") Integer size,
                             @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<ERPPreModel> InfoList = pbackingService.selectbackinglist(fsearchModel);
        Integer total = pbackingService.totalbackinglist(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "ChangeList", method = RequestMethod.GET)
    public R ChangeList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                        @RequestParam(value = "size", defaultValue = "10") Integer size,
                        @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        ERPSerchModel fsearchModel = JSONObject.parseObject(searchModel1, ERPSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<ERPPreModel> InfoList = pbackingService.changelist(fsearchModel);
        Integer total = pbackingService.totalchangelist(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "pickingPre", method = RequestMethod.GET)
    public R pickingPre(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                        @RequestParam(value = "backingno", defaultValue = "") String backingno,
                        @RequestParam(value = "userId") String userId) {
        //userId = "16791"; //测试用
        int count = 0;
        String tl = gettl();//一批
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        String nowdate = imaterialInService.getnow();

        for (Map<String, Object> map : parse) {
            String arfiglio = (String) map.get("arfiglio");
            String tlqty = (String) map.get("tlqty");
            String id = (String) map.get("id");
            String replacename = (String) map.get("replacename");
            String replaceqty = (String) map.get("replaceqty");
            String plid = (String) map.get("plid");
            if (backingno.length() == 0) {
                pbackingService.instl(tl, arfiglio, replacename, replaceqty, tlqty, userId, nowdate, id, plid);
                backingno = tl;
            } else {
                if (pbackingService.count1(backingno, id) == 0)
                    pbackingService.instl(tl, arfiglio, replacename, replaceqty, tlqty, userId, nowdate, id, plid);
                else
                    pbackingService.uptl(tlqty, backingno, id);
            }
            count++;
        }
        Map<String, Object> info = new HashMap<>();
        info.put("msg", count + "条数据预览成功！");
        info.put("backingno", backingno);
        return R.ok().put("info", info);
    }

    @RequestMapping(value = "backingSend", method = RequestMethod.GET)
    public R backingSend(@RequestParam(value = "dataList1", defaultValue = "") String dataList1,
                         @RequestParam(value = "passno", defaultValue = "") String passno) {
        int count1 = 0, count2 = 0;
        String error = "";
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(dataList1);
        for (Map<String, Object> map : parse) {
            String id = (String) map.get("id");
            String blid = (String) map.get("blid");
            String backingno = (String) map.get("backingno");
            if (passno.equals(backingno)) {
                // return R.ok().put("info", "保存失败，该编号的退料单已提交过！");
            }
            //调用接口
            String str = returnLLXml(backingno);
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
                    savelog("ERP退料接口调用",str,"成功");
                    pbackingService.upsuccess1(backingno);
                    pbackingService.upsuccess2(backingno);
                    count1++;
                } else {
                    String ERRTEXT = code.get("ERRTEXT").toString();
                    savelog("ERP退料接口调用",ERRTEXT,"失败");
                    count2++;
                    error += "*" + backingno;
                    return R.ok().put("info", "调用ERP退料接口异常，目前有" + count1 + "条数据保存成功！" + "失败退料单号为" + error);
                }
            } catch (DocumentException e1) {
                e1.printStackTrace();
            }
        }
        if (count2 > 0)
            return R.ok().put("info", count1 + "条数据保存成功！" + count2 + "条数据保存失败！" + "失败退料单号为" + error);
        return R.ok().put("info", count1 + "条数据保存成功！");
    }

    @RequestMapping(value = "backingDel", method = RequestMethod.GET)
    public R backingDel(@RequestParam(value = "paramss1", defaultValue = "") String paramss1,
                        @RequestParam(value = "backingno", defaultValue = "") String backingno) {
        int count1 = 0, count2 = 0;
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss1);
        for (Map<String, Object> map : parse) {
            String id = (String) map.get("id");
            String blid = (String) map.get("blid");
            int a = pbackingService.deltl(id, blid);
            if (a == 1)
                count1++;
            else
                count2++;
        }
        return R.ok().put("info", count1 + "条数据撤回成功！" + count2 + "条数据撤回失败！");
    }


    public String gettl() {
        String type = "TL";
        String count = "00001";
        String nowno = imaterialInService.getnow2();
        String BACKINGNO = type + nowno + count;
        //判断BACKINGNO是否从00001开始
        String BACKINGNON = pbackingService.selectTLNO(nowno);
        if (BACKINGNON != null && BACKINGNON.length() != 0) {
            int pc = Integer.parseInt(BACKINGNON.substring(BACKINGNON.length() - 5)) + 1;
            BACKINGNO = BACKINGNON.substring(0, (BACKINGNON.length() - Integer.toString(pc).length())) + pc;
            return BACKINGNO;
        }
        return BACKINGNO;
    }

    public String returnLLXml(String backingno) {
        String returnXml = "";
        int i = 0;
        if (pbackingService.getxml1(backingno) > 0) {
            Map<String, Object> xml1 = pbackingService.xml1(backingno);
            String xnumber = (String) xml1.get("number");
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
            List<Map<String, Object>> xml2 = pbackingService.xml2(backingno);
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
                Element ischeck = ENTRY.addElement("ischeck");
                ischeck.setText(xischeck);
                Element baitingSize = ENTRY.addElement("baitingSize");
                baitingSize.setText(xbaitingSize);
                Element baitingQty = ENTRY.addElement("baitingQty");
                baitingQty.setText(xbaitingQty);
                Element LbjMark = ENTRY.addElement("LbjMark");
                LbjMark.setText(xLbjMark);
                Element ischeck2 = ENTRY.addElement("ischeck");
                ischeck2.setText(xischeck);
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

    public void savelog(String title, String str, String result) {
        getInterface gf = new getInterface();
        gf.setCreatedate(new Date());
        gf.setTitle(title);
        gf.setText(str);
        gf.setNote(result);
        getInterfaceService.save(gf);
    }


}

