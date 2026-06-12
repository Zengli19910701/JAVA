package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.WorkOrder;
import com.example.demo.production.model.ScBOMModel;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WorkOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WorkOrderMapper extends BaseMapper<WorkOrder> {

    //  工单列表
    IPage<WorkOrderModel> queryWorkOrderList(Page<WorkOrderModel> page, @Param("idList") List<String> idList, @Param("search") String search);

    List<WorkOrderModel> findWorkOrderListByErpOrderId(Map<String, Object> map);

    List<ScBOMModel> queryBOMSelfMadeTreeByWorkOrderId(@Param("workOrderId") String workOrderId);

    List<ScRouteModel> queryBomNodeProcessList(Map<String, Object> map);

    IPage<WorkOrderModel> queryWorkOrderFinishList(Page<WorkOrderModel> page, @Param("idList") List<String> idList, @Param("search") String search);


}
