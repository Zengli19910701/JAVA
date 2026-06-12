package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.Repair;
import com.example.demo.device.model.RepairModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RepairMapper extends BaseMapper<Repair> {
    //  维修信息列表
    IPage<RepairModel> queryRepairList(Page<RepairModel> page, @Param("deviceId") String deviceId, @Param("search") String search);

}
