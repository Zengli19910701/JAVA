package com.example.demo.webservice.icxf.icxfimpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.abnormal.entity.AbnManagement;
import com.example.demo.abnormal.service.AbnManagementService;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.service.*;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.EANDONService;
import com.example.demo.webservice.icxf.WMSService;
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
@AutoPublishWS(publishPath = "GetErrorAndonInfos")
@Slf4j
public class EANDONServiceImpl implements EANDONService {

    //库存明细 materialIn
    @Autowired
    private materialOutService materialoutservice;
    //物料条码 MaterialQCode
    @Autowired
    private MaterialQCodeService materialQCodeService;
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
    private AbnManagementService abnManagementService;
    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    @Override
    public String exceptionthing(@WebParam(name = "jsonStr", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String jsonStr) {
        String rus = "";
        String nowdate = materialoutservice.getnow();
        if (jsonStr == "" || jsonStr == null) {
            //log.info("异常安灯获取数据接口被调用，但没有提供返回值," + nowdate);
            rus = errorXML("0", "error: no call back value.");
            savelog("异常安灯接口调用",rus,"失败");
        }
        try {
            savelog("异常安灯接口获取数据结果",jsonStr,"成功");
            //log.info("异常安灯获取数据结果", jsonStr);
            JSONObject js_infos = JSONObject.parseObject(jsonStr);
            String kno = js_infos.getString("kno");
            String sbbm = js_infos.getString("sbbm");
            String status = js_infos.getString("status");
            rus = errorXML("1", "状态成功");
            String type = "";
            if (kno.equals("1"))
                type = "设备异常";
            else if (kno.equals("2"))
                type = "物料异常";
            else if (kno.equals("3"))
                type = "工艺异常";
            else if (kno.equals("4"))
                type = "其它异常";
            List<Object> abnList = abnManagementService.listObjs(new QueryWrapper<AbnManagement>().eq("MA_CODICE", sbbm).eq("A_TYPE", type).in("A_STATUS", "0", "5"));
            if (abnList.size() == 0 && status.equals("1")) {
                Map<String, Object> map = abnManagementService.getmap(sbbm);
                if (map.size() == 0)
                    throw new Exception("找不到设备" + sbbm + "的相关数据!");
                String proname = map.getOrDefault("PRONAME", "").toString();
                String arcodice = map.getOrDefault("ARCODICE", "").toString();
                String ardesart = map.getOrDefault("ARDESART", "").toString();
                String gx = map.getOrDefault("GX", "").toString();
                String paigongren = map.getOrDefault("PAIGONGREN", "").toString();
                AbnManagement abnManagement = new AbnManagement();
                abnManagement.setAType(type);
                abnManagement.setADepts("796");
                abnManagement.setCreateTime(new Date());
                abnManagement.setAStatus("0");
                abnManagement.setMaCodice(sbbm);
                abnManagement.setADetail(type);
                abnManagement.setDepartment("01600");
                abnManagement.setCodescom(proname);
                abnManagement.setDrawno(arcodice);
                abnManagement.setArdesart(ardesart);
                abnManagement.setGx(gx);
                abnManagement.setPaigongren(paigongren);
                if (!abnManagementService.save(abnManagement))
                    throw new Exception("立库接口被调用，但新增异常失败!");
            }
            List<Object> abnList1 = abnManagementService.listObjs(new QueryWrapper<AbnManagement>().eq("MA_CODICE", sbbm).eq("A_TYPE", type).eq("A_STATUS", "0"));
            if (abnList1.size() > 0 && status.equals("2")) {
                AbnManagement amanagement = abnManagementService.getOne(new QueryWrapper<AbnManagement>().eq("MA_CODICE", sbbm).inSql("ID", "SELECT ID FROM ( SELECT ID FROM UN_EXCEPTIONS WHERE MA_CODICE = '" + sbbm + "' AND A_TYPE = '" + type + "' ORDER BY CREATE_TIME DESC ) WHERE ROWNUM =1"));
                amanagement.setAStatus("5");
                amanagement.setDealTime(new Date());
                if (!abnManagementService.updateById(amanagement))
                    throw new Exception("立库接口被调用，但更新状态为“已接收”失败!");
            }
            List<Object> abnList2 = abnManagementService.listObjs(new QueryWrapper<AbnManagement>().eq("MA_CODICE", sbbm).eq("A_TYPE", type).eq("A_STATUS", "5"));
            if (abnList2.size() > 0 && status.equals("0")) {
                AbnManagement amanagement = abnManagementService.getOne(new QueryWrapper<AbnManagement>().eq("MA_CODICE", sbbm).inSql("ID", "SELECT ID FROM ( SELECT ID FROM UN_EXCEPTIONS WHERE MA_CODICE = '" + sbbm + "' AND A_TYPE = '" + type + "' ORDER BY CREATE_TIME DESC ) WHERE ROWNUM =1"));
                amanagement.setAStatus("8");
                amanagement.setDealTime(new Date());
                if (!abnManagementService.updateById(amanagement))
                    throw new Exception("立库接口被调用，但更新状态为“已处理”失败!");
            }
            // rus = errorXML("1", "传输成功");
        } catch (Exception e) {
            //e.printStackTrace();
            //log.error(e.getMessage());
            rus = errorXML("0", e.getMessage());
            savelog("异常安灯接口调用",rus,"失败");
            return rus;
        }
        savelog("异常安灯接口调用",rus,"成功");
        return rus;
    }

    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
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

