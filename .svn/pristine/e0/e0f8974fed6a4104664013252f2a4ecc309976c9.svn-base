package com.example.demo.production.flow.order;

import com.csicit.ace.bpm.delegate.args.TaskRejectedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;

public class TecCheckRejectedListener implements com.csicit.ace.bpm.delegate.TaskRejectedListener {
    @Override
    public void notify(TaskRejectedEventArgs taskRejectedEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        System.out.println(taskRejectedEventArgs);
        ErpOrder instance = new ErpOrder();
        instance.setId(taskRejectedEventArgs.getWfiFlow().getBusinessKey());
        instance.setState("工艺编制");
        service.updateById(instance);
    }
}