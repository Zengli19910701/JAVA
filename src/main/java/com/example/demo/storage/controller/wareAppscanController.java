package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.service.BasKniftoolsService;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.wareAppscanModel;
import com.example.demo.storage.service.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/wareAppscan")
@Slf4j
public class wareAppscanController extends BaseController {

    @Autowired
    private intelligenceWareoutService intelligenceWareoutService;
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
    private wareAppscanService wareAppscanService;
    @Autowired
    private BasKniftoolsService basKniftoolsService;
    @Autowired
    private ManuProcessService manuProcessService;

    @RequestMapping(value = "getPre", method = RequestMethod.GET)
    public R getPre(@RequestParam(value = "userId") String userId) {
        //userId = "16791";//测试用
        List<wareAppscanModel> pageList = wareAppscanService.getList(userId);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "readCode", method = RequestMethod.GET)
    public R readCode(@RequestParam(value = "readCode") String readCode,
                      @RequestParam(value = "userId") String userId) {
        //userId = "16791";//测试用
        Integer count = 0;
        try {
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(readCode);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            //获取完整信息
            //库房编码
            String whid = rootElment.element("KF").getTextTrim();
            Element tsList = rootElment.element("TS");
            Iterator tkitem = tsList.elementIterator("TK");
            while (tkitem.hasNext()) {
                Element element = (Element) tkitem.next();
                String d = userId; //创建人
                String p = element.element("P").getTextTrim(); //接收人
                String r = element.element("R").getTextTrim();
                String s = element.element("S").getTextTrim(); //0：入库，1：出库，2：借用，3：领用，4：归还
                Date t = new Date();
                String w = element.element("W").getTextTrim(); //库位编码
                Element esList = element.element("ES");
                Iterator eitem = esList.elementIterator("E");
                while (eitem.hasNext()) {
                    Element element1 = (Element) eitem.next();
                    String m = element1.element("M").getTextTrim(); //物料条码
                    //String z = element1.element("Z").getTextTrim(); //组件条码
                    String q = element1.element("Q").getTextTrim(); //数量
                    //String l = element1.element("L").getTextTrim(); //批次
                    StappStoremanage storemanage = new StappStoremanage();
                    storemanage.setCreatedate(t);
                    storemanage.setCreateuser(d);
                    storemanage.setFsuser(p);
                    storemanage.setPsname(w);
                    storemanage.setType(Integer.parseInt(s));
                    storemanage.setWhid(whid);
                    storemanage.setErpcode(m);
                    //storemanage.setZjcode(z);
                    storemanage.setQty(Float.valueOf(q));
                    //storemanage.setOlcodice(l);
                    storemanage.setStatus(0);
                    if (!wareAppscanService.save(storemanage))
                        return R.error("有数据读取失败！");
                    count++;
                }
            }
        } catch (DocumentException e) {
            e.printStackTrace();
            return R.error(e.getMessage());
        }
        return R.ok(count + "条数据读取成功");
    }

    @RequestMapping(value = "getpsname", method = RequestMethod.GET)
    public R getpsname(@RequestParam(value = "whName") String whName,
                       @RequestParam(value = "userId") String userId) {
        //OrgDepartmentDO dept = securityUtils.getDept();
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        List<Map<String, Object>> pslist = wareAppscanService.getpsname(whName, department);
        Map<String, Object> map = new HashMap<>();
        map.put("pslist", pslist);
        return R.ok().put("map", map);
    }

