package com.example.demo.production.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.example.demo.storage.entity.InStorageDetail;
//import com.example.demo.storage.model.InStorageDetailListModel;
//import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.production.entity.ManufOrderDetails;
import com.example.demo.production.model.ManufOrderDetailsListModel;
import com.example.demo.production.model.ManufOrderDetailsModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;
@Mapper
public interface ManufOrderDetailsMapper extends BaseMapper<ManufOrderDetails> {
    List<ManufOrderDetailsListModel> queryManufOrderDetailsList(Map<String, Object> map);

    List<ManufOrderDetailsListModel> queryManufOrderByIds(Map<String, Object> map);

    int totalManufOrderDetails(Map<String, Object> map);

    int insertMatterInfo(List<Map<String, Object>> queryMatterInfo);
    int deleteMatterInfo(Map<String,Object> map);
    ManufOrderDetailsModel GetManufOrderDetails(String id);
    int getcompletestat(Map<String, Object> Detail);
    int updateTempStocks(Map<String, Object> Detail);
    int updateMesOrder(List<Map<String,Object>> updateMesOrder);
    int insertMesOrder();
    @DS("slave1")
    List<Map<String, Object>> GetMoallocateDetail(Map<String, Object> map);
    @DS("slave1")
    List<Map<String, Object>> getcompletenum(Map<String, Object> map);
    @DS("slave1")
    List<Map<String, Object>> queryMatterInfo(Map<String, Object> map);
    @DS("slave1")
    List<Map<String, Object>> getOrderFormErp(Map<String, Object> map);
//    Map<String, Object> GetMoallocateDetail(Map<String, Object> map);
}
