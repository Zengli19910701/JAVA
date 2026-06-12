package com.example.demo.equipmentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.equipmentmanage.entity.main;
import com.example.demo.equipmentmanage.model.mainModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface mainMapper extends BaseMapper<main> {
    //  设备保养信息表
    IPage<mainModel> queryMaintainList(Page<mainModel> page, @Param("searchModel") mainModel search);
    //  导出按条件搜索的所有数据
    List<mainModel> getAlltoExcel(@Param("searchModel") mainModel searchModel);
}
