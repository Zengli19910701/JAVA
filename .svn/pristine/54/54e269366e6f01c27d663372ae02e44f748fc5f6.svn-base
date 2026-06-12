package com.example.demo.production.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.IBaseService;
//import com.example.demo.storage.entity.InStorageDetail;
//import com.example.demo.storage.model.InStorageDetailListModel;
//import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.production.entity.ManufOrderDetails;
import com.example.demo.production.model.ManufOrderDetailsModel;
import com.example.demo.production.model.ManufOrderDetailsListModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface ManufOrderDetailsService extends IBaseService<ManufOrderDetails> {
    //  列出所有的入库信息 （入库明细）
    List<ManufOrderDetailsListModel> queryManufOrderDetailsList(Map<String, Object> map);
    List<ManufOrderDetailsListModel> queryManufOrderByIds(Map<String,Object> map);
    int totalManufOrderDetails(Map<String, Object> map);
    ManufOrderDetailsModel GetManufOrderDetails(String id);
    int insertMatterInfo(List<Map<String, Object>> queryMatterInfo);
    int deleteMatterInfo(Map<String,Object> map);
    int getcompletestat(Map<String, Object> Detail);
    int updateTempStocks(Map<String,Object> Detail);
    int updateMesOrder(List<Map<String,Object>> updateMesOrder);
    int insertMesOrder();
    @DS("slave1")
    List<Map<String, Object>> GetMoallocateDetail(Map<String, Object> map);
    @DS("slave1")
    List<Map<String, Object>> getcompletenum(Map<String, Object> id);
    @DS("slave1")
    List<Map<String, Object>>  queryMatterInfo(Map<String,Object> map);
    @DS("slave1")
    List<Map<String,Object>> getOrderFormErp(Map<String,Object> map);


//    Map<String, Object> GetMoallocateDetail(Map<String, Object> map);
}