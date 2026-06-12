package com.example.demo.webservice.icxf.icxfimpl;

import cn.hutool.json.JSONConverter;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.interfaces.service.IFile;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.service.*;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.ANDONService;
import com.example.demo.webservice.icxf.WMSService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.Date;
import java.util.List;
import java.util.Map;

@WebService
@Service
@AutoPublishWS(publishPath = "GetWMSInfos")
@Slf4j
public class WMSServiceImpl implements WMSService {

    //库存明细 materialIn
    @Autowired
    private materialOutService materialoutservice;
    //物料条码 MaterialQCode
    @Autowired
    private MaterialQCodeService materialQCodeService;
    @Autowired
    private IUser iUser;
    @Autowired
    public ISecurity iSecurity;
    //总库存 StStocktotals
    @Autowired
    private StStocktotalsService stStocktotalsService;
    //库位库存 StLostocktotals
    @Autowired
    private StLostocktotalsService stLostocktotalsService;
    @Autowired
    private AGVCallingService agvCallingService;
    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    @Override
    public String ToMesRk(@WebParam(name = "XMLMsg", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String XMLMsg) {
        String rus = "";
        String nowdate = materialoutservice.getnow();
        getInterface gf = new getInterface();
        gf.setCreatedate(new Date());
        gf.setTitle("WMS反馈接口调用");
        if (XMLMsg == "" || XMLMsg == null) {
            //log.info("WMS[error],接口被调用，但没有提供返回值," + nowdate);
            rus = errorXML("1", "error: no call back value.");
            gf.setText(rus);
            gf.setNote("失败");
            getInterfaceService.save(gf);
        }
        try {
            gf.setTitle("WMS反馈接口获取数据结果");
            gf.setText(XMLMsg);
            gf.setNote("成功");
            getInterfaceService.save(gf);
            JSONObject js_infos = JSONObject.parseObject(XMLMsg);
            String type = "", code = "", stockBarcode = "", data = "";
            if (js_infos.size() > 0) {
                type = js_infos.getString("TYPE");
                code = js_infos.getString("CODE");
                stockBarcode = js_infos.getString("STOCK_BARCODE");
                data = js_infos.getString("DATA");
                List<Map<String, Object>> js_data = (List<Map<String, Object>>) JSON.parse(data);
                if (js_data.size() > 0) {
                    for (int n = 0; n < js_data.size(); n++) {
                        String goodsCode = js_data.get(n).getOrDefault("GOODS_CODE", "").toString();
                        String goodsName = js_data.get(n).getOrDefault("GOODS_NAME", "").toString();
                        //String quantity = js_data.get(n).getOrDefault("QUANTITY", "").toString();
                        materialIn material = materialoutservice.getOne(new QueryWrapper<materialIn>().eq("ERP_CODE", goodsCode).eq("ORDER_WMS", code).eq("ISRK", 0));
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
                            stockBarcode = material.getTp();
                            if (code != null && type.equals("1")) { //入库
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
                                StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", goodsCode).eq("tp", stockBarcode).eq("PS_NAME", psname).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("AR_CODICE", arcodice).eq("CO_CODICE", cocodice).eq("OL_CODICE", olcodice));
                                if (kwkc == null) {
                                    MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("ERP_CODE", goodsCode));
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
                                    lostocktotals.setMName(goodsName);
                                    lostocktotals.setOlCodice(olcodice);
                                    lostocktotals.setErpCode(goodsCode);
                                    lostocktotals.setJldw(jldw);
                                    lostocktotals.setTp(stockBarcode);
                                    stLostocktotalsService.save(lostocktotals);
                                } else {
                                    kwkc.setQty(kwkc.getQty() + qty);
                                    kwkc.setLasttime(new Date());
                                    stLostocktotalsService.updateById(kwkc);
                                }
                                StAgvcalled agvcalled = agvCallingService.getOne(new QueryWrapper<StAgvcalled>().eq("CODE", code).eq("STOCK_BARCODE", stockBarcode).eq("GOODS_CODE", goodsCode).eq("STATUS", 1).eq("TYPE", type).eq("QUANTITY", qty));
                                if (agvcalled != null) {
                                    agvcalled.setStatus(2);
                                    agvCallingService.updateById(agvcalled);
                                }
                            }
                            if (code != null && type.equals("3")) { //出库
                                StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("AR_CODICE", arcodice).eq("WH_ID", whid).eq("DEPARTMENT", department));
                                if (zkc == null)
                                    throw new Exception("WMS[error],接口被调用，但无总库存");
                                if (zkc.getQty() < qty)
                                    throw new Exception("WMS[error],接口被调用，但总库存不足");
                                StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", goodsCode).eq("tp", stockBarcode).eq("PS_NAME", psname).eq("DEPARTMENT", department).eq("WH_ID", whid).eq("AR_CODICE", arcodice).eq("CO_CODICE", cocodice).eq("OL_CODICE", olcodice));
                                if (kwkc == null)
                                    throw new Exception("WMS[error],接口被调用，但无库位库存");
                                if (kwkc.getQty() < qty)
                                    throw new Exception("WMS[error],接口被调用，但库位库存不足");
                                zkc.setQty(zkc.getQty() - qty);
                                zkc.setLastDate(new Date());
                                stStocktotalsService.updateById(zkc);
                                kwkc.setQty(kwkc.getQty() - qty);
                                kwkc.setLasttime(new Date());
                                stLostocktotalsService.updateById(kwkc);
                            }
                            material.setIsrk(1);
                            material.setIspreview(2);
                            materialoutservice.updateById(material);
                        }
                    }
                }
            } else {
                throw new Exception("WMS[error],接口被调用，但返回值为空");
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            //e.printStackTrace();
            //log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
            gf.setText(rus);
            gf.setNote("失败");
            getInterfaceService.save(gf);
            return rus;
        }
        gf.setText(rus);
        gf.setNote("成功");
        getInterfaceService.save(gf);
        return rus;
    }

    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
    }
}

