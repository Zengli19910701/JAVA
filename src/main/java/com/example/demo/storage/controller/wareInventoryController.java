package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.materialOutService;
import com.example.demo.storage.service.storageMaintenanceService;
import com.example.demo.storage.service.wareInventoryService;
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
@RequestMapping("/wareInventory")
@Slf4j
public class wareInventoryController extends BaseController {

    @Autowired
    private wareInventoryService wareInventoryService;
    @Autowired
    private materialOutService materialOutService;
    @Autowired
    private ImaterialInService imaterialInService;
    @Autowired
    private storageMaintenanceService storageMaintenanceService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "userId") String userId,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        // userId = "16791"; //测试用
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        fsearchModel.setDEPARTMENT(department);
        List<materialOutModel> InfoList = wareInventoryService.getTList(fsearchModel);
        Integer total = wareInventoryService.totalTList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getpsNameData", method = RequestMethod.GET)
    public R getpsNameData(@RequestParam(value = "userId") String userId,
                           @RequestParam(value = "wllb") String wllb) {
        // userId = "16791"; //测试用
        String PARENTID = wareInventoryService.selectDepartNo1(userId);
        String department = wareInventoryService.selectDepartNo(PARENTID);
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
        List<Map<String, Object>> psNamelist = wareInventoryService.selectpsName(department, wllb);
        Map<String, Object> map = new HashMap<>();
        map.put("psNamelist", psNamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "selpsNameData", method = RequestMethod.GET)
    public R selpsNameData(@RequestParam(value = "userId") String userId,
                           @RequestParam(value = "wllb") String wllb,
                           @RequestParam(value = "selps") String selps) {
        // userId = "16791"; //测试用
        String PARENTID = wareInventoryService.selectDepartNo1(userId);
        String department = wareInventoryService.selectDepartNo(PARENTID);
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
        List<Map<String, Object>> psNamelist = wareInventoryService.selectpsName2(department, wllb, selps);
        Map<String, Object> map = new HashMap<>();
        map.put("psNamelist", psNamelist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "saveInfo", method = RequestMethod.GET)
    public R saveInfo(@RequestParam(value = "userId") String userId,
                      @RequestParam(value = "wllb") String wllb,
                      @RequestParam(value = "COCODICE") String COCODICE,
                      @RequestParam(value = "PROJECTNUMBER") String PROJECTNUMBER,
                      @RequestParam(value = "KCID") String KCID,
                      @RequestParam(value = "erpCode") String erpCode,
                      @RequestParam(value = "OLCodice", defaultValue = "无") String OLCodice,
                      @RequestParam(value = "qty") String qty,
                      @RequestParam(value = "pdqty") String pdqty,
                      @RequestParam(value = "psName") String psName,
                      @RequestParam(value = "pdpsname") String pdpsname,
                      @RequestParam(value = "department") String department,
                      @RequestParam(value = "ARCODICE") String ARCODICE,
                      @RequestParam(value = "JLDW") String JLDW,
                      @RequestParam(value = "MNAME") String MNAME) {
        int n = 0;
        //String nowno = materialOutService.getnow2();
        String OrderWms = "";
        if (OLCodice == null)
            OLCodice = "无";
        if (OLCodice.equals(""))
            OLCodice = "无";
        //判断库位
        storageMaintenance storageMaintenance = storageMaintenanceService.getOne(new QueryWrapper<storageMaintenance>().eq("PS_NAME", pdpsname).eq("WH_ID", wllb).eq("DEPARTMENT", department));
        if (storageMaintenance == null)
            return R.ok().put("msg", "库位不存在！");
        if (psName.equals(pdpsname) || pdpsname.equals("-") || pdpsname == null || pdpsname == "" || pdpsname.equals("")) { //同库位
            //判断数量
            if (Float.valueOf(qty) > Float.valueOf(pdqty)) { //出库
                OrderWms = getck();
                String nowdate = materialOutService.getnow();
                qty = String.valueOf(Integer.parseInt(qty) - Integer.parseInt(pdqty));
                n = wareInventoryService.upLOSTOCKTOTALS(qty, nowdate, KCID);
                if (n == 0)
                    return R.ok().put("msg", "更新库位库存失败,保存失败！");
                n = n + materialOutService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
                if (n == 1) {
                    wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                    return R.ok().put("msg", "更新总库存失败,保存失败！");
                }
                n = n + wareInventoryService.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
                if (n == 2) {
                    wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                    materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                    return R.ok().put("msg", "添加出库记录失败,保存失败！");
                }
                return R.ok().put("msg", "保存成功！");
            } else if (Float.valueOf(qty) < Float.valueOf(pdqty)) { //入库
                String nowdate = materialOutService.getnow();
                qty = String.valueOf(Float.valueOf(pdqty) - Float.valueOf(qty));
                //判断库位数量、批次是否超出
                Map<String, Object> ktype = imaterialInService.selectktype(psName);
                Integer kType = Integer.parseInt(ktype.get("K_TYPE").toString());
                Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
                Integer sqty = 0;
                if (kType == 0)
                    maxQty = Float.valueOf("2");
                if (imaterialInService.countqty(psName) > 0)
                    sqty = imaterialInService.selecttqty(psName);
                if ((Float.valueOf(qty) + sqty) > maxQty)
                    return R.ok().put("msg", "库位最大存放数量/批次为" + maxQty + "！");
                OrderWms = getrk();
                n = wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                if (n == 0)
                    return R.ok().put("msg", "更新库位库存失败,保存失败！");
                n = n + materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                if (n == 1) {
                    wareInventoryService.upLOSTOCKTOTALS(qty, nowdate, KCID);
                    return R.ok().put("msg", "更新总库存失败,保存失败！");
                }
                n = n + wareInventoryService.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
                if (n == 2) {
                    wareInventoryService.upLOSTOCKTOTALS(qty, nowdate, KCID);
                    materialOutService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
                    return R.ok().put("msg", "添加入库记录失败,保存失败！");
                }
                return R.ok().put("msg", "保存成功！");
            } else
                return R.ok().put("msg", "保存成功！");
        } else { //不同库位
            //判断库位数量、批次是否超出
            Map<String, Object> ktype = imaterialInService.selectktype(psName);
            Integer kType = Integer.parseInt(ktype.get("K_TYPE").toString());
            Float maxQty = Float.valueOf(ktype.get("MAX_QTY").toString());
            Integer sqty = 0;
            if (kType == 0)
                maxQty = Float.valueOf("2");
            if (imaterialInService.countqty(psName) > 0)
                sqty = imaterialInService.selecttqty(psName);
            if ((Float.valueOf(pdqty) + sqty) > maxQty)
                return R.ok().put("msg", "库位最大存放数量/批次为" + maxQty + "！");
            //全部出库
            OrderWms = getck();
            String nowdate = materialOutService.getnow();
            n = wareInventoryService.upLOSTOCKTOTALS(qty, nowdate, KCID);
            if (n == 0)
                return R.ok().put("msg", "更新库位库存失败,保存失败！");
            n = n + materialOutService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
            if (n == 1) {
                wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                return R.ok().put("msg", "更新总库存失败,保存失败！");
            }
            n = n + wareInventoryService.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
            if (n == 2) {
                wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                return R.ok().put("msg", "添加出库记录失败,保存失败！");
            }
            //入新库位
            OrderWms = getrk();
            nowdate = materialOutService.getnow();
            int counta = imaterialInService.counta(wllb, department, pdpsname, COCODICE, erpCode, OLCodice);
            if (counta == 0)
                n = n + imaterialInService.insLOSTOCKTOTALS(wllb, department, pdpsname, ARCODICE, PROJECTNUMBER, MNAME, COCODICE, OLCodice, erpCode, pdqty, JLDW, nowdate);
            else
                n = n + imaterialInService.upLOSTOCKTOTALS(pdqty, nowdate, wllb, department, pdpsname, COCODICE, erpCode, OLCodice);
            if (n == 3) {
                wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                wareInventoryService.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
                return R.ok().put("msg", "更新库位库存失败,保存失败！");
            }
            int countb = imaterialInService.countb(ARCODICE, department, wllb);
            if (countb == 0)
                n = n + imaterialInService.insSTOCKTOTALS(wllb, ARCODICE, pdqty, nowdate, department);
            else
                n = n + imaterialInService.upSTOCKTOTALS(pdqty, nowdate, ARCODICE, department, wllb);
            if (n == 4) {
                imaterialInService.upLOSTOCKTOTALS2(pdqty, nowdate, wllb, department, pdpsname, COCODICE, erpCode, OLCodice);
                wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                wareInventoryService.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
                return R.ok().put("msg", "更新总库存失败,保存失败！");
            }
            n = n + wareInventoryService.insSTOCKINFO2(ARCODICE, nowdate, pdqty, userId, wllb, pdpsname, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
            if (n == 5) {
                imaterialInService.upLOSTOCKTOTALS2(pdqty, nowdate, wllb, department, pdpsname, COCODICE, erpCode, OLCodice);
                imaterialInService.upSTOCKTOTALS2(pdqty, nowdate, ARCODICE, department, wllb);
                wareInventoryService.upLOSTOCKTOTALS2(qty, nowdate, KCID);
                materialOutService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                wareInventoryService.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
                return R.ok().put("msg", "添加入库记录失败,保存失败！");
            }
            return R.ok().put("msg", "保存成功！");
        }
    }

    public String getrk() {
        //生成入库单号
        String type = "RK";
        String count = "0000";
        String nowno = materialOutService.getnow2();
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialOutService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
            return OrderWms;
        }
        return OrderWms;
    }

    public String getck() {
        //生成入库单号
        String type = "CK";
        String count = "0000";
        String nowno = materialOutService.getnow2();
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = materialOutService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
            return OrderWms;
        }
        return OrderWms;
    }

}

