package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasDeviceType;
import com.example.demo.aps.model.ApsBasDeviceTypeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApsBasDeviceTypeMapper extends BaseMapper<ApsBasDeviceType> {
    //  设备分类信息列表
    IPage<ApsBasDeviceTypeModel> queryDeviceTypeList(Page<ApsBasDeviceTypeModel> page, @Param("search") String search);
}
