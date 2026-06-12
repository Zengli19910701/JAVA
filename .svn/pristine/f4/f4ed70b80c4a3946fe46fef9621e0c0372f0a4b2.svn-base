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
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.service.BasKniftoolsService;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.*;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.icxf.ERPService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import io.swagger.models.auth.In;
import jdk.nashorn.internal.codegen.CompilerConstants;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Call;
import org.dom4j.DocumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.wsdl.*;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import static org.apache.commons.math3.exception.util.LocalizedFormats.START_POSITION;

@RestController
@RequestMapping("/AGVCalling")
@Slf4j
public class AGVCallingController extends BaseController {

    @Autowired
    private AGVCallingService agvCallingService;
    @Autowired
    private ImaterialInService imaterialInService;
    @Autowired
    private BasSingleinfoService basSingleinfoService;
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
    private BasKniftoolsService basKniftoolsService;
    @Autowired
    private ManuProcessService manuProcessService;
    @Autowired
    private intelligenceWareoutService intelligenceWareoutService;
    @Autowired
    private getInterfaceService getInterfaceService;


    @RequestMapping(value = "getList", method = RequestMethod.GET)
    public R getList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                     @RequestParam(value = "size", defaultValue = "10") Integer size,
                     @RequestParam(value = "userId") String userId) {
        Page<agvcallModel> page = new Page<>(current, size);
        IPage<agvcallModel> pageList = agvCallingService.getList(page, userId);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryList", method = RequestMethod.GET)
    public R queryList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                       @RequestParam(value = "size", defaultValue = "10") Integer size,
                       @RequestParam(value = "searchModel", defaultValue = "") String searchModel1) {
        agvcallModel searchModel = JSONObject.parseObject(searchModel1, agvcallModel.class);
        Page<agvcallModel> page = new Page<>(current, size);
        IPage<agvcallModel> pageList = agvCallingService.queryList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "readCode", method = RequestMethod.GET)
    public R readCode(@RequestParam(value = "readCode") String readCode,
                      @RequestParam(value = "userId") String userId) {
        agvCallingService.remove(new QueryWrapper<StAgvcalled>().eq("status", 0).eq("CREATE_USER", userId));
        agvCodeModel codeModel = JSONObject.parseObject(readCode, agvCodeModel.class);
        String erpCode = "", qty = "", mName = "";
        String nowdate = imaterialInService.getnow();
        String OrderWms = getOrderWms("RK");
        // List<agvwlModel> models = new ArrayList<>();
        String GetNode = codeModel.getGetNode();
        String PutNode = codeModel.getPutNode();
        String BoxCode = codeModel.getBoxCode();
        String PartCode = codeModel.getPartCode();
        int i = 0, j = 0, n = 0;
        if (PartCode.length() > 0) {
            String[] arr = PartCode.split(";"); //GZ123456:1;GZ456123:5
            for (String code : arr) {
                //agvwlModel model = new agvwlModel();
                erpCode = arr[i].split(":")[0]; //GZ123456
                qty = arr[i].split(":")[1]; //1
                MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", erpCode));
                if (materialQCode == null)
                    return R.error("条码为" + erpCode + "的物料不存在，读取失败！");
                mName = materialQCode.getMName();
                j = agvCallingService.insAGV(OrderWms, BoxCode, GetNode, PutNode, erpCode, mName, qty, nowdate, userId);
                if (j == 1)
                    n++;
                i++;
            }
            if (n == arr.length)
                return R.ok(n + "条物料呼叫信息读取成功");
            else
                return R.error("读取失败");
        } else {
            j = agvCallingService.insAGV(OrderWms, BoxCode, GetNode, PutNode, erpCode, mName, qty, nowdate, userId);
            if (j == 1)
                n++;
            return R.ok(n + "条物料呼叫信息读取成功");
        }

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

    // @AceAuth("获取单个")
    @RequestMapping(value = "getOne", method = RequestMethod.GET)
    public R getOne(@RequestParam(value = "id") String id) {
        agvcallModel agvcallModel = agvCallingService.getOne(id);
        String agvmsg = agvcallModel.getAgvmsg();
        if (agvmsg.equals("重载"))
            agvmsg = "0";
        else agvmsg = "1";
        agvcallModel.setAgvmsg(agvmsg);
        List<agvcallModel> list = new ArrayList<>();
        list.add(0, agvcallModel);
        Map<String, Object> map = new HashMap<>();
        map.put("agvcallModel", agvcallModel);
        map.put("list", list);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "agvCalling", method = RequestMethod.GET)
    public R agvCalling(@RequestParam(value = "dataList") String dataList,
                        @RequestParam(value = "userId") String userId,
                        @RequestParam(value = "whid", defaultValue = "") String whid) {
        String goodsCode = "", goodsName = "", quantity = "", serialNumber = "";
        List<String> erpcodelist = new ArrayList<>();
        List<String> reerpcodelist = new ArrayList<>();
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(dataList);
        Integer count = parse.size(), i = 0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String eagvpositionnoone = parse.get(0).getOrDefault("endPosition", "").toString();
        String code = parse.get(0).get("code").toString();
        String stockBarcode = parse.get(0).getOrDefault("stockBarcode", "").toString();
        String sagvpositionno = parse.get(0).getOrDefault("startPosition", "").toString();
        String type = parse.get(0).getOrDefault("type", "").toString();
        String whArea = parse.get(0).getOrDefault("whArea", "").toString();
        if (Integer.parseInt(eagvpositionnoone) >= 81 && Integer.parseInt(eagvpositionnoone) <= 85) {
            //TYPE, CODE ,STOCK_BARCODE,START_POSITION,END_POSITION,WH_AREA
            if (whid.equals("") || whid == null)
                return R.error("请选择库房类型！");
            stringBuilder.append("\"" + "TYPE" + "\":" + "\"" + type + "\",");
            stringBuilder.append("\"" + "CODE" + "\":" + "\"" + code + "\",");
            stringBuilder.append("\"" + "STOCK_BARCODE" + "\":" + "\"" + stockBarcode + "\",");
            stringBuilder.append("\"" + "START_POSITION" + "\":" + "\"" + sagvpositionno + "\",");
            stringBuilder.append("\"" + "END_POSITION" + "\":" + "\"" + eagvpositionnoone + "\",");
            stringBuilder.append("\"" + "WH_AREA" + "\":" + "\"" + whArea + "\"");
        } else {
            //CODE ,START_POSITION,END_POSITION,STOCK_BARCODE
            stringBuilder.append("\"" + "CODE" + "\":" + "\"" + code + "\",");
            stringBuilder.append("\"" + "START_POSITION" + "\":" + "\"" + sagvpositionno + "\",");
            stringBuilder.append("\"" + "END_POSITION" + "\":" + "\"" + eagvpositionnoone + "\",");
            stringBuilder.append("\"" + "STOCK_BARCODE" + "\":" + "\"" + stockBarcode + "\"");
        }
        stringBuilder.append(",\"DATA\":[");
        for (Map<String, Object> map : parse) {
            //GOODS_CODE,GOODS_NAME,QUANTITY,SERIAL_NUMBER
            stringBuilder.append("{");
            goodsCode = map.getOrDefault("goodsCode", "").toString();
            goodsName = map.getOrDefault("goodsName", "").toString();
            quantity = map.getOrDefault("quantity", "").toString();
            serialNumber = map.getOrDefault("serialNumber", "").toString();
            stringBuilder.append("\"" + "GOODS_CODE" + "\":" + "\"" + goodsCode + "\",");
            stringBuilder.append("\"" + "GOODS_NAME" + "\":" + "\"" + goodsName + "\",");
            stringBuilder.append("\"" + "QUANTITY" + "\":" + "\"" + quantity + "\",");
            stringBuilder.append("\"" + "SERIAL_NUMBER" + "\":" + "\"" + serialNumber + "\"");
            i++;
            if (i == count)
                stringBuilder.append("}]}");
            else
                stringBuilder.append("},");
        }
        String strxml = stringBuilder.toString();
        String returnmsg = "", errormsg = "";
        Integer a = 0, b = 0;
        if (Integer.parseInt(eagvpositionnoone) >= 81 && Integer.parseInt(eagvpositionnoone) <= 85) {
            for (Map<String, Object> map : parse) {
                String var = map.getOrDefault("goodsCode", "nullerpcode").toString();
                if (!var.equals("nullerpcode"))
                    erpcodelist.add(var);
                goodsCode = map.getOrDefault("goodsCode", "").toString();
                quantity = map.getOrDefault("quantity", "").toString();
                returnmsg = agvRk(whid, userId, code, sagvpositionno, eagvpositionnoone, stockBarcode, goodsCode, quantity);
                if (returnmsg.equals("SAVE_SUCCESS")) {
                    b++;
                } else
                    errormsg += returnmsg + "\n";
                a++;
            }
            if (a.equals(b)) {
                SERPService serpService = new SERPService();
                IERPService ierpService = serpService.getBasicHttpBindingIERPService();
                RESULT msnsgestock = ierpService.manageINCreateMES(strxml);
                if (msnsgestock.isRESULTFLAG()) {
                    savelog("WMS入库接口调用",strxml,"成功");
                    //改状态
                    agvCallingService.upagv("1", userId, code, stockBarcode, sagvpositionno, eagvpositionnoone);
                    Set set1 = new HashSet();
                    set1.addAll(erpcodelist);
                    reerpcodelist.addAll(set1);
                    List<StLostocktotals> lulist = intelligenceWareoutService.lkruList(stockBarcode, reerpcodelist);
                    String status = crkkc(1, code, lulist);
                    if (status.equals("success")) {
                        return R.ok("入库成功！");
                    } else
                        return R.error("WMS入库接口调用成功，但库存更新失败：" + status + "。入库失败！");
                } else {
                    savelog("WMS入库接口调用",strxml,"失败");
                    return R.error("AGV入库接口调用失败，呼叫失败！");
                }
            } else
                return R.error(errormsg);
        } else {
            SERPService serpService = new SERPService();
            IERPService ierpService = serpService.getBasicHttpBindingIERPService();
            RESULT msnsgestock = ierpService.manageSTOCKBARCODECONVERT(strxml);
            if (msnsgestock.isRESULTFLAG()) {
                savelog("WMS托盘转移接口调用",strxml,"成功");
                //改状态
                agvCallingService.upagv("2", userId, code, stockBarcode, sagvpositionno, eagvpositionnoone);
                return R.ok("呼叫成功！");
            } else {
                savelog("WMS托盘转移接口调用",strxml,"失败");
                return R.error("AGV托盘转移接口调用失败，呼叫失败！");
            }
        }
    }

    @RequestMapping(value = "dataFormSubmit", method = RequestMethod.GET)
    public R dataFormSubmit(@RequestParam(value = "isInserting") boolean isInserting, @RequestParam(value = "id", defaultValue = "") String id, @RequestParam(value = "agvmsg") String agvmsg,
                            @RequestParam(value = "sagvposition") String sagvposition, @RequestParam(value = "sagvpositionname") String sagvpositionname,
                            @RequestParam(value = "eagvposition") String eagvposition, @RequestParam(value = "eagvpositionname") String eagvpositionname,
                            @RequestParam(value = "agvsize", defaultValue = "") String agvsize, @RequestParam(value = "stockBarcode", defaultValue = "") String stockBarcode,
                            @RequestParam(value = "dataList") String dataList, @RequestParam(value = "userId") String userId) {
        String msg = "", code = "", qty = "";
        if (agvmsg.equals("0"))
            agvmsg = "重载";
        else agvmsg = "叉车";
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(dataList);
        if (parse.size() > 0) {
            code = parse.get(0).getOrDefault("goodsCode", "").toString();
            qty = parse.get(0).getOrDefault("quantity", "").toString();
        }
        if (eagvposition.equals("立库区域")) { //立库区域必填托盘条码、物料条码、物料数量
            if (parse.isEmpty() || parse.size() == 0) {
                return R.error("请将物料信息填写完整！");
            } else {
                for (Map<String, Object> map : parse) {
                    String goodsCode = map.get("goodsCode").toString();
                    String quantity = map.get("quantity").toString();
                    if (agvmsg.equals("叉车")) {  //叉车必填取货站点、送货站点、托盘规格
                        if (agvsize.length() == 0 && stockBarcode.length() == 0) {
                            return R.error("请指定托盘规格和托盘条码！");
                        } else if (agvsize.length() == 0 || stockBarcode.length() == 0) {
                            if (agvsize.length() == 0) {
                                String firstMsg = stockBarcode.substring(0, 1);
                                if (firstMsg != "T" && firstMsg != "M" && firstMsg != "S") {
                                    return R.error("请选择托盘规格！");
                                } else {
                                    if (firstMsg.equals("T")) {
                                        agvsize = "3";
                                    } else if (firstMsg.equals("M")) {
                                        agvsize = "2";
                                    } else if (firstMsg.equals("S")) {
                                        agvsize = "1";
                                    } else {
                                        return R.error("不存在此规格托盘！");
                                    }
                                    msg = agcmsgSend(isInserting, id, sagvpositionname, eagvpositionname, stockBarcode, goodsCode, quantity, userId);
                                }
                            } else {
                                return R.error("请输入托盘条码！");
                            }
                        } else if (agvsize.length() > 0 && stockBarcode.length() > 0) {
                            String firstMsg = stockBarcode.substring(0, 1);
                            if (firstMsg.equals("T") || firstMsg.equals("M") || firstMsg.equals("S")) {
                                if ((agvsize.equals("3") && firstMsg.equals("T")) || (agvsize.equals("2") && firstMsg.equals("M")) || (agvsize.equals("1") && firstMsg.equals("S"))) {
                                    msg = agcmsgSend(isInserting, id, sagvpositionname, eagvpositionname, stockBarcode, goodsCode, quantity, userId);
                                } else {
                                    return R.error("选择托盘规格和输入不一致请重新输入！");
                                }
                            } else {
                                if (agvsize.equals("1")) {
                                    stockBarcode = "S" + stockBarcode;
                                } else if (agvsize.equals("2")) {
                                    stockBarcode = "M" + stockBarcode;
                                } else if (agvsize.equals("3")) {
                                    stockBarcode = "T" + stockBarcode;
                                }
                                msg = agcmsgSend(isInserting, id, sagvpositionname, eagvpositionname, stockBarcode, goodsCode, quantity, userId);
                            }

                        }
                    } else {
                        if (sagvpositionname == "" || sagvpositionname == null || eagvpositionname == "" || eagvpositionname == null || sagvpositionname == null || quantity == "" || qty == null) {
                            return R.error("请将数据填写完整！");
                        } else {
                            msg = agcmsgSend(isInserting, id, sagvpositionname, eagvpositionname, stockBarcode, goodsCode, quantity, userId);
                        }
                    }
                }
            }

        } else {
            if (sagvpositionname == "" || sagvpositionname == null || eagvpositionname == "" || eagvpositionname == null || agvsize == "" || agvsize == null) {
                return R.error("请将数据填写完整！");
            } else {
                msg = agcmsgSend(isInserting, id, sagvpositionname, eagvpositionname, stockBarcode, code, qty, userId);
            }
        }
        return R.ok(msg);
    }

    public String agcmsgSend(boolean isInserting, String id, String sagvpositionname, String eagvpositionname, String stockBarcode, String goodsCode, String quantity, String userId) {
        stockBarcode = stockBarcode == null ? "" : stockBarcode;
        goodsCode = goodsCode == null ? "" : goodsCode;
        quantity = quantity == "" ? "0" : quantity;
        String mName = "";
        String nowdate = imaterialInService.getnow();
        String OrderWms = getOrderWms("RK");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (goodsCode.length() > 0)
            mName = agvCallingService.selName(goodsCode);
        if (isInserting) { //新增
            List<StAgvcalled> agvlist = agvCallingService.list(new QueryWrapper<StAgvcalled>().eq("CREATE_USER", userId).eq("STATUS", "0"));
            if (agvlist.size() > 0) {
                OrderWms = agvlist.get(0).getCode();
                String start = agvlist.get(0).getStartPosition();
                String end = agvlist.get(0).getEndPosition();
                String stockbarcode = agvlist.get(0).getStockBarcode();
                if (!(start.equals(sagvpositionname) && end.equals(eagvpositionname) && stockbarcode.equals(stockBarcode)))
                    return "有未呼叫的任务，只能新增同位置、同托盘的呼叫任务！";
                for (StAgvcalled agv : agvlist) {
                    String goods = agv.getGoodsCode();
                    if (goods.equals(goodsCode))
                        return "任务物料重复,新增失败!";
                }
            }
            List<Object> list = materialQCodeService.listObjs(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", goodsCode));
            if (list.size() <= 0)
                return "物料不存在，新增失败！";
            int n = agvCallingService.insAGV(OrderWms, stockBarcode, sagvpositionname, eagvpositionname, goodsCode, mName, quantity, nowdate, userId);
            if (n == 1)
                return "转运至" + eagvpositionname + "站点的任务新增成功";
            else return "转运至" + eagvpositionname + "站点的任务新增失败";
        } else { //修改
            StAgvcalled agvCalling = agvCallingService.getOne(new QueryWrapper<StAgvcalled>().eq("id", id));
//            agvCalling.setStockBarcode(stockBarcode);
//            agvCalling.setStartPosition(sagvpositionname);
//            agvCalling.setEndPosition(eagvpositionname);
            agvCalling.setGoodsCode(goodsCode);
            agvCalling.setGoodsName(mName);
            agvCalling.setQuantity(Float.parseFloat(quantity));
            try {
                Date now = simpleDateFormat.parse(nowdate);
                agvCalling.setCreateDate(now);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            if (agvCallingService.updateById(agvCalling)) {
                return "转运至" + eagvpositionname + "站点的任务更新成功";
            } else {
                return "转运至" + eagvpositionname + "站点的任务更新失败";
            }
        }
    }

    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<StAgvcalled> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        agvCallingService.remove(wrapper);
        if (agvCallingService.remove(wrapper)) {
            return R.ok("删除成功！");
        }
        return R.error("删除失败！");
    }

    //区域下拉框
    @RequestMapping(value = "getqPosition", method = RequestMethod.GET)
    public R getqPosition(@RequestParam(value = "agvpositionno") String agvpositionno,
                          @RequestParam(value = "agvmsg") String agvmsg) {
        if (agvmsg.equals("0"))
            agvmsg = "重载";
        else agvmsg = "叉车";
        List<Map<String, Object>> positionlist = agvCallingService.getQYPosition(agvmsg);
        Map<String, Object> map = new HashMap<>();
        map.put("positionlist", positionlist);
        return R.ok().put("map", map);
    }

    //站点下拉框
    @RequestMapping(value = "getzPosition", method = RequestMethod.GET)
    public R getzPosition(@RequestParam(value = "agvposition") String agvposition,
                          @RequestParam(value = "agvmsg") String agvmsg) {
        if (agvmsg.equals("0"))
            agvmsg = "重载";
        else agvmsg = "叉车";
        List<Map<String, Object>> positionlist = agvCallingService.getAGVPosition(agvposition, agvmsg);
        Map<String, Object> map = new HashMap<>();
        map.put("positionlist", positionlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "ToWMSRk", method = RequestMethod.GET)
    public R ToWMSRk(@RequestParam(value = "paramss") String paramss,
                     @RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        List<String> tplist = new ArrayList<>();
        List<String> erpcodelist = new ArrayList<>();
        List<String> reerpcodelist = new ArrayList<>();
        String now = imaterialInService.getnow();
        for (Map<String, Object> map : parse) {
            String tp = map.getOrDefault("tp", "nulltp").toString();
            String tpsize = tp.substring(0, 1);
            StAgvPosition agvPosition = intelligenceWareoutService.getOne(new QueryWrapper<StAgvPosition>().eq("AGVPOSITIONNO", map.get("qszd")).like("UPDOWN", "取"));
            if (agvPosition == null)
                return R.error("起始站点不存在或不允许取货！");
            if (!((agvPosition.getAgvsizeno().equals("3") && tpsize.equals("T")) || (agvPosition.getAgvsizeno().equals("2") && tpsize.equals("M")) || (agvPosition.getAgvsizeno().equals("1") && tpsize.equals("S"))))
                return R.error("托盘大小与站点AGV大小不一致！");
            if (!tp.equals("nulltp"))
                tplist.add(tp);
        }
        Set set = new HashSet();
        List<String> retplist = new ArrayList<>();
        set.addAll(tplist);
        retplist.addAll(set);
        String temptp = "", tempqszd = "";
        for (int m = 0; m < parse.size(); m++) {
            temptp = parse.get(m).get("tp").toString();
            tempqszd = parse.get(m).get("qszd").toString();
            for (int n = m + 1; n < parse.size(); n++) {
                if (temptp.equals(parse.get(n).get("tp").toString()))
                    if (!tempqszd.equals(parse.get(n).get("qszd").toString()))
                        return R.error("同托盘的起始站点不同，入库失败！");
            }
        }
        for (String temp : retplist) {
            List<Map<String, Object>> modelList = parse.stream().filter(item -> item.get("tp").toString().equals(temp)).collect(Collectors.toList());
            int i = 0;
            StringBuilder stringBuilder = new StringBuilder();
            String code = getOrderWms("RK");
            stringBuilder.append("{");
            stringBuilder.append("\"" + "TYPE" + "\":" + "\"" + "1" + "\",");
            stringBuilder.append("\"" + "CODE" + "\":" + "\"" + code + "\",");
            stringBuilder.append("\"" + "STOCK_BARCODE" + "\":" + "\"" + temp + "\",");
            stringBuilder.append("\"" + "START_POSITION" + "\":" + "\"" + modelList.get(0).get("qszd") + "\",");
            stringBuilder.append("\"" + "END_POSITION" + "\":" + "\"" + "81" + "\",");
            stringBuilder.append("\"" + "WH_AREA" + "\":" + "\"" + "1" + "\",");
            stringBuilder.append(",\"DATA\":[");
            for (Map<String, Object> map : modelList) {
                String var = map.getOrDefault("erpCode", "nullerpcode").toString();
                if (!var.equals("nullerpcode"))
                    erpcodelist.add(var);
                agvCallingService.insAGV(code, temp, map.get("qszd").toString(), "81", map.getOrDefault("erpCode", "").toString(), map.getOrDefault("mname", "").toString(), map.getOrDefault("inqty", "").toString(), now, userId);
                stringBuilder.append("{");
                stringBuilder.append("\"" + "GOODS_CODE" + "\":" + "\"" + map.getOrDefault("erpCode", "").toString() + "\",");
                stringBuilder.append("\"" + "GOODS_NAME" + "\":" + "\"" + map.getOrDefault("mname", "").toString() + "\",");
                stringBuilder.append("\"" + "QUANTITY" + "\":" + "\"" + map.getOrDefault("inqty", "").toString() + "\",");
                stringBuilder.append("\"" + "SERIAL_NUMBER" + "\":" + "\"" + "" + "\"");
                i++;
                if (i == modelList.size())
                    stringBuilder.append("}]}");
                else
                    stringBuilder.append("},");
            }
            String strxml = stringBuilder.toString();
            String returnmsg = "", errormsg = "";
            Integer a = 0, b = 0;
            for (Map<String, Object> map : modelList) {
                returnmsg = agvRk(map.getOrDefault("whId", "").toString(), userId, code, modelList.get(0).get("qszd").toString(), "81", temp, map.getOrDefault("erpCode", "").toString(), map.getOrDefault("inqty", "").toString());
                if (returnmsg.equals("SAVE_SUCCESS")) {
                    b++;
                } else
                    errormsg += returnmsg + "\n";
                a++;
            }
            if (a.equals(b)) {
                SERPService serpService = new SERPService();
                IERPService ierpService = serpService.getBasicHttpBindingIERPService();
                RESULT msnsgestock = ierpService.manageINCreateMES(strxml);
                if (msnsgestock.isRESULTFLAG()) {
                    Set set1 = new HashSet();
                    set1.addAll(erpcodelist);
                    reerpcodelist.addAll(set1);
                    List<StLostocktotals> lulist = intelligenceWareoutService.lkruList(modelList.get(0).get("tp").toString(), reerpcodelist);
                    String status = crkkc(1, code, lulist);
                    if (status.equals("success")) {
                        savelog("WMS入库接口调用",strxml,"成功");
                    } else
                        return R.error("WMS入库接口调用成功，但库存更新失败：" + status + "。入库失败！");
                } else {
                    savelog("WMS入库接口调用",strxml,"失败");
                    return R.error("WMS入库接口调用失败，呼叫失败！");
                }
            } else
                return R.error(errormsg);
        }
        List<intelligencOutModel> rkList = intelligenceWareoutService.getRkList("00300", retplist);
        Map<String, Object> maplist = new HashMap<>();
        maplist.put("rkList", rkList);
        maplist.put("msg", "入库成功！");
        return R.ok().put("maplist", maplist);
        //return R.ok("入库成功！");
    }


    public String agvRk(String whid, String userId, String code, String sagvpositionno, String eagvpositionnoone, String stockBarcode, String goodsCode, String quantity) {
        String PARENTID = materialOutService.selectDepartNo1(userId);
        String department = materialOutService.selectDepartNo(PARENTID);
        //OrgDepartmentDO dept = securityUtils.getDept();
        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", goodsCode));
        if (materialQCode == null)
            return "找不到该物料！";
        String cocosice = materialQCode.getCoCodice();
        String munm = materialQCode.getMNum();
        String olcodice = materialQCode.getOlCodice();
        if (olcodice == null)
            olcodice = "无";
        if (olcodice.equals(""))
            olcodice = "无";
        String arcodice = materialQCode.getArCodice(); //零件图号
        if (whid.equals("11")) {
            String tp = stockBarcode.substring(0, 1);
            String tpBm = "", kwSize = "3";
            if (tp.equals("T")) {
                tpBm = "00300-1602-B-LK-01";
            } else if (tp.equals("S")) {
                tpBm = "00300-1602-B-LK-04";
                kwSize = "1";
            }
            List<BasSingleinfo> single = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().eq("SINGLE_NO", goodsCode));
            if (single.size() > 0)
                olcodice = single.get(0).getOlCodice();
            else
                return "非半成品条码，无法入半成品库!";
            StLostocktotals kc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", goodsCode).eq("tp", stockBarcode).eq("PS_NAME", tpBm).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("CO_CODICE", cocosice).gt("qty", 0));
            if (!(kc == null)) {
                //出库
                StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("AR_CODICE", munm).eq("WH_ID", whid).eq("DEPARTMENT", department).gt("QTY", 0));
                if (zkc == null)
                    return "总库存不足！";
                kc.setQty(kc.getQty() - 1);
                kc.setLasttime(new Date());
                zkc.setQty(zkc.getQty() - 1);
                zkc.setLastDate(new Date());
                if (stLostocktotalsService.updateById(kc) && stStocktotalsService.updateById(zkc)) {
                    materialIn materialin = new materialIn();
                    materialin.setArCodice(munm);
                    materialin.setFsUser(userId);
                    materialin.setCreateDate(new Date());
                    materialin.setQty(Float.valueOf("1"));
                    materialin.setCreateUser(userId);
                    materialin.setWsStatus(2);
                    materialin.setWhId("11");
                    materialin.setPsName(tpBm);
                    materialin.setErpCode(goodsCode);
                    materialin.setCoCodice(cocosice);
                    materialin.setProjectnumber(arcodice);
                    materialin.setDepartment(department);
                    materialin.setOlCodice(olcodice);
                    materialin.setDgjOutStatus(0);
                    materialin.setIsTemporaryStatus(0);
                    materialin.setIsvalue(1);
                    materialin.setStartPosition(sagvpositionno);
                    materialin.setTp(stockBarcode);
                    materialin.setToPosition(eagvpositionnoone);
                    materialin.setIspreview(2);
                    materialin.setOrderWms(code);
                    materialin.setTool("AGV");
                    materialOutService.save(materialin);
                }
            }
            StLostocktotals singlekc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", goodsCode).eq("tp", stockBarcode).eq("DEPARTMENT", department).eq("WH_ID", whid).gt("qty", 0));
            if (!(singlekc == null))
                return "单件已入库，请先出库!";
            materialIn materialin = new materialIn();
            materialin.setArCodice(munm);
            materialin.setFsUser(userId);
            materialin.setCreateDate(new Date());
            materialin.setQty(Float.valueOf("1"));
            materialin.setCreateUser(userId);
            materialin.setWsStatus(1);
            materialin.setWhId("11");
            materialin.setPsName(tpBm);
            materialin.setErpCode(goodsCode);
            materialin.setCoCodice(cocosice);
            materialin.setProjectnumber(arcodice);
            materialin.setDepartment(department);
            materialin.setOlCodice(olcodice);
            materialin.setDgjOutStatus(0);
            materialin.setIsTemporaryStatus(0);
            materialin.setIsvalue(1);
            materialin.setStartPosition(sagvpositionno);
            materialin.setTp(stockBarcode);
            materialin.setToPosition(eagvpositionnoone);
            materialin.setIspreview(2);
            materialin.setOrderWms(code);
            materialin.setTool("AGV");
            materialin.setIsrk(0);
            if (materialOutService.save(materialin))
                return "SAVE_SUCCESS";
        }
        if (whid.equals("8")) {
            String tp = stockBarcode.substring(0, 1);
            String tpBm = "";
            if (tp.equals("T")) {
                tpBm = "00300-1602-D-LK-02";
            } else if (tp.equals("S"))
                tpBm = "00300-1602-D-LK-05";
            BasKniftools basKniftools = basKniftoolsService.getOne(new QueryWrapper<BasKniftools>().eq("MATERIAL_NUMBER", munm));
            if (basKniftools == null)
                return "不存在该工装刀具！";
            materialIn materialin = new materialIn();
            materialin.setArCodice(munm);
            materialin.setFsUser(userId);
            materialin.setCreateDate(new Date());
            materialin.setQty(Float.valueOf(quantity));
            materialin.setCreateUser(userId);
            materialin.setWsStatus(1);
            materialin.setWhId("8");
            materialin.setPsName(tpBm);
            materialin.setErpCode(goodsCode);
            materialin.setCoCodice(cocosice);
            materialin.setProjectnumber(arcodice);
            materialin.setDepartment(department);
            materialin.setOlCodice(olcodice);
            materialin.setDgjOutStatus(0);
            materialin.setIsTemporaryStatus(0);
            materialin.setIsvalue(1);
            materialin.setStartPosition(sagvpositionno);
            materialin.setTp(stockBarcode);
            materialin.setToPosition(eagvpositionnoone);
            materialin.setIspreview(2);
            materialin.setOrderWms(code);
            materialin.setTool("AGV");
            materialin.setIsrk(0);
            if (materialOutService.save(materialin))
                return "SAVE_SUCCESS";
        }
        if (whid.equals("6")) {
            String tp = stockBarcode.substring(0, 1);
            String tpBm = "";
            if (tp.equals("T")) {
                tpBm = "00300-1602-C-LK-03";
            } else if (tp.equals("S"))
                tpBm = "00300-1602-C-LK-06";
            List<BasSingleinfo> single = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().eq("SINGLE_NO", goodsCode));
            if (single.size() > 0)
                olcodice = single.get(0).getOlCodice();
            List<Object> basKniftools = manuProcessService.listObjs(new QueryWrapper<ManuProcess>().eq("OL_CODICE", olcodice).eq("CP_FLAG", "工序").ne("LA_STATUS", 50));
            if (single.size() > 0 && basKniftools.size() > 0)
                return "该零件未生产完成，无法入成品库！";
            materialIn materialin = new materialIn();
            materialin.setArCodice(munm);
            materialin.setFsUser(userId);
            materialin.setCreateDate(new Date());
            materialin.setQty(Float.valueOf(quantity));
            materialin.setCreateUser(userId);
            materialin.setWsStatus(1);
            materialin.setWhId("6");
            materialin.setPsName(tpBm);
            materialin.setErpCode(goodsCode);
            materialin.setCoCodice(cocosice);
            materialin.setProjectnumber(arcodice);
            materialin.setDepartment(department);
            materialin.setOlCodice(olcodice);
            materialin.setDgjOutStatus(0);
            materialin.setIsTemporaryStatus(0);
            materialin.setIsvalue(1);
            materialin.setStartPosition(sagvpositionno);
            materialin.setTp(stockBarcode);
            materialin.setToPosition(eagvpositionnoone);
            materialin.setIspreview(2);
            materialin.setOrderWms(code);
            materialin.setTool("AGV");
            materialin.setIsrk(0);
            if (materialOutService.save(materialin))
                return "SAVE_SUCCESS";
        }
        return "未找到对应库房！";
    }

    public String crkkc(Integer type, String code, List<StLostocktotals> lulist) {
        for (StLostocktotals map : lulist) {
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

