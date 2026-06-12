package com.example.demo.webservice.icxf.icxfimpl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.service.BasProjectService;
import com.example.demo.storage.entity.*;
import com.example.demo.storage.service.*;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.LKANDONService;
import com.sun.org.apache.bcel.internal.generic.I2F;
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
@AutoPublishWS(publishPath = "GetLKAndonInfos")
@Slf4j
public class LKANDONServiceImpl implements LKANDONService {

    //库存明细 materialIn
    @Autowired
    private materialOutService materialoutservice;
    @Autowired
    private SecurityUtils securityUtils;
    @Autowired
    public ISecurity iSecurity;
    //总库存 StStocktotals
    @Autowired
    private StStocktotalsService stStocktotalsService;
    //库位库存 StLostocktotals
    @Autowired
    private StLostocktotalsService stLostocktotalsService;
    @Autowired
    private LikuOpenlampService likuOpenlampService;
    @Autowired
    private BasProjectService basProjectService;
    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    @Override
    public String taskFinished(@WebParam(name = "jsonStr", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String jsonStr) {
        String rus = "";
        String nowdate = materialoutservice.getnow();
        if (jsonStr == "" || jsonStr == null) {
            //log.info("立库安灯接口被调用，但没有提供返回值," + nowdate);
            rus = errorXML("1", "error: no call back value.");
            savelog("液货立库安灯接口调用",rus,"失败");
        }
        try {
            savelog("液货立库安灯接口获取数据结果",jsonStr,"成功");
            // log.info("立库任务完成结果", jsonStr);
            JSONObject js_infos = JSONObject.parseObject(jsonStr);
            String laid = js_infos.getString("la_id");
            String kwid = js_infos.getString("kw_id");
            String status = js_infos.getString("status");
            if (status.equals("1")) {
                rus = errorXML("status:", "状态成功");
                LikuOpenlamp openlamp = likuOpenlampService.getOne(new QueryWrapper<LikuOpenlamp>().eq("KW_ID", kwid).eq("LA_ID", laid));
                if (openlamp == null)
                    throw new Exception("立库接口被调用，但立库安灯表中找不到该数据!");
                String PARENTID = materialoutservice.selectDepartNo1(openlamp.getKuguanyuan());
                String department = materialoutservice.selectDepartNo(PARENTID);
                BasProject project = basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NAME", openlamp.getCoCodice()));
                if (project == null)
                    throw new Exception("立库接口被调用，但找不到该工号!");
                String cocodice = project.getProjectNo();
                StStocktotals zkc = stStocktotalsService.getOne(new QueryWrapper<StStocktotals>().eq("AR_CODICE", openlamp.getArCodice()).eq("WH_ID", "6").eq("DEPARTMENT", department));
                StLostocktotals kwkc = stLostocktotalsService.getOne(new QueryWrapper<StLostocktotals>().eq("ERP_CODE", openlamp.getErpCode()).eq("PS_NAME", openlamp.getPsName()).eq("DEPARTMENT", department).eq("WH_ID", "6").eq("AR_CODICE", openlamp.getArCodice()).eq("CO_CODICE", cocodice).eq("OL_CODICE", openlamp.getOlCodice()));
                if (zkc == null)
                    throw new Exception("立库接口被调用，但物料总库存不足!");
                if (zkc.getQty() < openlamp.getQty())
                    throw new Exception("立库接口被调用，但物料总库存不足!");
                if (kwkc == null)
                    throw new Exception("立库接口被调用，但物料总库存不足!");
                if (kwkc.getQty() < openlamp.getQty())
                    throw new Exception("立库接口被调用，但物料总库存不足!");
                materialIn materialin = new materialIn();
                materialin.setArCodice(openlamp.getArCodice());
                materialin.setFsUser(openlamp.getLingliaoren());
                materialin.setCreateDate(new Date());
                materialin.setQty(openlamp.getQty());
                materialin.setCreateUser(openlamp.getKuguanyuan());
                materialin.setWsStatus(2);
                materialin.setWhId("6");
                materialin.setPsName(openlamp.getPsName());
                materialin.setErpCode(openlamp.getErpCode());
                materialin.setCoCodice(openlamp.getCoCodice());
                materialin.setDepartment(department);
                materialin.setOlCodice(openlamp.getOlCodice());
                materialin.setDgjOutStatus(0);
                materialin.setIsTemporaryStatus(0);
                materialin.setIsvalue(1);
                materialin.setOrderWms(openlamp.getCode());
                materialin.setIspreview(2);
                materialoutservice.save(materialin);
                zkc.setQty(zkc.getQty() - openlamp.getQty());
                zkc.setLastDate(new Date());
                stStocktotalsService.updateById(zkc);
                kwkc.setQty(kwkc.getQty() - openlamp.getQty());
                kwkc.setLasttime(new Date());
                stLostocktotalsService.updateById(kwkc);
            }
            rus = errorXML("status:", "立库安灯传输成功");
        } catch (Exception e) {
            //log.error(e.getMessage());
            rus = errorXML("status:", e.getMessage());
            savelog("液货立库安灯接口调用",rus,"失败");
            return rus;
        }
        savelog("液货立库安灯接口调用",rus,"成功");
        //  log.info("立库任务完成结果", rus);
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

