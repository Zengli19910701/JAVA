package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.WeekMaintenance;
import com.example.demo.device.model.WeekMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WeekMaintenanceMapper extends BaseMapper<WeekMaintenance> {

    //  设备周保养记录
    IPage<WeekMaintenanceModel> queryWeekMaintenanceList(Page<WeekMaintenanceModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
