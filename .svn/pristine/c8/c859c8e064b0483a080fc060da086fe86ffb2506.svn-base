package com.example.demo.technology.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.technology.entity.BomManagement;
import com.example.demo.technology.model.ProductionSfTreeBomModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description: 生产Bom管理    BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
public interface IBomManagementSfService extends IService<BomManagement> {

    List<ProductionSfTreeBomModel> queryProductionBomTreeList(String orderId);

    List<String>  queryBomChildren(@Param("bomId") String bomId , @Param("orderId")  String orderId);
    Boolean  queryBomChildrenExistByBoomIdandOrder(@Param("bomId") String bomId , @Param("orderId")  String orderId);
//    public List<String> queryDeepVehicleTableList(String id);
}
