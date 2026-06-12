package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;

import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;

import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.service.ImaterialInService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

import static com.alibaba.druid.sql.visitor.SQLEvalVisitorUtils.eq;

@RestController
@RequestMapping("/materialIn")
@Slf4j
public class materialInController extends BaseController {

    @Autowired
    private ImaterialInService materialInService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "userId") String userId,
                  @RequestParam(value = "wllb") String wllb,
                  @RequestParam(value = "psNote") String psNote) {
        // userId = "16791"; //测试用
        String PARENTID = materialInService.selectDepartNo1(userId);
        String department = materialInService.selectDepartNo(PARENTID);
        List<materialInModel> preList = materialInService.getPreList(userId, department);

        Map<String, Object> map = new HashMap<>();
        map.put("preList", preList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getOne", method = RequestMethod.GET)
    public R getOne(@RequestParam(value = "userId") String userId) {
        // userId = "16791"; //测试用
        String PARENTID = materialInService.selectDepartNo1(userId);
        String department = materialInService.selectDepartNo(PARENTID);
        List<materialInModel> preList = materialInService.getPreList(userId, department);
        Map<String, Object> onemap = materialInService.getOnemap(userId, department);
        String WLLB = onemap.getOrDefault("WLLB", "").toString();
        String OUTSTATUS = onemap.getOrDefault("OUTSTATUS", "").toString();
        String PSNOTE = onemap.getOrDefault("PSNOTE", "").toString();
        String PSNAME = onemap.getOrDefault("PSNAME", "").toString();
        Map<String, Object> map = new HashMap<>();
        map.put("WLLB", WLLB);
        map.put("OUTSTATUS", OUTSTATUS);
        map.put("PSNOTE", PSNOTE);
        map.put("PSNAME", PSNAME);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "winInfo", method = RequestMethod.GET)
    public R winInfo(@RequestParam(value = "wsId") String wsId,
                     @RequestParam(value = "erpCode") String erpCode) {
        String tp = materialInService.selecttp(wsId);
        String STARTPOSITION = materialInService.selectSTARTPOSITION(wsId);

        Map<String, Object> map = new HashMap<>();
        map.put("tp", tp);
        map.put("STARTPOSITION", STARTPOSITION);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getpsNameData", method = RequestMethod.GET)
    public R getpsNameData(@RequestParam(value = "psNote") String psNote,
                           @RequestParam(value = "wllb") String wllb) {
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
        List<Map<String, Object>> psNamelist = materialInService.selectpsName(psNote, wllb);

        Map<String, Object> map = new HashMap<>();
        map.put("psNamelist", psNamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> FSUsernlist = materialInService.selectFSUsern();

        Map<String, Object> map = new HashMap<>();
        map.put("FSUsernlist", FSUsernlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getNoteData", method = RequestMethod.GET)
    public R getNoteData(@RequestParam(value = "userId") String userId,
                         @RequestParam(value = "wllb") String wllb) {
        //userId = "16791"; //测试用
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
        String PARENTID = materialInService.selectDepartNo1(userId);
        String department = materialInService.selectDepartNo(PARENTID);
        List<Map<String, Object>> psNotelist = materialInService.selectpsNote(wllb, department);

        Map<String, Object> map = new HashMap<>();
        map.put("psNotelist", psNotelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "onPre", method = RequestMethod.GET)
    public R onPre(@RequestParam(value = "userId") String userId,
                   @RequestParam(value = "wllb") String wllb,
                   @RequestParam(value = "psNote") String psNote,
                   @RequestParam(value = "OUTSTATUS") String OUTSTATUS,
                   @RequestParam(value = "FSUSER") String FSUSER,
                   @RequestParam(value = "psName") String psName,
                   @RequestParam(value = "erpCode") String erpCode,
                   @RequestParam(value = "qty") String qty,
                   @RequestParam(value = "OLCodice") String OLCodice,
                   @RequestParam(value = "TP") String TP,
                   @RequestParam(value = "STARTPOSITION") String STARTPOSITION,
                   @RequestParam(value = "TOOL") String TOOL) {
        Float sqty = Float.valueOf("0");
        String ARCODICE = "", COCODICE = "", PROJECTNUMBER = "", msg = "";
        //判断是否单件
        int countsingle = materialInService.countSingle(erpCode);
        if (countsingle > 0) {
            Map<String, Object> single = materialInService.selectSingle(erpCode);
            String singleNo = single.get("SINGLE_NO").toString();
            OLCodice = (String) single.get("OL_CODICE");
            //找到批次所有单件
            List<String> allSingle = materialInService.selectAllSingle(OLCodice);
            List<String> list = new ArrayList<>();
            for (String singlep : allSingle) {
                //判断单件是否在库
                int countkc = materialInService.countkc(erpCode);
                if (countkc == 0)
                    list.add(singlep);
            }
            if (list.size() == 0)
                return R.ok().put("msg", "同批次下的单件全部已入库！");
            else {
                for (String singlep : list) {
                    qty = "1";
                    //判断库位数量是否超出
                    Map<String, Object> ktype = materialInService.selectktype(psName);
                    Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
                    if (materialInService.countqty(psName) > 0)
                        sqty = Float.valueOf(materialInService.selecttqty(psName));
                    if ((Float.valueOf(qty) + sqty) > maxQty)
                        return R.ok().put("msg", "库位最大存放数量为" + maxQty + "！");
                    String PARENTID = materialInService.selectDepartNo1(userId);
                    String department = materialInService.selectDepartNo(PARENTID);
                    String nowdate = materialInService.getnow();
                    if (materialInService.countForerpcode(erpCode) > 0) {
                        Map<String, Object> forerpcode = materialInService.selectForerpcode(erpCode);
                        ARCODICE = (String) forerpcode.get("M_NUM");
                        COCODICE = (String) forerpcode.get("CO_CODICE");
                        PROJECTNUMBER = (String) forerpcode.get("AR_CODICE");
                    } else
                        return R.ok().put("msg", "找不到单件" + singlep + "对应的条码");
                    if (OLCodice == null)
                        OLCodice = "无";
                    if (OLCodice.equals(""))
                        OLCodice = "无";
                    //明细表
                    int n = materialInService.insSTOCKINFO(ARCODICE, FSUSER, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OUTSTATUS, STARTPOSITION, TP, TOOL);
                    if (n < 1) {
                        msg = msg + "批次下单件条码为：" + singlep + "的单件保存失败！" + "\n";
                    }
                }
                if (msg.equals(""))
                    return R.ok().put("msg", "保存成功！");
                else
                    return R.ok().put("msg", msg);
            }
        } else {
            //判断库位数量是否超出
            Map<String, Object> ktype = materialInService.selectktype(psName);
            Float kType = Float.valueOf(ktype.get("K_TYPE").toString());
            Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
            if (materialInService.countqty(psName) > 0)
                sqty = Float.valueOf(materialInService.selecttqty(psName));
            if ((Float.valueOf(qty) + sqty) > maxQty)
                return R.ok().put("msg", "库位最大存放数量为" + maxQty + "！");
            String PARENTID = materialInService.selectDepartNo1(userId);
            String department = materialInService.selectDepartNo(PARENTID);
            String nowdate = materialInService.getnow();
            if (materialInService.countForerpcode(erpCode) > 0) {
                Map<String, Object> forerpcode = materialInService.selectForerpcode(erpCode);
                ARCODICE = (String) forerpcode.get("M_NUM");
                COCODICE = (String) forerpcode.get("CO_CODICE");
                PROJECTNUMBER = (String) forerpcode.get("AR_CODICE");
            } else
                return R.ok().put("msg", "条码有误！");
            if (OLCodice == null)
                OLCodice = "无";
            if (OLCodice.equals(""))
                OLCodice = "无";
            //明细表
            int n = materialInService.insSTOCKINFO(ARCODICE, FSUSER, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OUTSTATUS, STARTPOSITION, TP, TOOL);
            if (n == 1) {
                return R.ok().put("msg", "保存成功！");
            }
            return R.ok().put("msg", "保存失败！");
        }
    }

    @RequestMapping(value = "dataSub", method = RequestMethod.GET)
    public R dataSub(@RequestParam(value = "userId") String userId,
                     @RequestParam(value = "wsId") String wsId,
                     @RequestParam(value = "wllb") String wllb,
                     @RequestParam(value = "psNote") String psNote,
                     @RequestParam(value = "OUTSTATUS") String OUTSTATUS,
                     @RequestParam(value = "FSUSER") String FSUSER,
                     @RequestParam(value = "psName") String psName,
                     @RequestParam(value = "erpCode") String erpCode,
                     @RequestParam(value = "qty") String qty,
                     @RequestParam(value = "OLCodice", defaultValue = "无") String OLCodice,
                     @RequestParam(value = "TP") String TP,
                     @RequestParam(value = "STARTPOSITION") String STARTPOSITION) {
        //  userId = "16791"; //测试用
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
        if (OUTSTATUS.equals("常规入库"))
            OUTSTATUS = "0";
        else if (OUTSTATUS.equals("领料入库"))
            OUTSTATUS = "7";
        else if (OUTSTATUS.equals("归还入库"))
            OUTSTATUS = "4";
        else if (OUTSTATUS.equals("完工入库"))
            OUTSTATUS = "9";
        else if (OUTSTATUS.equals("流转入库"))
            OUTSTATUS = "8";
        else if (OUTSTATUS.equals("修磨入库"))
            OUTSTATUS = "6";

        int n = materialInService.upSTOCKINFO(wllb, OUTSTATUS, FSUSER, psName, erpCode, qty, OLCodice, TP, STARTPOSITION, wsId);
        if (n == 1)
            return R.ok().put("msg", "修改成功！");
        return R.ok().put("msg", "修改失败！");
    }


    @RequestMapping(value = "Submitinfo", method = RequestMethod.GET)
    public R Submitinfo(@RequestParam(value = "userId") String userId) {
        //List<materialInModel> fsearchModel = JSONObject.parseObject(searchModel, materialInModel.class);
        //List<materialInModel> preList = (List<materialInModel>) JSON.parse(searchModel);
        String meg = "";
        int a = 0, n = 0, fcount = 0, fscount = 0;
        String nowdate = materialInService.getnow();
        String nowno = materialInService.getnow2();
        String OrderWms = "";
        //1.生成入库单号
        String type = "RK";
        String count = "0000";
        OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialInService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        String PARENTID = materialInService.selectDepartNo1(userId);
        String department = materialInService.selectDepartNo(PARENTID);
        List<materialInModel> preList = materialInService.getPreList(userId, department);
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
            if (OLCodice == null)
                OLCodice = "无";
            if (OLCodice.equals(""))
                OLCodice = "无";
            //2.库位库存
            int counta = materialInService.counta(wllb, department, psName, COCODICE, erpCode, OLCodice);
            if (counta == 0)
                a = materialInService.insLOSTOCKTOTALS(wllb, department, psName, ARCODICE, MNO, MNAME, COCODICE, OLCodice, erpCode, qty, JLDW, nowdate);
            else
                a = materialInService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
            if (a == 0)
                meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "更新库位库存失败,提交失败！" + "\n";
            //return R.ok().put("msg", "条码为" + erpCode + "的物料" + arDesart2 + "更新库位库存失败！");
            //3.总库存
            int countb = materialInService.countb(ARCODICE, department, wllb);
            if (countb == 0)
                a = a + materialInService.insSTOCKTOTALS(wllb, ARCODICE, qty, nowdate, department);
            else
                a = a + materialInService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
            if (a == 2) {
                //4.库存明细
                n = materialInService.uppreSTOCKINFO(wsId, OrderWms);
                if (n == 1) {
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交成功！" + "\n";
                    fcount = fcount + 1;
                } else {
                    //失败减库位库存
                    materialInService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
                    //失败减总库存
                    materialInService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                    meg = meg + "条码为" + erpCode + "的物料" + arDesart2 + "提交失败！" + "\n";
                    //return R.ok().put("msg", "条码为" + erpCode + "的物料" + arDesart2 + "提交失败！");
                }
            } else {
                //失败减库位库存
                materialInService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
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
            //return R.ok().put("msg", fcount + "条数据提交成功！");
            return R.ok().put("msg", meg);
        } else
            return R.ok().put("msg", meg);
        //return R.ok().put("msg", "提交失败！");
    }

    @AceAuth("撤销")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        QueryWrapper<materialIn> wrapper = new QueryWrapper<>();
        wrapper.in("WS_ID", ids);
        materialInService.remove(wrapper);
        if (materialInService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }


}

