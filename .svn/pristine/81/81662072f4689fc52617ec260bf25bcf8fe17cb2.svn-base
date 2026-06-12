package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.model.BasKniftoolsModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface BasKniftoolsMapper extends BaseMapper<BasKniftools> {
    //  刀工具信息列表
    IPage<BasKniftoolsModel> queryKniftoolList(Page<BasKniftoolsModel> page, @Param("search") String search);

    //  根据部门获取刀工具信息列表
    IPage<BasKniftoolsModel> queryKniftoolByDeptList(Page<BasKniftoolsModel> page, @Param("search")String search, @Param("dept")String dept);

    //  工作中心选项列表
    List<Map<String, Object>> getworkcenter();

    //  查询单个刀工具及其条码信息
    BasKniftoolsModel queryToolById(String id);

}
