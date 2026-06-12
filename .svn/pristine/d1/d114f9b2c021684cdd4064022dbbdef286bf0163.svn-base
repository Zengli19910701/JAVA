package com.example.demo.technology.flow.technology;

import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener {

    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {
        System.out.println("flowEndEventArgs = " + flowEndEventArgs);
        System.out.println("flowEndEventArgs =================================================================================================== ");
        TecVersionService tecVersionService = SpringContextUtils.getBean(TecVersionService.class);
//        EncodingRuleService encodingRuleService = SpringContextUtils.getBean(EncodingRuleService.class);
        TecVersion tecVersion = tecVersionService.getById(flowEndEventArgs.getBusinessKey());
        tecVersion.setApplyTime(new Date());
//        tecVersion.setVersionNo(encodingRuleService.getCodeByIdAndType(tecVersion.getInventoryId(),"technology"));
        tecVersionService.updateById(tecVersion);

    }
}
