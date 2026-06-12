package com.example.demo.production.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.model.PlanOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PlanOrderMapper extends BaseMapper<PlanOrder> {
    //WMES生产计划订单列表
    IPage<PlanOrderModel> getPlanOrderList(Page<PlanOrderModel> page, @Param("search") JSONObject search,
                                           @Param("deptcode") String deptcode);

    //根据ID查询WMES生产计划订单详细信息
    PlanOrderModel getPlanOrderByID(@Param("id") String id);

    String getMaxSeq(@Param("projectno") String projectno);
    PlanOrderModel getTopPlanOrder(@Param("projectno") String projectno,@Param("arcodice") String arcodice);
}
