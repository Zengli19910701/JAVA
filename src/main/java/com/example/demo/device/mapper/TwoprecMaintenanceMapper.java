package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.TwoprecMaintenance;
import com.example.demo.device.model.TwoprecMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TwoprecMaintenanceMapper extends BaseMapper<TwoprecMaintenance> {

    //  设备二级保养记录
    IPage<TwoprecMaintenanceModel> queryTwoprecMaintenanceList(Page<TwoprecMaintenanceModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
