package com.example.demo.production.flow.order;

import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;

public class    FlowPurchaseFinishListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener{
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
                ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        System.out.println(taskCompletedEventArgs);
        ErpOrder instance = new ErpOrder();
        taskCompletedEventArgs.getTaskInstance().getNodeName();
        instance.setId(taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey());
        instance.setState("生产");
        service.updateById(instance);
    }
}
