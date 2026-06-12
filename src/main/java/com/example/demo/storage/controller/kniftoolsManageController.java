package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.WCSService;
import com.example.demo.storage.service.kniftoolsManageService;
import com.example.demo.storage.service.materialOutService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/kniftoolsManage")
@Slf4j
public class kniftoolsManageController extends BaseController {

    @Autowired
    private kniftoolsManageService kniftoolsmanageService;
    @Autowired
    private materialOutService materialOutService;
    @Autowired
    private ImaterialInService imaterialInService;
    @Autowired
    private WCSService wcsService;


    //    @RequestMapping(method = RequestMethod.GET)
    @RequestMapping(value = "list", method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "userId") String userId,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        kniftoolSerchModel fsearchModel = JSONObject.parseObject(searchModel1, kniftoolSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        fsearchModel.setDEPARTMENT(department);
        List<kniftoolslyjyModel> InfoList = kniftoolsmanageService.getTList(fsearchModel);
        Integer total = kniftoolsmanageService.totalTList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "/erpcode", method = RequestMethod.GET)
    public R erpcode(@RequestParam(value = "current", defaultValue = "1") Integer current,
                     @RequestParam(value = "size", defaultValue = "10") Integer size,
                     @RequestParam(value = "userId") String userId,
                     @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        fsearchModel.setDEPARTMENT(department);
        Page<kniftoolsModel> page = new Page<>(current, size);
        IPage<kniftoolsModel> pageList = kniftoolsmanageService.geterpcode(page, fsearchModel);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "ghcode", method = RequestMethod.GET)
    public R ghcode(@RequestParam(value = "current", defaultValue = "1") Integer current,
                    @RequestParam(value = "size", defaultValue = "10") Integer size,
                    @RequestParam(value = "userId") String userId,
                    @RequestParam(value = "FSUSER") String FSUSER) {
        Page<kniftoolsModel> page = new Page<>(current, size);
        IPage<kniftoolsModel> pageList = kniftoolsmanageService.grtGHinfo(page, FSUSER);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> FSUsernlist = imaterialInService.selectFSUsern();

        Map<String, Object> map = new HashMap<>();
        map.put("FSUsernlist", FSUsernlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getpsnameData", method = RequestMethod.GET)
    public R getpsnameData(@RequestParam(value = "userId") String userId,
                           @RequestParam(value = "erpcode") String erpcode,
                           @RequestParam(value = "FSUSER") String FSUSER) {
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        List<Map<String, Object>> psnamelist = kniftoolsmanageService.selectpsname(department, erpcode, FSUSER);

        Map<String, Object> map = new HashMap<>();
        map.put("psnamelist", psnamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "submitlyhs", method = RequestMethod.GET)
    public R submitlyhs(@RequestParam(value = "userId") String userId,
                        @RequestParam(value = "erpcode") String erpcode,
                        @RequestParam(value = "psname") String psname,
                        @RequestParam(value = "FSUSER") String FSUSER,
                        @RequestParam(value = "lyqty") String lyqty,
                        @RequestParam(value = "hsqty") String hsqty) {
        String msg = "";
        int a = 0, b = 0;
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        String nowdate = materialOutService.getnow();
        Map<String, Object> info = kniftoolsmanageService.selectInfo(erpcode);
        String wlbm = info.get("M_NUM").toString();
        String wlmc = info.get("MA_NUMBER").toString();
        String gg = info.getOrDefault("WL_TOOL_GG", "").toString();
        String xh = info.getOrDefault("WL_TOOL_XH", "").toString();
        String jldw = info.getOrDefault("WL_TOOL_DW", "").toString();
        String pp = info.getOrDefault("WL_TOOL_DEPT", "").toString();
        String flag = info.get("LINGYONG_FLAG").toString();
        String COCODICE = info.getOrDefault("CO_CODICE", "").toString();
        String ARCODICE = info.getOrDefault("AR_CODICE", "").toString();
        String OLCodice = info.getOrDefault("OL_CODICE", "无").toString();
        if (OLCodice == null)
            OLCodice = "无";
        if (OLCodice.equals(""))
            OLCodice = "无";
        String hsrmc = kniftoolsmanageService.getname(FSUSER);
        String kgy = kniftoolsmanageService.getname(userId);
        if (!(flag.equals("1") || flag.equals("2")))
            return R.ok().put("msg", "此物料不能领用，只能借用！");
        //回收
        if (!hsqty.equals("0")) {
            a = kniftoolsmanageService.inshs(erpcode, department, wlbm, wlmc, gg, xh, hsqty, jldw, pp, FSUSER, hsrmc, nowdate, userId, kgy);
            if (a == 1)
                msg = "回收成功！";
            else
                return R.ok().put("msg", "回收失败！");
        }
        if (kniftoolsmanageService.isRk(erpcode, department) == 0)
            return R.ok().put("msg", msg + "该产品未入库，领用失败！");
        //领用
        if (kniftoolsmanageService.countly(wlbm, FSUSER, department, erpcode) == 0)
            kniftoolsmanageService.insly(wlbm, erpcode, FSUSER, lyqty, nowdate, department);
        else
            kniftoolsmanageService.uply(lyqty, nowdate, wlbm, FSUSER, department, erpcode);
        //出库
        //1.生成入库单号
        String nowno = materialOutService.getnow2();
        String type = "CK";
        String count = "0000";
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialOutService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        //2.库位库存
        int counta = materialOutService.counta("8", department, psname, COCODICE, erpcode, lyqty, OLCodice);
        if (counta == 0)
            msg = msg + "库位库存不足,领用失败！";
        else
            b = materialOutService.upLOSTOCKTOTALS(lyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
        if (b == 0)
            msg = msg + "更新库位库存失败,领用失败！";
        //3.总库存
        int countb = materialOutService.countb(wlbm, department, "8", lyqty);
        if (countb == 0)
            msg = msg + "总库存不足,领用失败！";
        else
            b = b + materialOutService.upSTOCKTOTALS(lyqty, nowdate, wlbm, department, "8");
        if (b == 2) {
            //4.库存明细
            int n = kniftoolsmanageService.insSTOCKINFO(wlbm, nowdate, lyqty, userId, "8", psname, erpcode, COCODICE, ARCODICE, department, OLCodice, FSUSER, OrderWms);
            if (n == 1) {
                msg = msg + "领用成功！";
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
            } else {
                //失败加库位库存
                materialOutService.upLOSTOCKTOTALS2(lyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
                //失败减加库存
                materialOutService.upSTOCKTOTALS2(lyqty, nowdate, wlbm, department, "8");
                msg = msg + "更新出库记录失败，领用失败！";
            }
        } else {
            //失败加库位库存
            materialOutService.upLOSTOCKTOTALS2(lyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
            msg = msg + "更新总库存失败,领用失败！";
        }
        return R.ok().put("msg", msg);
    }

    @RequestMapping(value = "submitjy", method = RequestMethod.GET)
    public R submitjy(@RequestParam(value = "userId") String userId,
                      @RequestParam(value = "erpcode") String erpcode,
                      @RequestParam(value = "psname") String psname,
                      @RequestParam(value = "FSUSER") String FSUSER,
                      @RequestParam(value = "jyqty") String jyqty) {
        String msg = "";
        int a = 0, b = 0;
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        String nowdate = materialOutService.getnow();
        Map<String, Object> info = kniftoolsmanageService.selectInfo(erpcode);
        String wlbm = info.get("M_NUM").toString();
        String wlmc = info.get("MA_NUMBER").toString();
        String gg = info.getOrDefault("WL_TOOL_GG", "").toString();
        String xh = info.getOrDefault("WL_TOOL_XH", "").toString();
        String jldw = info.getOrDefault("WL_TOOL_DW", "").toString();
        String pp = info.getOrDefault("WL_TOOL_DEPT", "").toString();
        String flag = info.get("LINGYONG_FLAG").toString();
        String COCODICE = info.getOrDefault("CO_CODICE", "").toString();
        String ARCODICE = info.getOrDefault("AR_CODICE", "").toString();
        String OLCodice = info.getOrDefault("OL_CODICE", "无").toString();
        if (OLCodice == null)
            OLCodice = "无";
        if (OLCodice.equals(""))
            OLCodice = "无";
        String hsrmc = kniftoolsmanageService.getname(FSUSER);
        String kgy = kniftoolsmanageService.getname(userId);
        if (!(flag.equals("0") || flag.equals("2")))
            return R.ok().put("msg", "此物料不能借用，只能领用！");
        if (kniftoolsmanageService.isRk(erpcode, department) == 0)
            return R.ok().put("msg", "该产品未入库，借用失败！");
        Float maxqty = Float.valueOf(kniftoolsmanageService.maxQty(FSUSER));
        Float yjqty = Float.valueOf(kniftoolsmanageService.getJyqty(FSUSER, department));
        if (yjqty + Integer.parseInt(jyqty) > maxqty)
            return R.ok().put("msg", "超出最大借用数量！");
        //借用
        if (kniftoolsmanageService.countly(wlbm, FSUSER, department, erpcode) == 0)
            kniftoolsmanageService.insjy(wlbm, erpcode, FSUSER, jyqty, nowdate, department);
        else
            kniftoolsmanageService.upjy(jyqty, nowdate, wlbm, FSUSER, department, erpcode);
        //出库
        //1.生成入库单号
        String nowno = materialOutService.getnow2();
        String type = "CK";
        String count = "0000";
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialOutService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        //2.库位库存
        int counta = materialOutService.counta("8", department, psname, COCODICE, erpcode, jyqty, OLCodice);
        if (counta == 0)
            msg = msg + "库位库存不足,借用失败！";
        else
            b = materialOutService.upLOSTOCKTOTALS(jyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
        if (b == 0)
            msg = msg + "更新库位库存失败,借用失败！";
        //3.总库存
        int countb = materialOutService.countb(wlbm, department, "8", jyqty);
        if (countb == 0)
            msg = msg + "总库存不足,借用失败！";
        else
            b = b + materialOutService.upSTOCKTOTALS(jyqty, nowdate, wlbm, department, "8");
        if (b == 2) {
            //4.库存明细
            int n = kniftoolsmanageService.insSTOCKINFO2(wlbm, nowdate, jyqty, userId, "8", psname, erpcode, COCODICE, ARCODICE, department, OLCodice, FSUSER, OrderWms);
            if (n == 1) {
                msg = msg + "借用成功！";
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
            } else {
                //失败加库位库存
                materialOutService.upLOSTOCKTOTALS2(jyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
                //失败减加库存
                materialOutService.upSTOCKTOTALS2(jyqty, nowdate, wlbm, department, "8");
                msg = msg + "更新出库记录失败，借用失败！";
            }
        } else {
            //失败加库位库存
            materialOutService.upLOSTOCKTOTALS2(jyqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
            msg = msg + "更新总库存失败,借用失败！";
        }
        return R.ok().put("msg", msg);
    }

    @RequestMapping(value = "submitgh", method = RequestMethod.GET)
    public R submitgh(@RequestParam(value = "userId") String userId,
                      @RequestParam(value = "erpcode") String erpcode,
                      @RequestParam(value = "psname") String psname,
                      @RequestParam(value = "FSUSER") String FSUSER,
                      @RequestParam(value = "ghqty") String ghqty) {
        String msg = "";
        int a = 0, b = 0;
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        String nowdate = materialOutService.getnow();
        if (kniftoolsmanageService.isCk(erpcode, department) == 0)
            return R.ok().put("msg", "该产品未入库，借用失败！");
        Map<String, Object> info = kniftoolsmanageService.selectInfo(erpcode);
        String wlbm = info.get("M_NUM").toString();
        String wlmc = info.get("MA_NUMBER").toString();
        // String gg = info.getOrDefault("WL_TOOL_GG", "").toString();
        // String xh = info.getOrDefault("WL_TOOL_XH", "").toString();
        String jldw = info.getOrDefault("WL_TOOL_DW", "").toString();
        // String pp = info.getOrDefault("WL_TOOL_DEPT", "").toString();
        //String flag = info.get("LINGYONG_FLAG").toString();
        String COCODICE = info.getOrDefault("CO_CODICE", "").toString();
        String ARCODICE = info.getOrDefault("AR_CODICE", "").toString();
        String OLCodice = info.getOrDefault("OL_CODICE", "无").toString();
        if (OLCodice == null)
            OLCodice = "无";
        if (OLCodice.equals(""))
            OLCodice = "无";
        //归还
        kniftoolsmanageService.upgh(ghqty, nowdate, wlbm, FSUSER, department, erpcode);
        //入库
        //判断库位数量、批次是否超出
        Integer sqty = 0;
        Map<String, Object> ktype = imaterialInService.selectktype(psname);
        Float kType = Float.valueOf(ktype.get("K_TYPE").toString());
        Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
        if (kType == 0)
            maxQty = Float.valueOf("2");
        if (imaterialInService.countqty(psname) > 0)
            sqty = imaterialInService.selecttqty(psname);
        if ((Float.valueOf(ghqty) + sqty) > maxQty)
            return R.ok().put("msg", "库位最大存放数量/批次为" + maxQty + "！");
        //1.生成入库单号
        String type = "RK";
        String count = "0000";
        String nowno = imaterialInService.getnow2();
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = imaterialInService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        //2.库位库存
        int counta = imaterialInService.counta("8", department, psname, COCODICE, erpcode, OLCodice);
        if (counta == 0)
            a = imaterialInService.insLOSTOCKTOTALS("8", department, psname, wlbm, ARCODICE, wlmc, COCODICE, OLCodice, erpcode, ghqty, jldw, nowdate);
        else
            a = imaterialInService.upLOSTOCKTOTALS(ghqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
        if (a == 0)
            msg = "物料更新库位库存失败,归还失败！";
        //3.总库存
        int countb = imaterialInService.countb(wlbm, department, "8");
        if (countb == 0)
            a = a + imaterialInService.insSTOCKTOTALS("8", wlbm, ghqty, nowdate, department);
        else
            a = a + imaterialInService.upSTOCKTOTALS(ghqty, nowdate, wlbm, department, "8");
        if (a == 2) {
            //4.库存明细
            int n = kniftoolsmanageService.insSTOCKINFO3(wlbm, nowdate, ghqty, userId, "8", psname, erpcode, COCODICE, ARCODICE, department, OLCodice, FSUSER, OrderWms);
            if (n == 1) {
                msg = "归还成功！";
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
            } else {
                //失败减库位库存
                imaterialInService.upLOSTOCKTOTALS2(ghqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
                //失败减总库存
                imaterialInService.upSTOCKTOTALS2(ghqty, nowdate, wlbm, department, "8");
                msg = "更新出库记录失败，物料归还失败！";
            }
        } else {
            //失败减库位库存
            imaterialInService.upLOSTOCKTOTALS2(ghqty, nowdate, "8", department, psname, COCODICE, erpcode, OLCodice);
            msg = "物料更新总库存失败,提交失败！";
        }
        return R.ok().put("msg", msg);
    }


}

