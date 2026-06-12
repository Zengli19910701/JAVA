package com.example.demo.station.controller;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.service.BasMDMService;
import com.example.demo.station.model.FitterDispatchModel;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.service.IFitterDispatchService;
import com.example.demo.storage.service.ImaterialInService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/FitterDispatch")
@Slf4j

public class FitterDispatchController extends BaseController {

    @Autowired
    private IFitterDispatchService fitterDispatchService;
    @Autowired
    private ImaterialInService materialInService;

    //分页查询任务
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        FSearchModel fsearchModel = JSONObject.parseObject(searchModel1, FSearchModel.class);
        Page<FitterDispatchModel> page = new Page<>(current, size);
        IPage<FitterDispatchModel> pageList = fitterDispatchService.getAllInfoList(page, fsearchModel);

        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "allInfo", method = RequestMethod.GET)
    public R allInfo(@RequestParam(value = "laId") String laId) {
        Map<String, Object> info = fitterDispatchService.getOneInfo(laId);
        String codescom = info.get("CO_DESCOM").toString();
        String rccodice = info.get("RC_CODICE").toString();
        String olcodice = info.get("OL_CODICE").toString();
        String arcodice = info.get("AR_CODICE").toString();
        String ardesart = info.get("AR_DESART").toString();
        String lacodseq = info.get("LA_CODSEQ").toString();
        String opdesope = info.get("OP_DESOPE").toString();
        String laqntprv = info.get("LA_QNTPRV").toString();
        String cpratime = info.get("CP_RA_TIME").toString();
        String ladtinprv = info.get("LA_DTINPRV").toString();
        String ladtfiprv = info.get("LA_DTFIPRV").toString();
        //钳工
        List<String> employee = fitterDispatchService.getEmployee();
        Object[] arrayEmployee = employee.toArray();

        Map<String, Object> map = new HashMap<>();
        map.put("arrayEmployee", arrayEmployee);
        map.put("coDescom", codescom);
        map.put("rcCodice", rccodice);
        map.put("olCodice", olcodice);
        map.put("arCodice", arcodice);
        map.put("arDesart", ardesart);
        map.put("laCodseq", lacodseq);
        map.put("opDesope", opdesope);
        map.put("laQntprv", laqntprv);
        map.put("cpRaTime", cpratime);
        map.put("laDtinprv", ladtinprv);
        map.put("laDtfiprv", ladtfiprv);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "save", method = RequestMethod.GET)
    public R save(@RequestParam(value = "laId") String laId,
                  @RequestParam(value = "userId") String userId,
                  @RequestParam(value = "man") String ManCode) {
        String maCodiceLS = "mes" + laId;
        //Date date = new Date();
        String date = materialInService.getnow();
        List<String> manName = (List<String>) JSON.parse(ManCode);
        if (!manName.isEmpty()) {
            for (String manname : manName) {
                String manId = fitterDispatchService.getEmployeeID(manname);
                //获得员工ID
                // String diMatrico = fitterDispatchService.getDiMatrico(manId);
                int countE = fitterDispatchService.getManInEquipmentBound(maCodiceLS, manId);
                if (countE == 0) {
                    fitterDispatchService.insManInEquipmentBound(maCodiceLS, manId, userId, date, manname);
                }
                int countC = fitterDispatchService.getManInCDFM(maCodiceLS);
                if (countC == 0) {
                    fitterDispatchService.insManInCDFM(maCodiceLS);
                }
                int countF = fitterDispatchService.getManInFMacchine(maCodiceLS);
                if (countF == 0) {
                    fitterDispatchService.insManInFMacchine(maCodiceLS);
                }
                int countEQ = fitterDispatchService.getManInEquipmentBoundQian(maCodiceLS, manId);
                if (countEQ == 0) {
                    fitterDispatchService.insManInEquipmentBoundQian(maCodiceLS, manId, userId, date, laId);
                }
            }
            fitterDispatchService.updateLavori(maCodiceLS, laId);
        } else {
            return R.error().put("msg", "人员插入失败！");
        }
        return R.ok().put("msg", "分派成功！");
    }
}
