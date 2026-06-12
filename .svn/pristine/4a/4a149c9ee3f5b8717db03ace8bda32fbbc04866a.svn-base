package com.example.demo.production.flow.order;

import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;

import java.util.Date;

public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        System.out.println(flowEndEventArgs.getBusinessKey());
        ErpOrder instance = new ErpOrder();
        instance.setId(flowEndEventArgs.getBusinessKey());
        instance.setState("完成");
        instance.setActualEndTime(new Date());
        service.updateById(instance);
    }
}
