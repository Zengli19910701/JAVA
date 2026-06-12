package com.example.demo.production.flow.technology;

import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;

public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {

        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        ErpOrder erpOrder = service.getById(flowEndEventArgs.getBusinessKey());
        erpOrder.setState("");
        service.updateById(erpOrder);
    }
}
