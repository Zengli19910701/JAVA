package com.example.demo.purchase.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.purchase.model.PurchaseInstorageModel;
import com.example.demo.purchase.model.PurchaseModel;
import com.example.demo.purchase.service.PurchaseListService;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/purchase")
public class PurchaseListController extends BaseController {
    @Autowired
    private BOMService bomService;
    @Autowired
    private PurchaseListService purchaseListService;

    /**
     * 返回BOM
     * @param params
     * @return
     */
    //    @AceAuth("获取BOM")
    @RequestMapping(value = "queryPurchaseTreeList",method = RequestMethod.GET)
    public R queryPurchaseTreeList(@RequestParam Map<String, Object> params) {
        String versionId = params.get("versionId").toString();
        String orderNo = params.get("orderNo").toString();
        List<PurchaseModel> List1 = purchaseListService.queryPurchaseTreeList(versionId);
        List<PurchaseInstorageModel> List2 = purchaseListService.queryStInstorage(orderNo);
        if(List2.size() == 0){
            for(int i=0;i<List1.size();i++){
                List1.get(i).setOrderNo(orderNo);
                List1.get(i).setPurchaseState("0");
            }
        }else{
            for(int i=0;i<List1.size();i++){
                String orderNo1 = orderNo;
                String inventoryId1 = List1.get(i).getInventoryId();
                for(int j=0;j<List2.size();j++){
                    String orderNo2 = List2.get(j).getOrderNo();
                    String inventoryId2 = List2.get(j).getInventoryId();
                    String instorageCategory2 = List2.get(j).getInStorageCategory();
                    if(orderNo1.equals(orderNo2) && inventoryId1.equals(inventoryId2) && instorageCategory2.equals("采购入库")){
                        List1.get(i).setOrderNo(orderNo);
                        List1.get(i).setPurchaseState("1");
                    }else{
                        List1.get(i).setOrderNo(orderNo);
                        List1.get(i).setPurchaseState("0");
                    }
                }
            }
        }
//        System.out.println("123456"+List1);
//        System.out.println("111dddd"+List1.size());

        return R.ok().put("list", List1);
    }




}