package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.service.BasKniftoolsService;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.*;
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
@RequestMapping("/intelligenceWareout")
@Slf4j
public class intelligenceWareoutController extends BaseController {

    @Autowired
    private intelligenceWareoutService intelligenceWareoutService;
    @Autowired
    private ImaterialInService imaterialInService;
    @Autowired
    private StLostocktotalsService stLostocktotalsService;
    @Autowired
    private SecurityUtils securityUtils;
    @Autowired
    private MaterialQCodeService materialQCodeService;
    @Autowired
    private StStocktotalsService stStocktotalsService;
    @Autowired
    private materialOutService materialOutService;
    @Autowired
    private AGVCallingService agvCallingService;
    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;


    @RequestMapping(value = "insPre", method = RequestMethod.GET)
    public R insPre(@RequestParam(value = "searchModel", defaultValue = "") String searchModel1,
                    @RequestParam(value = "userId") String userId) {
        mmSerchModel searchModel = JSONObject.parseObject(searchModel1, mmSerchModel.class);
        //OrgDepartmentDO dept = securityUtils.getDept();
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        searchModel.setDEPARTMENT(department);
        List<intelligencOutModel> pageList = intelligenceWareoutService.getList(searchModel);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "listRk", method = RequestMethod.GET)
    public R listRk(@RequestParam(value = "searchModel", defaultValue = "") String searchModel1) {
        mmSerchModel searchModel = JSONObject.parseObject(searchModel1, mmSerchModel.class);
        OrgDepartmentDO dept = securityUtils.getDept();
        searchModel.setDEPARTMENT(dept.getCode());
        List<intelligencOutModel> pageList = intelligenceWareoutService.getList(searchModel);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        return R.ok().put("map", map);
    }

