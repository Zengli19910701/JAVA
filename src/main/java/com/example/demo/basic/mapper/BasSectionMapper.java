package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.basic.entity.BasSection;
import com.example.demo.basic.model.BasSectionModel;
import com.example.demo.basic.model.SectionIdNameModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasSectionMapper extends BaseMapper<BasSection> {

    IPage<BasSectionModel> querySectionList(IPage<BasSectionModel> page, @Param("search") String search);

    List<SectionIdNameModel> querySectionIdAndName();
}
