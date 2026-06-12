package com.example.demo.production.flow.problem;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.entity.Package;
import com.example.demo.production.service.PackageService;
import lombok.SneakyThrows;

import java.util.Date;

public class FlowEndedListener implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {

//        PackageService packageService = SpringContextUtils.getBean(PackageService.class);
//        System.out.println(flowEndEventArgs.getBusinessKey());
//        QueryWrapper<Package> packageQueryWrapper = new QueryWrapper<Package>()
//                .eq("work_order_id", taskCompletedEventArgs.getWfiFlow().getBusinessKey());
//        Package aPackage = packageService.getOne(packageQueryWrapper);
//        aPackage.setApplyTime(new Date());
//        packageService.updateById(aPackage);
        R.error("111111");
    }
}
