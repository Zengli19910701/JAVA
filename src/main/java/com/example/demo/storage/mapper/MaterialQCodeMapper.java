package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.model.MaterialQCodeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MaterialQCodeMapper extends BaseMapper<MaterialQCode> {
    //查询ERP物料信息
    IPage<MaterialQCodeModel> queryMaterialList(Page<MaterialQCodeModel> page, @Param("firstDataId") String firstDataId, @Param("search") String search);
}
