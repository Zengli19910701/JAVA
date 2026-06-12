package com.example.demo.purchase.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.purchase.model.PurchaseInstorageModel;
import com.example.demo.purchase.model.PurchaseModel;
import com.example.demo.technology.entity.BOM;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PurchaseListMapper extends BaseMapper<BOM> {
    List<PurchaseModel> queryPurchaseTreeList(String versionId);


    List<PurchaseInstorageModel> queryStInstorage(String orderNo);
}
