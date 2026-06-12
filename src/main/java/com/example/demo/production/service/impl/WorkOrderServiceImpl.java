package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.ScBOM;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.entity.WorkOrder;
import com.example.demo.production.mapper.WorkOrderMapper;
import com.example.demo.production.model.ScBOMModel;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WorkOrderModel;
import com.example.demo.production.service.*;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.service.IWipTaskReceiveMaterialService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecMaterialBind;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.TecMaterialBindService;
import com.example.demo.technology.service.TechnologyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class WorkOrderServiceImpl extends BaseServiceImpl<WorkOrderMapper, WorkOrder> implements WorkOrderService {
    @Autowired
    private WorkOrderService workOrderService;
    @Autowired
    private TechnologyService technologyService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private BOMService bomService;
    @Autowired
    private ScSectionService scSectionService;
    @Autowired
    private ErpOrderService erpOrderService;
    @Autowired
    private ScBOMService scBOMService;
    @Autowired
    private TecMaterialBindService tecMaterialBindService;
    @Autowired
    private IWipTaskReceiveMaterialService wipTaskReceiveMaterialService;

    //  工单列表
    public IPage<WorkOrderModel> queryWorkOrderList(Page<WorkOrderModel> page, List<String> idList, String search) {
        return baseMapper.queryWorkOrderList(page, idList, search);
    }


    public List<WorkOrderModel> findWorkOrderListByErpOrderId(Map<String, Object> map) {
        return baseMapper.findWorkOrderListByErpOrderId(map);
    }

    public List<ScBOMModel> queryBOMSelfMadeTreeByWorkOrderId(String workOrderId) {
        return baseMapper.queryBOMSelfMadeTreeByWorkOrderId(workOrderId);
    }

    public List<ScRouteModel> queryBomNodeProcessList(Map<String, Object> map) {
        return baseMapper.queryBomNodeProcessList(map);
    }

    public boolean workOrderCarryOut(String workOrderId) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);
        ErpOrder erpOrder = new ErpOrder();
        erpOrder.setId(workOrder.getErpOrderId());
//        erpOrder.setState(10);
        erpOrderService.updateById(erpOrder);

        String tecVersionId = erpOrderService.getById(workOrder.getErpOrderId()).getTecVersionId();
        Integer qty = workOrder.getQty();

        List<String> bomNodeIdList = new ArrayList<>();
        List<BOM> bomList = bomService.list(new QueryWrapper<BOM>().eq("tec_version_Id", tecVersionId));
        List<ScBOM> scBOMList = new ArrayList<>();

        for (BOM dou : bomList) {
            bomNodeIdList.add(dou.getId());
            //添加sc_bom记录信息
            ScBOM scBOM = new ScBOM();
            scBOM.setWorkOrderId(workOrderId);
            scBOM.setTecBomId(dou.getId());
            scBOM.setStateFlag(0);
            scBOMList.add(scBOM);
        }

        List<WipTask> wipTaskList = new ArrayList<>();
        List<WipTaskReceiveMaterial> wipTaskReceiveMaterialList = new ArrayList<>();
        List<TecRoute> tecRouteList = technologyService.list(new QueryWrapper<TecRoute>().in("bom_node_id", bomNodeIdList));

        Integer number = 1;



        for (TecRoute dou : tecRouteList) {
            WipTask wipTask = new WipTask();
            wipTask.setTaskNo(workOrder.getOrderNo() + "-" + number);
            number++;
            wipTask.setTaskState(workOrder.getTaskState());
            wipTask.setId(UUID.randomUUID().toString());
            wipTask.setWorkOrderId(workOrderId);
            wipTask.setRouteId(dou.getId());
            wipTask.setTaskQty(qty);
            wipTask.setRatedHour(Float.valueOf(dou.getRatedHour()));
            wipTask.setState("计划");
            wipTaskList.add(wipTask);

            //将材料信息按照订单复制到材料接受表中
            QueryWrapper<TecMaterialBind> queryWrapper = new QueryWrapper<TecMaterialBind>().eq("tec_route_id", dou.getId());
            List<TecMaterialBind> materialBindList = tecMaterialBindService.list(queryWrapper);
            for (TecMaterialBind item : materialBindList) {
                WipTaskReceiveMaterial wipTaskReceiveMaterial = new WipTaskReceiveMaterial();
                wipTaskReceiveMaterial.setTaskId(wipTask.getId());
                wipTaskReceiveMaterial.setState("未确认");
                wipTaskReceiveMaterial.setMaterialId(bomService.getById(item.getMaterialNodeId()).getId());
                wipTaskReceiveMaterial.setRequireQty((Float.valueOf(bomService.getById(item.getMaterialNodeId()).getNum())));
                wipTaskReceiveMaterialList.add(wipTaskReceiveMaterial);
            }
        }
        if (scBOMList.size() > 0 && wipTaskList.size() > 0) {
            scBOMService.saveBatch(scBOMList);
            wipTaskService.saveBatch(wipTaskList);
            if (wipTaskReceiveMaterialList.size() > 0) {
                wipTaskReceiveMaterialService.saveBatch(wipTaskReceiveMaterialList);
            }
            workOrder.setOrderState("计划");
            workOrderService.updateById(workOrder);
            return true;
        } else {
            throw new RuntimeException("工艺不齐备 下发失败");
        }
    }

    //订单暂停操作
    public boolean workOrderStop(String workOrderId) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);
        if (workOrder.getTaskState().equals("已取消")) {
            return false;
        } else {
            workOrder.setId(workOrderId);
            workOrder.setTaskState("暂停");
            workOrderService.updateById(workOrder);
            QueryWrapper<WipTask> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("work_order_id", workOrderId);
            WipTask wipTask = new WipTask();
            wipTask.setTaskState("暂停");
            if (wipTaskService.update(wipTask, queryWrapper)) {
                return true;
            } else {
                return false;
            }
        }
    }

    //订单继续操作
    public boolean workOrderKeepOn(String workOrderId) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);
        if (workOrder.getTaskState().equals("已取消")) {
            return false;
        } else {
            workOrder.setId(workOrderId);
            workOrder.setTaskState("正常");
            workOrderService.updateById(workOrder);
            QueryWrapper<WipTask> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("work_order_id", workOrderId);
            WipTask wipTask = new WipTask();
            wipTask.setTaskState("正常");
            if (wipTaskService.update(wipTask, queryWrapper)) {
                return true;
            } else {
                return false;
            }
        }
    }

    //订单取消操作
    public boolean workOrderCancel(String workOrderId) {
        WorkOrder workOrder = workOrderService.getById(workOrderId);
        String erpOrderId = workOrder.getErpOrderId();
        ErpOrder erpOrder = erpOrderService.getById(erpOrderId);
        System.out.println(workOrder);
        if (workOrder.getOrderState().equals("待下发")) {
            if (erpOrder.getRemainQty() + workOrder.getQty() == erpOrder.getQty()) {
//                erpOrder.setState(5);
            }
            erpOrder.setRemainQty(erpOrder.getRemainQty() + workOrder.getQty());
            erpOrderService.updateById(erpOrder);
            workOrder.setTaskState("已取消");
            workOrder.setOrderState("已取消");

            workOrderService.updateById(workOrder);
            return true;
        } else {
            return false;
        }
    }

    //  已结束工单
    public IPage<WorkOrderModel> queryWorkOrderFinishList
    (Page<WorkOrderModel> page, List<String> idList, String search) {
        return baseMapper.queryWorkOrderFinishList(page, idList, search);
    }
}