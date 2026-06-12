package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.DayMaintenance;
import com.example.demo.device.model.DayMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DayMaintenanceMapper extends BaseMapper<DayMaintenance> {

    //  设备日保养记录
    IPage<DayMaintenanceModel> queryDayMaintenanceList(Page<DayMaintenanceModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