    //站点下拉框
    @RequestMapping(value = "getzPosition", method = RequestMethod.GET)
    public R getzPosition(@RequestParam(value = "agvposition") String agvposition) {
        List<Map<String, Object>> positionlist = intelligenceWareoutService.getAGVPosition();

        Map<String, Object> map = new HashMap<>();
        map.put("positionlist", positionlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "ToWMSCk", method = RequestMethod.GET)
    public R ToWMSCk(@RequestParam(value = "paramss") String paramss,
                     @RequestParam(value = "FSUSER") String FSUSER,
                     @RequestParam(value = "dgjOutStatus") String dgjOutStatus,
                     @RequestParam(value = "eagvpositionno") String eagvpositionno,
                     @RequestParam(value = "createuserId") String createuserId) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        List<String> tplist = new ArrayList<>();
        List<String> retplist = new ArrayList<>();
        for (Map<String, Object> map : parse) {
            String tp = map.getOrDefault("tp", "nulltp").toString();
            if (!tp.equals("nulltp"))
                tplist.add(tp);
        }
        Set set = new HashSet();
        set.addAll(tplist);
        retplist.addAll(set);
        String PARENTID = materialOutService.selectDepartNo1(createuserId);
        String department = materialOutService.selectDepartNo(PARENTID);
        List<StLostocktotals> lulist = stLostocktotalsService.list(new QueryWrapper<StLostocktotals>().in("TP", retplist).gt("QTY", 0).eq("DEPARTMENT", "00300")
                .in("PS_NAME", "00300-1602-B-LK-01", "00300-1602-B-LK-04", "00300-1602-D-LK-02", "00300-1602-D-LK-05", "00300-1602-C-LK-03", "00300-1602-C-LK-06"));
        StAgvPosition agvPosition = intelligenceWareoutService.getOne(new QueryWrapper<StAgvPosition>().eq("agvpositionno", eagvpositionno));
        String kwsize = "", error = "", type = "1";
        Map<String, Object> maplist = new HashMap<>();
        Integer i = 0;
        StringBuilder stringBuilder = new StringBuilder();
        String userId = intelligenceWareoutService.selectFSUsern(FSUSER);
        String orderWms = getOrderWms("CK");
        if (userId == null || userId.equals(""))
            return R.error("接收人错误！");
        for (int n = 0; n < lulist.size(); n++) {
            String psname = String.valueOf(lulist.get(n).getPsName());
            if (psname.equals("00300-1602-B-LK-04") || psname.equals("00300-1602-D-LK-05") || psname.equals("00300-1602-C-LK-06"))
                kwsize = "1";
            else
                kwsize = "3";
            if (!kwsize.equals(agvPosition.getAgvsizeno()))
                return R.error("库位与目标地点的大小不一致！");
            if (psname.equals("00300-1602-C-GJ-02"))
                return R.error("该物料不在智能立体库！");
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM dd yyyy  KK:mmaa", Locale.ENGLISH);//06 23 2023  2:55PM
        String time = simpleDateFormat.format(date);
        stringBuilder.append("{");
        stringBuilder.append("\"" + "CODE" + "\":" + "\"" + orderWms + "\",");
        stringBuilder.append("\"" + "START_POSITION" + "\":" + "\"" + "" + "\",");
        stringBuilder.append("\"" + "END_POSITION" + "\":" + "\"" + eagvpositionno + "\",");
        stringBuilder.append("\"" + "PLAN_TIME" + "\":" + "\"" + time + "\",");
        stringBuilder.append("\"" + "SEND_TIME" + "\":" + "\"" + time + "\",");
        stringBuilder.append("\"" + "WH_AREA" + "\":" + "\"" + type + "\"");
        stringBuilder.append(",\"DATA\":[");
        for (StLostocktotals map : lulist) {
            MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", map.getErpCode()));
            if (materialQCode == null)
                return R.error("找不到该物料！");
            stringBuilder.append("{");
            stringBuilder.append("\"" + "GOODS_CODE" + "\":" + "\"" + map.getErpCode() + "\",");
            stringBuilder.append("\"" + "GOODS_NAME" + "\":" + "\"" + materialQCode.getMName() + "\",");
            stringBuilder.append("\"" + "QUANTITY" + "\":" + "\"" + map.getQty().toString() + "\",");
            stringBuilder.append("\"" + "SERIAL_NUMBER" + "\":" + "\"" + "" + "\"");
            String olcodice = materialQCode.getOlCodice();
            if (olcodice == null)
                olcodice = "无";
            if (olcodice.equals(""))
                olcodice = "无";
            String arcodice = materialQCode.getArCodice(); //零件图号
            materialIn materialin = new materialIn();
            materialin.setArCodice(map.getArCodice());
            materialin.setFsUser(userId);
            materialin.setCreateDate(new Date());
            materialin.setQty(map.getQty());
            materialin.setCreateUser(createuserId);
            materialin.setWsStatus(2);
            materialin.setWhId(map.getWhId());
            materialin.setPsName(map.getPsName());
            materialin.setErpCode(map.getErpCode());
            materialin.setCoCodice(map.getCoCodice());
            materialin.setProjectnumber(arcodice);
            materialin.setDepartment(department);
            materialin.setOlCodice(olcodice);
            materialin.setDgjOutStatus(Integer.parseInt(dgjOutStatus));
            materialin.setIsTemporaryStatus(0);
            materialin.setIsvalue(1);
            materialin.setStartPosition("");
            materialin.setTp(map.getTp());
            materialin.setToPosition(eagvpositionno);
            materialin.setIspreview(2);
            materialin.setOrderWms(orderWms);
            materialin.setTool("AGV");
            materialin.setIsrk(0);
            materialin.setIspreview(2);
            i++;
            if (i == lulist.size())
                stringBuilder.append("}]}");
            else
                stringBuilder.append("},");
            if (!materialOutService.save(materialin))
                error = "SAVE_FALSE";
        }
        if (!error.equals("SAVE_FALSE")) {
            List<intelligencOutModel> rkList = intelligenceWareoutService.getRkList(department, retplist);
            //调用接口
            String strxml = stringBuilder.toString();
            SERPService serpService = new SERPService();
            IERPService ierpService = serpService.getBasicHttpBindingIERPService();
            RESULT msnsgestock = ierpService.manageOUTCREATEMES(strxml);
            if (msnsgestock.isRESULTFLAG()) {
                savelog("WMS出库接口调用",strxml,"成功");
                //更新库存1入3出
                String status = crkkc(3, orderWms, lulist);
                if (status.equals("success")) {
                    maplist.put("rkList", rkList);
                    maplist.put("msg", "出库成功！");
                    return R.ok().put("maplist", maplist);
                } else
                    return R.error("WMS出库接口调用成功，库存更新失败：" + status + "。出库失败！");
            } else {
                savelog("WMS出库接口调用",strxml,"失败");
                return R.error("WMS出库接口调用失败，出库失败！");
            }
        } else
            return R.error("出库明细保存失败，出库失败！");
    }


    public String getOrderWms(String type) {
        String nowno = imaterialInService.getnow2();
        String count = "0000";
        String OrderWms = type + nowno + count;
        //判断OrderWms是否从0000开始
        String OrderWmsN = imaterialInService.selectOrderWms(nowno);
        if (OrderWmsN != null && OrderWmsN.length() != 0) {
            int pc = Integer.parseInt(OrderWmsN.substring(OrderWmsN.length() - 4)) + 1;
            OrderWms = OrderWmsN.substring(0, (OrderWmsN.length() - Integer.toString(pc).length())) + pc;
        }
        return OrderWms;
    }

    public String crkkc(Integer type, String code, List<StLostocktotals> lulist) {
        for (StLostocktotals map : lulist) {
            String b = map.getErpCode();
            Map<String, Object> a = materialOutService.getMap(new QueryWrapper<materialIn>().eq("ERP_CODE", map.getErpCode()).eq("ORDER_WMS", code).eq("ISRK", 0));
            materialIn material = materialOutService.getOne(new QueryWrapper<materialIn>().eq("ERP_CODE", map.getErpCode()).eq("ORDER_WMS", code).eq("ISRK", 0));
            if (!(material == null)) {
                Float qty = material.getQty();
                String department = material.getDepartment();
                String cocodice = material.getCoCodice();
                String whid = material.getWhId();
                String psname = material.getPsName();
                Integer dgjstatus = material.getDgjOutStatus();
                String arcodice = material.getArCodice();
                String olcodice = material.getOlCodice();
                String mno = material.getProjectnumber();
                String stockBarcode = material.getTp();
                if (code != null && type.equals(1)) { //入库
                    StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("ar_codice", arcodice).eq("wh_id", whid).eq("department", department));
                    if (zkc == null) {
                        StStocktotals stocktotals = new StStocktotals();
                        stocktotals.setWhId(whid);
                        stocktotals.setArCodice(arcodice);
                        stocktotals.setQty(qty);
                        stocktotals.setCreateDate(new Date());
                        stocktotals.setLastDate(new Date());
                        stocktotals.setDepartment(department);
                        stStocktotalsService.save(stocktotals);
                    } else {
                        zkc.setQty(zkc.getQty() + qty);
                        zkc.setLastDate(new Date());
                        stStocktotalsService.updateById(zkc);
                    }
                    StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", map.getErpCode()).eq("tp", stockBarcode).eq("PS_NAME", psname).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("AR_CODICE", arcodice).eq("CO_CODICE", cocodice).eq("OL_CODICE", olcodice));
                    if (kwkc == null) {
                        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", map.getErpCode()));
                        String jldw = materialQCode.getJldw();
                        StLostocktotals lostocktotals = new StLostocktotals();
                        lostocktotals.setWhId(whid);
                        lostocktotals.setPsName(psname);
                        lostocktotals.setArCodice(arcodice);
                        lostocktotals.setQty(qty);
                        lostocktotals.setCoCodice(cocodice);
                        lostocktotals.setCreatetime(new Date());
                        lostocktotals.setLasttime(new Date());
                        lostocktotals.setDepartment(department);
                        lostocktotals.setMNo(mno);
                        lostocktotals.setMName(map.getMName());
                        lostocktotals.setOlCodice(olcodice);
                        lostocktotals.setErpCode(map.getErpCode());
                        lostocktotals.setJldw(jldw);
                        lostocktotals.setTp(stockBarcode);
                        stLostocktotalsService.save(lostocktotals);
                    } else {
                        kwkc.setQty(kwkc.getQty() + qty);
                        kwkc.setLasttime(new Date());
                        stLostocktotalsService.updateById(kwkc);
                    }
                    StAgvcalled agvcalled = agvCallingService.getOne(new QueryWrapper<StAgvcalled>().eq("CODE", code).eq("STOCK_BARCODE", stockBarcode).eq("GOODS_CODE", map.getErpCode()).eq("STATUS", 1).eq("TYPE", type).eq("QUANTITY", qty));
                    if (agvcalled != null) {
                        agvcalled.setStatus(2);
                        agvCallingService.updateById(agvcalled);
                    }
                }
                if (code != null && type.equals(3)) { //出库
                    StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("AR_CODICE", arcodice).eq("WH_ID", whid).eq("DEPARTMENT", department));
                    if (zkc == null)
                        return "无总库存";
                    if (zkc.getQty() < qty)
                        return "总库存不足";
                    StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", map.getErpCode()).eq("tp", stockBarcode).eq("PS_NAME", psname).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("AR_CODICE", arcodice).eq("CO_CODICE", cocodice).eq("OL_CODICE", olcodice));
                    if (kwkc == null)
                        return "无库位库存";
                    if (kwkc.getQty() < qty)
                        return "库位库存不足";
                    zkc.setQty(zkc.getQty() - qty);
                    zkc.setLastDate(new Date());
                    stStocktotalsService.updateById(zkc);
                    kwkc.setQty(kwkc.getQty() - qty);
                    kwkc.setLasttime(new Date());
                    stLostocktotalsService.updateById(kwkc);
                }
                material.setIsrk(1);
                material.setIspreview(2);
                materialOutService.updateById(material);
            }
        }
        return "success";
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

