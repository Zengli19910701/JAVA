package com.example.demo.LPG3300.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.LPG3300.entity.Lpg3300devAlarmInfo;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import com.example.demo.LPG3300.service.Lpg3300devAlarmInfoService;
import com.example.demo.superTools.mqtt.Callback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/LPG")
public class LPGStatusController {
    @Autowired
    private BaseMapper<Lpg3300devAlarmInfo> baseMapper;
    @Autowired
    private Lpg3300devAlarmInfoService lpg3300devAlarmInfoService;

    @RequestMapping(value = "/realData", method = RequestMethod.GET)
    public R getRealData() {
        return R.ok().put("realdataDJZT01", Callback.lpg3300DJZT01)
                .put("realdataDJZT02", Callback.lpg3300DJZT02)
                .put("realdataCJDR", Callback.lpg3300CJDR);
    }

    //请求单点报警信息
    @RequestMapping(value = "/singleAlarmList", method = RequestMethod.GET)
    public R getSingleAlarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "18") Integer size,
                             @RequestParam(value = "stime") String stime,
                             @RequestParam(value = "etime") String etime,
                             @RequestParam(value = "devname") String devname){
        Page<Lpg3300devAlarmInfoModel> page = new Page<>(current, size);
        IPage<Lpg3300devAlarmInfoModel> pageList = lpg3300devAlarmInfoService.getSAList(page,stime,etime,devname);
        return R.ok().put("page", pageList);
    }

    //请求综合报警信息
    @RequestMapping(value = "/multiAlarmList", method = RequestMethod.GET)
    public R getMultiAlarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "18") Integer size,
                                @RequestParam(value = "stime") String stime,
                                @RequestParam(value = "etime") String etime){
        Page<Lpg3300devAlarmInfoModel> page = new Page<>(current, size);
        IPage<Lpg3300devAlarmInfoModel> pageList = lpg3300devAlarmInfoService.getMAList(page,stime,etime);
        return R.ok().put("page", pageList);
    }

    //请求单点、综合报警数量
    @RequestMapping(value = "/numAlarm", method = RequestMethod.GET)
    public R getNumAlarm(){
        String name1="3300m3LPGDJZT01";
        String type1="single";
        QueryWrapper<Lpg3300devAlarmInfo> queryWrapper1=new QueryWrapper();
        queryWrapper1.eq("dev_id", name1).eq("alarm_ca", type1);
        int numAlarm01 = baseMapper.selectCount(queryWrapper1);

        String name2="3300m3LPGDJZT02";
        QueryWrapper<Lpg3300devAlarmInfo> queryWrapper2=new QueryWrapper();
        queryWrapper2.eq("dev_id", name2).eq("alarm_ca", type1);
        int numAlarm02 = baseMapper.selectCount(queryWrapper2);

        String type2="multi";
        QueryWrapper<Lpg3300devAlarmInfo> queryWrapper3=new QueryWrapper();
        queryWrapper3.eq("alarm_ca", type2);
        int numMultiAlarm = baseMapper.selectCount(queryWrapper3);

        return R.ok().put("numAlarm01", numAlarm01).put("numAlarm02", numAlarm02).put("numMultiAlarm",numMultiAlarm);
    }
}
