package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasMaterial;
import com.example.demo.basic.model.BasMaterialModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasMaterialMapper extends BaseMapper<BasMaterial> {
    //查询ERP物料信息
    IPage<BasMaterialModel> queryMaterialList(Page<BasMaterialModel> page, @Param("firstDataId") String firstDataId, @Param("search") String search);
}
