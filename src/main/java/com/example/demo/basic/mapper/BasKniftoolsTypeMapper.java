package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.model.BasKniftoolsTypeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasKniftoolsTypeMapper extends BaseMapper<BasKniftoolsType> {
    //  工装工具分类信息列表
    List<BasKniftoolsTypeModel> queryKniftoolsTypeList(@Param("search") String search);

}
