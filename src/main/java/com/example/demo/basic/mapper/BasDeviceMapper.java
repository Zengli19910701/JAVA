package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasDevice;
import com.example.demo.basic.model.BasDeviceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasDeviceMapper extends BaseMapper<BasDevice>{
    //  设备信息列表
    IPage<BasDeviceModel> queryDeviceList(Page<BasDeviceModel> page, @Param("search") String search);

    //根据设备编号获取设备信息
    BasDeviceModel getDevinfoByNum(@Param("num") String num);
}
