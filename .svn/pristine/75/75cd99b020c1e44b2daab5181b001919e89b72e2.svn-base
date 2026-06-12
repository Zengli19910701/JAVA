package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.inventoryQueryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventoryQuery")
@Slf4j
public class inventoryQueryController extends BaseController {

    @Autowired
    private inventoryQueryService inventoryQueryService;
    @Autowired
    private ImaterialInService materialInService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "userId") String userId,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        //userId = "16791"; //测试用
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<materialOutModel> InfoList = inventoryQueryService.getTList(fsearchModel);
        Integer total = inventoryQueryService.totalTList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "detailList", method = RequestMethod.GET)
    public R detailList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                        @RequestParam(value = "size", defaultValue = "10") Integer size,
                        @RequestParam(value = "userId") String userId,
                        @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        // userId = "16791"; //测试用
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<materialOutPreModel> InfoList = inventoryQueryService.getdetailList(fsearchModel);
        Integer total = inventoryQueryService.totaldetailList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "gethslist", method = RequestMethod.GET)
    public R gethslist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                       @RequestParam(value = "size", defaultValue = "10") Integer size,
                       @RequestParam(value = "userId") String userId,
                       @RequestParam(value = "search", defaultValue = "") String search) {
        String PARENTID = materialInService.selectDepartNo1(userId);
        String department = materialInService.selectDepartNo(PARENTID);
        hsSerchModel fsearchModel = JSONObject.parseObject(search, hsSerchModel.class);
        fsearchModel.setDEPARTMENT(department);
        Page<RecoverinfoModel> page = new Page<>(current, size);
        IPage<RecoverinfoModel> pageList = inventoryQueryService.gethslist(page, fsearchModel);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "departData", method = RequestMethod.GET)
    public R departData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> depart = inventoryQueryService.getDepart();

        Map<String, Object> map = new HashMap<>();
        map.put("depart", depart);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getFSUserData", method = RequestMethod.GET)
    public R getFSUserData(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> FSUsernlist = inventoryQueryService.selectFSUsern();

        Map<String, Object> map = new HashMap<>();
        map.put("FSUsernlist", FSUsernlist);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "rescindData", method = RequestMethod.GET)
    public R rescindData(@RequestParam(value = "userId") String userId,
                         @RequestParam(value = "wsId") String wsId,
                         @RequestParam(value = "qty") String qty,
                         @RequestParam(value = "wllb") String wllb,
                         @RequestParam(value = "department") String department,
                         @RequestParam(value = "psName") String psName,
                         @RequestParam(value = "COCODICE") String COCODICE,
                         @RequestParam(value = "erpCode") String erpCode,
                         @RequestParam(value = "ARCODICE") String ARCODICE) {
        //userId = "16791"; //测试用
        int n = 0;
        Map<String, Object> wlist = inventoryQueryService.getwsid(wllb, department, psName, COCODICE, erpCode);
        String wsId1 = wlist.get("WS_ID").toString();
        Integer wsStatus = Integer.parseInt(wlist.get("WS_STATUS").toString());
        String nowdate = inventoryQueryService.getnow();
        if (!wsId1.equals(wsId)) {
            return R.ok().put("msg", "只能对最后一次出入库记录进行撤销！");
        }
        if (wsStatus.equals(1)) {//入库撤销
            n = inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
            if (n == 1) {
                n = n + inventoryQueryService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
                if (n == 2) {
                    n = n + inventoryQueryService.uppreSTOCKINFO(wsId, userId, nowdate);
                    if (n == 3)
                        return R.ok().put("msg", "撤销成功！");
                    else {
                        inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
                        inventoryQueryService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                        return R.ok().put("msg", "撤销失败！");
                    }
                } else {
                    inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
                    return R.ok().put("msg", "更新总库存失败，撤销失败！");
                }
            } else {
                return R.ok().put("msg", "更新库位库存失败，撤销失败！");
            }
        } else { //出库撤销
            n = inventoryQueryService.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
            if (n == 1) {
                n = n + inventoryQueryService.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
                if (n == 2) {
                    n = n + inventoryQueryService.uppreSTOCKINFO(wsId, userId, nowdate);
                    if (n == 3) {
                        return R.ok().put("msg", "撤销成功！");
                    } else {
                        inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
                        inventoryQueryService.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
                        return R.ok().put("msg", "撤销失败！");
                    }
                } else {
                    inventoryQueryService.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
                    return R.ok().put("msg", "更新总库存失败，撤销失败！");
                }
            } else {
                return R.ok().put("msg", "更新库位库存失败，撤销失败！");
            }
        }
    }


}

