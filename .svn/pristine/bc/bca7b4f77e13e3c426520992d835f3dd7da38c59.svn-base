package com.example.demo.production.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
//import com.example.demo.storage.entity.InStorageDetail;
//import com.example.demo.storage.mapper.InStorageDetailMapper;
//import com.example.demo.storage.model.InStorageDetailListModel;
//import com.example.demo.storage.model.InStorageDetailModel;
//import com.example.demo.storage.service.InStorageDetailService;
import com.example.demo.production.entity.ManufOrderDetails;
import com.example.demo.production.mapper.ManufOrderDetailsMapper;
import com.example.demo.production.model.ManufOrderDetailsModel;
import com.example.demo.production.model.ManufOrderDetailsListModel;
import com.example.demo.production.service.ManufOrderDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ManufOrderDetailsServiceImpl extends BaseServiceImpl<ManufOrderDetailsMapper, ManufOrderDetails> implements ManufOrderDetailsService {
    public List<ManufOrderDetailsListModel> queryManufOrderDetailsList(Map<String, Object> map) {
        return baseMapper.queryManufOrderDetailsList(map);
    }

    public List<ManufOrderDetailsListModel> queryManufOrderByIds(Map<String, Object> map) {
        return baseMapper.queryManufOrderByIds(map);
    }

    public int totalManufOrderDetails(Map<String, Object> map) {
        return baseMapper.totalManufOrderDetails(map);
    }
    public int insertMatterInfo(List<Map<String, Object>> queryMatterInfo){
        return baseMapper.insertMatterInfo(queryMatterInfo);
    }
    public int deleteMatterInfo(Map<String,Object> map){
        return baseMapper.deleteMatterInfo(map);
    }

    public ManufOrderDetailsModel GetManufOrderDetails(String id){
        return baseMapper.GetManufOrderDetails(id);
    }

    public int getcompletestat(Map<String, Object> Detail){
        return baseMapper.getcompletestat(Detail);
    }
    public int updateTempStocks(Map<String, Object> Detail){
        return baseMapper.updateTempStocks(Detail);
    }

    public int updateMesOrder(List<Map<String,Object>> updateMesOrder){
        return baseMapper.updateMesOrder(updateMesOrder);
    };

    public int insertMesOrder(){
        return baseMapper.insertMesOrder();
    };
    @DS("slave1")
    public List<Map<String, Object>> GetMoallocateDetail(Map<String, Object> map){
        return baseMapper.GetMoallocateDetail(map);
    }
    @DS("slave1")
    public List<Map<String, Object>> getcompletenum(Map<String, Object> map){
        return baseMapper.getcompletenum(map);
    };

    @DS("slave1")
    public List<Map<String, Object>> queryMatterInfo(Map<String, Object> map){
        return baseMapper.queryMatterInfo(map);
    }
    @DS("slave1")
    public List<Map<String, Object>> getOrderFormErp(Map<String, Object> map){
        return baseMapper.getOrderFormErp(map);
    }
}