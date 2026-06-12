package com.example.demo.technology.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.entity.BomManagement;
import com.example.demo.technology.model.ProductionSfBomModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description: 生产Bom管理    BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date: 2020-02-11
 * @Version: V1.0
 */
public interface BomManagemenSfMapper extends BaseMapper<BomManagement> {

    List<ProductionSfBomModel> queryProductionBomModelList(@Param("orderId") String orderId);

    List<String> queryBomChildren(@Param("bomId") String bomId, @Param("orderId") String orderId);

    Boolean queryBomChildrenExistByBoomIdandOrder(@Param("bomId") String bomId, @Param("orderId") String orderId);

}