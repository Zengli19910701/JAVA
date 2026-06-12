package com.example.demo.production.flow.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.TaskRejectedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.Node;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.NodeService;

public class OrderCheckRejectedListener implements com.csicit.ace.bpm.delegate.TaskRejectedListener{
    @Override
    public void notify(TaskRejectedEventArgs taskRejectedEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        NodeService nodeService = SpringContextUtils.getBean(NodeService.class);

        System.out.println(taskRejectedEventArgs);
        ErpOrder instance = new ErpOrder();
        instance.setId(taskRejectedEventArgs.getWfiFlow().getBusinessKey());
        instance.setState("订单编制");
        instance.setHideFlag(1);
        service.updateById(instance);
    }
}
