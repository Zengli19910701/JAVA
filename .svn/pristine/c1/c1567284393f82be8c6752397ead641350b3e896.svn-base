package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.WorkOrder;
import com.example.demo.production.model.ScBOMModel;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WorkOrderModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface WorkOrderService extends IBaseService<WorkOrder> {

    //  工单列表
    IPage<WorkOrderModel> queryWorkOrderList(Page<WorkOrderModel> page, List<String> idList, String search);

    //通过erp order id  查找分解的 单个订单
    List<WorkOrderModel> findWorkOrderListByErpOrderId(Map<String, Object> map);
    //查找workroder 的bom树数据
    List<ScBOMModel> queryBOMSelfMadeTreeByWorkOrderId(String workOrderId);
    //查找 work order bom树节点 对应的工序
    List<ScRouteModel> queryBomNodeProcessList(Map<String, Object> map);
    //订单下发操作
    boolean workOrderCarryOut(String workOrderId);
    //订单暂停操作
    boolean workOrderStop(String workOrderId);
    //订单继续操作
    boolean workOrderKeepOn(String workOrderId);
    //订单取消操作
    boolean workOrderCancel(String workOrderId);
    //  工单列表
    IPage<WorkOrderModel> queryWorkOrderFinishList(Page<WorkOrderModel> page, List<String> idList, String search);
}