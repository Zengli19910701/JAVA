package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.TwoMaintenance;
import com.example.demo.device.model.TwoMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TwoMaintenanceMapper extends BaseMapper<TwoMaintenance> {

    //  设备二级保养记录
    IPage<TwoMaintenanceModel> queryTwoMaintenanceList(Page<TwoMaintenanceModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
