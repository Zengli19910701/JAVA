package com.example.demo.purchase.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.purchase.model.PurchaseInstorageModel;
import com.example.demo.purchase.model.PurchaseModel;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.model.BOMModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface PurchaseListService extends IBaseService<BOM> {


    //  产品的BOM树 数据
    List<PurchaseModel> queryPurchaseTreeList(String versionId);


    List<PurchaseInstorageModel> queryStInstorage(String orderNo);

}