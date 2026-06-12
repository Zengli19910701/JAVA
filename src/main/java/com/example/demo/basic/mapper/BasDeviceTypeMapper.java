package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasDeviceType;
import com.example.demo.basic.model.BasDeviceTypeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasDeviceTypeMapper  extends BaseMapper<BasDeviceType> {
    //  设备分类信息列表
    IPage<BasDeviceTypeModel> queryDeviceTypeList(Page<BasDeviceTypeModel> page, @Param("search") String search);
}
