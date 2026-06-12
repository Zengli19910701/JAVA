package com.example.demo.production.flow.technology;

import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.bpm.delegate.args.TaskWithdrawingEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;
import lombok.SneakyThrows;

public class AListener implements com.csicit.ace.bpm.delegate.TaskWithdrawingListener{
    @Override
    public void notify(TaskWithdrawingEventArgs taskWithdrawingEventArgs) {
        System.out.println(taskWithdrawingEventArgs);
        throw new RuntimeException("111111");
    }

    //    @Override
//    public void notify(FlowEndEventArgs flowEndEventArgs) {
//
//        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
//        ErpOrder erpOrder = service.getById(flowEndEventArgs.getBusinessKey());
//        erpOrder.setState(5);
//        service.updateById(erpOrder);
//    }
}
