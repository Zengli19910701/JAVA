package com.example.demo.production.flow.pack;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.Package;
import com.example.demo.production.service.PackageService;

import java.util.Date;

public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {
        PackageService packageService = SpringContextUtils.getBean(PackageService.class);
        Package aPackage = new Package();
        aPackage.setId(flowEndEventArgs.getBusinessKey());
        aPackage.setApplyTime(new Date());
        packageService.updateById(aPackage);
    }
}