    // @AceAuth("获取单个")
    @RequestMapping(value = "getOne", method = RequestMethod.GET)
    public R getOne(@RequestParam(value = "id") String id) {
        wareAppscanModel storemanage = wareAppscanService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        map.put("storemanage", storemanage);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "dataFormSubmit", method = RequestMethod.GET)
    public R dataFormSubmit(@RequestParam(value = "psname") String psname, @RequestParam(value = "id") String id,
                            @RequestParam(value = "erpcode") String erpcode, @RequestParam(value = "qty") String qty) {
        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", erpcode));
        if (materialQCode == null)
            return R.error("找不到该物料！");
        StappStoremanage storemanage = wareAppscanService.getOne(new QueryWrapper<StappStoremanage>().eq("aid", id));
        storemanage.setPsname(psname);
        storemanage.setErpcode(erpcode);
        storemanage.setQty(Float.valueOf(qty));
        if (wareAppscanService.updateById(storemanage)) {
            return R.ok("修改成功！");
        }
        return R.error("修改失败！");


    }

    @RequestMapping(value = "dealWare", method = RequestMethod.GET)
    public R dealWare(@RequestParam(value = "dataList") String dataList,
                      @RequestParam(value = "userId") String userId) {
        //userId = "16791";//测试用
        int count = 0;
        //OrgDepartmentDO dept = securityUtils.getDept();
        String PARENTID = imaterialInService.selectDepartNo1(userId);
        String department = imaterialInService.selectDepartNo(PARENTID);
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(dataList);
        for (Map<String, Object> map : parse) {
            String id = map.get("aid").toString();
            String erpcode = map.get("erpcode").toString();
            String wsatatus = "", dgjstatus = "0", codetype = "", olcodice = "";
            MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", erpcode));
            if (materialQCode == null)
                return R.error("找不到条码为" + erpcode + "的物料！");
            olcodice = materialQCode.getOlCodice();
            if (olcodice == null)
                olcodice = "无";
            if (olcodice.equals(""))
                olcodice = "无";
            String qty = map.get("qty").toString();
            String whid = map.get("whid").toString();
            String type = map.get("type").toString();
            String psname = map.get("psname").toString();
            Float qtyz = Float.valueOf("0");
            StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("AR_CODICE", materialQCode.getMNum()).eq("WH_ID", whid).eq("DEPARTMENT", department));
            if (zkc != null)
                qtyz = zkc.getQty();
            StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", erpcode).eq("PS_NAME", psname).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("AR_CODICE", materialQCode.getMNum()).eq("CO_CODICE", materialQCode.getCoCodice()).eq("OL_CODICE", olcodice));
            if (type.equals("0")) {
                wsatatus = "1";
                codetype = "RK";
                //判断库位数量、批次是否超出
                Map<String, Object> ktype = imaterialInService.selectktype(psname);
                Float kType = Float.valueOf(ktype.getOrDefault("K_TYPE", "1").toString());
                Float maxQty = Float.valueOf(ktype.getOrDefault("MAX_QTY", "0").toString());
                if (kType == 0)
                    maxQty = Float.valueOf("2");
                if ((Float.valueOf(qty) + qtyz) > maxQty)
                    return R.error("超出库位最大存放数量/批次：" + maxQty + "！");
                if (zkc == null) {
                    StStocktotals stocktotals = new StStocktotals();
                    stocktotals.setWhId(whid);
                    stocktotals.setArCodice(materialQCode.getMNum());
                    stocktotals.setQty(Float.valueOf(qty));
                    stocktotals.setCreateDate(new Date());
                    stocktotals.setLastDate(new Date());
                    stocktotals.setDepartment(department);
                    stStocktotalsService.save(stocktotals);
                } else {
                    zkc.setQty(zkc.getQty() + Float.valueOf(qty));
                    zkc.setLastDate(new Date());
                    stStocktotalsService.updateById(zkc);
                }
                if (kwkc == null) {
                    StLostocktotals lostocktotals = new StLostocktotals();
                    lostocktotals.setWhId(whid);
                    lostocktotals.setPsName(psname);
                    lostocktotals.setArCodice(materialQCode.getMNum());
                    lostocktotals.setQty(Float.valueOf(qty));
                    lostocktotals.setCoCodice(materialQCode.getCoCodice());
                    lostocktotals.setCreatetime(new Date());
                    lostocktotals.setLasttime(new Date());
                    lostocktotals.setDepartment(department);
                    lostocktotals.setMNo(materialQCode.getArCodice());
                    lostocktotals.setMName(materialQCode.getMName());
                    lostocktotals.setOlCodice(olcodice);
                    lostocktotals.setErpCode(erpcode);
                    lostocktotals.setJldw(materialQCode.getJldw());
                    stLostocktotalsService.save(lostocktotals);
                } else {
                    kwkc.setQty(kwkc.getQty() + Float.valueOf(qty));
                    kwkc.setLasttime(new Date());
                    stLostocktotalsService.updateById(kwkc);
                }
            } else if (type.equals("1")) {
                if (zkc == null)
                    return R.error("条码为" + erpcode + "的物料总库存不足！");
                if (zkc.getQty() < Float.valueOf(qty))
                    return R.error("条码为" + erpcode + "的物料总库存不足！");
                if (kwkc == null)
                    return R.error("条码为" + erpcode + "的物料库位库存不足！");
                if (kwkc.getQty() < Float.valueOf(qty))
                    return R.error("条码为" + erpcode + "的物料库位库存不足！");
                else {
                    wsatatus = "2";
                    codetype = "CK";
                    zkc.setQty(zkc.getQty() - Float.valueOf(qty));
                    zkc.setLastDate(new Date());
                    stStocktotalsService.updateById(zkc);
                    kwkc.setQty(kwkc.getQty() - Float.valueOf(qty));
                    kwkc.setLasttime(new Date());
                    stLostocktotalsService.updateById(kwkc);
                }
            } else
                return R.error("刀工具库位，不可在此界面操作！");
            if (psname.equals("00300-1602-B-LK-01") || psname.equals("00300-1602-B-LK-04") || psname.equals("00300-1602-D-LK-02") || psname.equals("00300-1602-D-LK-05") || psname.equals("00300-1602-C-LK-03") || psname.equals("00300-1602-C-LK-06"))
                return R.error("库位" + psname + "为智能立体库，不可在此界面操作！");
            String temp1 = psname.split("-")[0];//00300
            String temp2 = psname.split("-")[1];//1602
            String temp4 = psname.split("-")[3];//GJ
            if (temp1.equals("00300") && temp2.equals("1602") && temp4.equals("GJ")) {
                String temp5 = psname.split("-")[4];//01
                String temp6 = psname.split("-")[5];//xx
                String temp7 = psname.split("-")[6];//xx
                if (temp1.equals("00300") && temp2.equals("1602") && temp4.equals("GJ") && temp5.equals("01") && temp6.length() + temp7.length() == 4)
                    return R.error("智能工具库位，不可在此界面操作！");
            }
            materialIn materialin = new materialIn();
            materialin.setArCodice(materialQCode.getMNum());
            materialin.setFsUser(userId);
            materialin.setCreateDate(new Date());
            materialin.setQty(Float.valueOf(qty));
            materialin.setCreateUser(userId);
            materialin.setWsStatus(Integer.parseInt(wsatatus));
            materialin.setWhId(whid);
            materialin.setPsName(psname);
            materialin.setErpCode(erpcode);
            materialin.setCoCodice(materialQCode.getCoCodice());
            materialin.setProjectnumber(materialQCode.getArCodice());
            materialin.setDepartment(department);
            materialin.setOlCodice(olcodice);
            materialin.setDgjOutStatus(0);
            materialin.setIsTemporaryStatus(0);
            materialin.setIsvalue(1);
            materialin.setOrderWms(getOrderWms(codetype));
            materialin.setIspreview(2);
            if (imaterialInService.save(materialin)) {
                count++;
                wareAppscanService.removeById(id);
            }
        }
        return R.ok(count + "条数据操作成功！");
    }

    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<StappStoremanage> wrapper = new QueryWrapper<>();
        wrapper.in("aid", idList);
        wareAppscanService.remove(wrapper);
        if (wareAppscanService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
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

}

