package com.example.demo.production.flow.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.WipTaskService;

import java.util.Date;
import java.util.List;

public class OrderEditFinishListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener {
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        ErpOrder instance = new ErpOrder();
        instance.setId(taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey());
        instance.setActualStartTime(new Date());
        instance.setState("订单审核");
        service.updateById(instance);
    }
}
