package com.example.demo.equipmentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.equipmentmanage.entity.faultTask;

import com.example.demo.equipmentmanage.model.faultTaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface faultTaskMapper extends BaseMapper<faultTask> {
    //  设备故障信息表
    IPage<faultTaskModel> queryfaultTaskList(Page<faultTaskModel> page, @Param("searchModel") faultTaskModel search);
    //  导出按条件搜索的所有数据
    List<faultTaskModel> getAlltoExcel(@Param("searchModel") faultTaskModel searchModel);
}
