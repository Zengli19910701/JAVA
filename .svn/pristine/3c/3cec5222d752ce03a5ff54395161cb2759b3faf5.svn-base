package com.example.demo.check.flow.military;

import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.check.entity.Military;
import com.example.demo.check.service.MilitaryService;
import com.example.demo.production.entity.Package;
import com.example.demo.production.service.PackageService;

import java.util.Date;

public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {
        MilitaryService packageService = SpringContextUtils.getBean(MilitaryService.class);
        Military military = new Military();
        military.setId(flowEndEventArgs.getBusinessKey());
        military.setApplyTime(new Date());
        packageService.updateById(military);
    }
}
