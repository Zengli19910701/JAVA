package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasDevice;
import com.example.demo.aps.model.ApsBasDeviceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApsBasDeviceMapper extends BaseMapper<ApsBasDevice>{
    //  设备信息列表
    IPage<ApsBasDeviceModel> queryDeviceList(Page<ApsBasDeviceModel> page, @Param("search") String search);
}
