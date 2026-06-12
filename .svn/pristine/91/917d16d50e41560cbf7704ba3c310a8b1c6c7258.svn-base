package com.example.demo.station.controller;


import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.station.entity.WsProRep;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import com.example.demo.station.service.IhourFillService;
import com.example.demo.station.service.WsProRepService;
import com.example.demo.storage.service.materialOutService;
import lombok.extern.slf4j.Slf4j;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/hourFill")
@Slf4j

public class hourFillController extends BaseController {

    @Autowired
    private IhourFillService hourFillService;
    @Autowired
    private WsProRepService wsProRepService;
    @Autowired
    private materialOutService materialoutservice;

    //分页查询任务
    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1,
                            @RequestParam(value = "userName", defaultValue = "") String userName) {
        FSearchModel fsearchModel = JSONObject.parseObject(searchModel1, FSearchModel.class);
        fsearchModel.setUser(userName);
        String PARENTID = materialoutservice.selectDepartNo1(userName);
        String department = materialoutservice.selectDepartNo(PARENTID);
        fsearchModel.setDepart(department);
        List<hourQueryModel> allInfoList = hourFillService.getAllInfoList(fsearchModel);
        //下拉框报工人
        for (hourQueryModel hModel : allInfoList) {
            String maCodice = hModel.getMaCodice();
            List<Map<String, Object>> maCodicemap = hourFillService.seluser(maCodice);
            Object[] objects = maCodicemap.toArray();
            hModel.setMaCodicemap(objects);
        }
        Map<String, Object> map = new HashMap<>();
        map.put("allInfoList", allInfoList);
        return R.ok().put("map", map);
    }

    @GetMapping(value = "/sendHour")
    public R sendHour(@RequestParam(value = "userName", defaultValue = "") String userName,
                      @RequestParam(value = "paramss", defaultValue = "") String paramss) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        int n = 0;
        for (Map<String, Object> map : parse) {
            String laId = map.get("laId").toString();
            String bubaogh = map.get("bubaogh").toString();
            int laQntprv = (int) map.get("laQntprv");
            String dinomina = map.getOrDefault("bbr", "").toString();
            if (dinomina == null)
                return R.error(n + "条数据发送补报成功。" + "派工单号为：" + laId + "的任务未选择补报人员，发送补报失败！");
            if (dinomina.equals(""))
                return R.error(n + "条数据发送补报成功。" + "派工单号为：" + laId + "的任务未选择补报人员，发送补报失败！");
            WsProRep wsProRep = new WsProRep();
            String id = UUID.randomUUID().toString().replace("-", "");
            wsProRep.setId(id);
            wsProRep.setLaId(laId);
            wsProRep.setQty(laQntprv);
            wsProRep.setFbTime(Double.valueOf(bubaogh));
            wsProRep.setFbMan(dinomina);
            wsProRep.setFbDate(new Date());
            wsProRep.setCreater(userName);
            wsProRep.setZyFlag("0");
            wsProRep.setBber(userName);
            wsProRep.setLaqty(laQntprv);
            wsProRep.setIsky(0);
            if (wsProRepService.save(wsProRep))
                n++;
        }
        if (n > 0)
            return R.ok(n + "条数据发送补报成功！");
        return R.error(n + "条数据发送补报失败！");
    }

}
