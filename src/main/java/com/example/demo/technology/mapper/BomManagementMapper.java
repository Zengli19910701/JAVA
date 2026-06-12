package com.example.demo.technology.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.entity.BomManagement;
import com.example.demo.technology.model.ProductionBomModel;

import java.util.List;

/**
 * @Description: 生产Bom管理    BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date: 2020-02-11
 * @Version: V1.0
 */
public interface BomManagementMapper extends BaseMapper<BomManagement> {
    List<ProductionBomModel> queryProductionBomModelList(String orderId);


}