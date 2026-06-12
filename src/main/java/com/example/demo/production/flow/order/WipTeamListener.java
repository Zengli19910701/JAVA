package com.example.demo.production.flow.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.service.IWipTaskReceiveMaterialService;
import com.example.demo.technology.entity.TecMaterialBind;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.service.TecMaterialBindService;
import com.example.demo.technology.service.TechnologyService;
import org.checkerframework.checker.units.qual.A;

import java.util.*;

public class WipTeamListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener {
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        TechnologyService technologyService = SpringContextUtils.getBean(TechnologyService.class);
        WipTaskService wipTaskService = SpringContextUtils.getBean(WipTaskService.class);
        TecMaterialBindService tecMaterialBindService = SpringContextUtils.getBean(TecMaterialBindService.class);
        IWipTaskReceiveMaterialService receiveMaterialService = SpringContextUtils.getBean(IWipTaskReceiveMaterialService.class);
        System.out.println(taskCompletedEventArgs);
        ErpOrder instance = service.getById(taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey());
//        instance.setState("生产");
//        service.updateById(instance);
        List<TecRoute> tecRouteList = technologyService.list(new QueryWrapper<TecRoute>().eq("tec_version_id", instance.getTecVersionId()));
        List<WipTask> wipTaskList = new ArrayList<>();
        List<WipTaskReceiveMaterial> receiveMaterialList = new ArrayList<>();
        int i = 1;
        for (TecRoute dou : tecRouteList) {
            WipTask wipTask = new WipTask();
            String taskId = UUID.randomUUID().toString();
            wipTask.setId(taskId);
            wipTask.setErpOrderId(instance.getId());
            wipTask.setState("计划");
            wipTask.setTaskQty(1);
            wipTask.setRouteId(dou.getId());
            wipTask.setTaskState("正常");
            wipTask.setTaskNo(instance.getProjectCode() + "-" + i++);
            wipTaskList.add(wipTask);

            List<TecMaterialBind> tecMaterialBindList = tecMaterialBindService.list(new QueryWrapper<TecMaterialBind>().eq("tec_route_id", dou.getId()));
            for (TecMaterialBind esp : tecMaterialBindList) {
                WipTaskReceiveMaterial wipTaskReceiveMaterial = new WipTaskReceiveMaterial();
                wipTaskReceiveMaterial.setTaskId(taskId);
                wipTaskReceiveMaterial.setState("未确认");
                wipTaskReceiveMaterial.setRequireQty(esp.getNum());
                wipTaskReceiveMaterial.setMaterialId(esp.getInventoryId());
                receiveMaterialList.add(wipTaskReceiveMaterial);
            }
        }
        wipTaskService.saveBatch(wipTaskList);
        receiveMaterialService.saveBatch(receiveMaterialList);
    }
}
