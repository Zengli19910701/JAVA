package com.example.demo.erp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.erp.entity.PlannerOrder;
import com.example.demo.erp.model.PlannerOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Mapper
public interface PlannerOrderMapper extends BaseMapper<PlannerOrder> {
    IPage<PlannerOrderModel> queryPlannerOrderList(Page<PlannerOrderModel> page, @Param("search") String search);
}
