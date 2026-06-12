package com.example.demo.BC7500.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.BC7500.entity.Bc7500DevAlarmInfo;
import com.example.demo.BC7500.model.Bc7500DevAlarmInfoModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Bc7500DevAlarmInfoMapper extends BaseMapper<Bc7500DevAlarmInfo> {

    IPage<Bc7500DevAlarmInfoModel> getSAList(Page<Bc7500DevAlarmInfoModel> page, String stime, String etime, String devname);

    IPage<Bc7500DevAlarmInfoModel> getMAList(Page<Bc7500DevAlarmInfoModel> page, String stime, String etime);
}




