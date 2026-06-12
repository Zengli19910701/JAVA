package com.example.demo.outsource.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;

import com.example.demo.outsource.model.OutsourceInstorageModel;
import com.example.demo.outsource.model.OutsourceModel;
import com.example.demo.outsource.service.OutsourceService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/outsource")
public class OutsourceController extends BaseController {
    @Autowired
    private BOMService bomService;
    @Autowired
    private OutsourceService outsourceService;

    /**
     * 返回BOM树
     * @param params
     * @return
     */
    //    @AceAuth("获取BOM")
    @RequestMapping(value = "queryOutsouse",method = RequestMethod.GET)
    public R queryOutsource(@RequestParam Map<String, Object> params) {
        String versionId = params.get("versionId").toString();
        String orderNo = params.get("orderNo").toString();
        List<OutsourceModel> List1 = outsourceService.queryOutsource(versionId);
        List<OutsourceInstorageModel> List2 = outsourceService.queryOutsourceInstorage(orderNo);
        if(List2.size() == 0){
            for(int i=0;i<List1.size();i++){
                List1.get(i).setOrderNo(orderNo);
                List1.get(i).setOutsourceState("0");
            }
        }else {
            for (int i = 0; i < List1.size(); i++) {
                String orderNo1 = orderNo;
                String inventoryId1 = List1.get(i).getInventoryId();
                OutsourceModel outsourceModel = new OutsourceModel();
                for (int j = 0; j < List2.size(); j++) {
                    String orderNo2 = List2.get(j).getOrderNo();
                    String inventoryId2 = List2.get(j).getInventoryId();
                    String instorageCategory2 = List2.get(j).getInStorageCategory();
                    if (orderNo1.equals(orderNo2) && inventoryId1.equals(inventoryId2) && instorageCategory2.equals("生产入库")) {
                        List1.get(i).setOrderNo(orderNo);
                        List1.get(i).setOutsourceState("1");
                    } else {
                        List1.get(i).setOrderNo(orderNo);
                        List1.get(i).setOutsourceState("0");
                    }
                }
            }
        }

        return R.ok().put("list", List1);
    }


}
