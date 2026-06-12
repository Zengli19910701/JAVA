package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.mmModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.MMaintenanceService;
import com.example.demo.storage.service.materialOutService;
import com.example.demo.storage.service.storageMaintenanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/MMaintenance")
@Slf4j
public class MMaintenanceController extends BaseController {

    @Autowired
    private MMaintenanceService mmaintenanceService;
    @Autowired
    private ImaterialInService materialInService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        mmSerchModel fsearchModel = JSONObject.parseObject(searchModel1, mmSerchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        List<mmModel> InfoList = mmaintenanceService.getList(fsearchModel);
        Integer total = mmaintenanceService.totalList(fsearchModel);

        Map<String, Object> map = new HashMap<>();
        map.put("InfoList", InfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "firstinfo", method = RequestMethod.GET)
    public R firstinfo(@RequestParam(value = "userId") String userId) {
       // userId = "16791"; //测试用
        String now = materialInService.getnow();
        Map<String, Object> map = new HashMap<>();
        map.put("now", now);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "getone", method = RequestMethod.GET)
    public R getone(@RequestParam(value = "userId") String userId,
                    @RequestParam(value = "Id") String Id) {
       // userId = "16791"; //测试用
        List<mmModel> mmModelList = mmaintenanceService.selectone(Id);
        String kid = mmModelList.get(0).getKID();
        String now = materialInService.getnow();
        Map<String, Object> map = new HashMap<>();
        map.put("instance", mmModelList);
        map.put("kid", kid);
        map.put("now", now);
        return R.ok().put("map", map);
    }

    //点击新增刷新条码二维码
    @RequestMapping(value = "getcode", method = RequestMethod.GET)
    public R getcode(@RequestParam(value = "isdgj") String isdgj) {
        String erpcode = geterpcode(isdgj);
        String macodice = getmacodice(isdgj);
        List<Map<String, Object>> codescomlist = mmaintenanceService.getCODESCOM();
        Map<String, Object> map = new HashMap<>();
        map.put("erpcode", erpcode);
        map.put("macodice", macodice);
        return R.ok().put("map", map);
    }

    //工号下拉框
    @RequestMapping(value = "getCODESCOM", method = RequestMethod.GET)
    public R getCODESCOM(@RequestParam(value = "userId") String userId) {
        List<Map<String, Object>> codescomlist = mmaintenanceService.getCODESCOM();

        Map<String, Object> map = new HashMap<>();
        map.put("codescomlist", codescomlist);
        return R.ok().put("map", map);
    }

    //生成条码
    public String geterpcode(String isdgj)
    {
        String type = "GJ";
        if (isdgj.equals("0"))
         type = "XH";
        String nowno = materialInService.getnow2();
        String count = "0001";
        String erpcode = type + nowno + count;
        //判断OrderWms是否从0000开始
        String erpcodeN = mmaintenanceService.selecterpcode(nowno);
        if (erpcodeN != null && erpcodeN.length() != 0) {
            int pc = Integer.parseInt(erpcodeN.substring(erpcodeN.length() - 4)) + 1;
            erpcode = erpcodeN.substring(0, (erpcodeN.length() - Integer.toString(pc).length())) + pc;
            return erpcode;
        }
        return erpcode;
    }

    //生成物料编码
    public String getmacodice(String isdgj)
    {
        String type = "0701",type2= "GJ";
        if (isdgj.equals("0"))
        {
            type2 = "GJ";
            type = "0701";
        }
        String count = "001";
        String nowno = materialInService.getnow2();
        String macodice = type + nowno + count + type2;
        //判断OrderWms是否从0000开始
        String macodiceN = mmaintenanceService.selectmacodice(nowno);
        if (macodiceN != null && macodiceN.length() != 0)
        {
            int num = Integer.parseInt(macodiceN.substring(12, 15));
            if (num == 999)
                return "99999";
            num = num+1;
            macodice = type + nowno + num + type2;
            return macodice;
        }
        return macodice;
    }
}

