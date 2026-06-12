package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.OneMaintenance;
import com.example.demo.device.model.OneMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface OneMaintenanceMapper extends BaseMapper<OneMaintenance> {

    //  设备一级保养记录
    IPage<OneMaintenanceModel> queryOneMaintenanceList(Page<OneMaintenanceModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
