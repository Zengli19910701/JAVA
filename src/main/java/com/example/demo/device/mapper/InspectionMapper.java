package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.Inspection;
import com.example.demo.device.model.InspectionModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface InspectionMapper extends BaseMapper<Inspection> {

    //  巡检信息列表
    IPage<InspectionModel> queryInspectionList(Page<InspectionModel> page, @Param("deviceId") String deviceId, @Param("search") String search);
}
