package com.example.demo.BC7500.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.BC7500.entity.Bc7500DevAlarmInfo;
import com.example.demo.BC7500.model.Bc7500DevAlarmInfoModel;
import com.example.demo.BC7500.service.Bc7500DevAlarmInfoService;
import com.example.demo.superTools.mqtt.Callback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/BC")
public class BCStatusController {
    @Autowired
    private BaseMapper<Bc7500DevAlarmInfo> baseMapper;
    @Autowired
    private Bc7500DevAlarmInfoService bc7500DevAlarmInfoService;

    @RequestMapping(value = "/realData", method = RequestMethod.GET)
    public R getRealData() {
        return R.ok().put("realdataP11", Callback.bc7500Zydjp11)
                .put("realdataP12", Callback.bc7500Zydjp12)
                .put("realdataP21", Callback.bc7500Zydjp21)
                .put("realdataP22", Callback.bc7500Zydjp22);
    }

    //请求单点报警信息
    @RequestMapping(value = "/singleAlarmList", method = RequestMethod.GET)
    public R getSingleAlarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "18") Integer size,
                                @RequestParam(value = "stime") String stime,
                                @RequestParam(value = "etime") String etime,
                                @RequestParam(value = "devname") String devname){
        Page<Bc7500DevAlarmInfoModel> page = new Page<>(current, size);
        IPage<Bc7500DevAlarmInfoModel> pageList = bc7500DevAlarmInfoService.getSAList(page,stime,etime,devname);
        return R.ok().put("page", pageList);
    }

    //请求综合报警信息
    @RequestMapping(value = "/multiAlarmList", method = RequestMethod.GET)
    public R getMultiAlarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                               @RequestParam(value = "size", defaultValue = "18") Integer size,
                               @RequestParam(value = "stime") String stime,
                               @RequestParam(value = "etime") String etime){
        Page<Bc7500DevAlarmInfoModel> page = new Page<>(current, size);
        IPage<Bc7500DevAlarmInfoModel> pageList = bc7500DevAlarmInfoService.getMAList(page,stime,etime);
        return R.ok().put("page", pageList);
    }

    //请求单点、综合报警数量
    @RequestMapping(value = "/numAlarm", method = RequestMethod.GET)
    public R getNumAlarm(){
        String name1="NH7500ZYDJ001";
        String type1="single";
        QueryWrapper<Bc7500DevAlarmInfo> queryWrapper1=new QueryWrapper();
        queryWrapper1.eq("dev_id", name1).eq("alarm_ca", type1);
        int numAlarm01 = baseMapper.selectCount(queryWrapper1);

        String name2="NH7500ZYDJ002";
        QueryWrapper<Bc7500DevAlarmInfo> queryWrapper2=new QueryWrapper();
        queryWrapper2.eq("dev_id", name2).eq("alarm_ca", type1);
        int numAlarm02 = baseMapper.selectCount(queryWrapper2);

        String type2="multi";
        QueryWrapper<Bc7500DevAlarmInfo> queryWrapper3=new QueryWrapper();
        queryWrapper3.eq("alarm_ca", type2);
        int numMultiAlarm = baseMapper.selectCount(queryWrapper3);

        return R.ok().put("numAlarm01", numAlarm01).put("numAlarm02", numAlarm02).put("numMultiAlarm",numMultiAlarm);
    }
}