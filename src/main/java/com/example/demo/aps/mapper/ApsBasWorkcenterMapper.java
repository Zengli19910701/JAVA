package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.aps.model.ApsBasWorkcenterModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApsBasWorkcenterMapper extends BaseMapper<ApsBasWorkcenter> {

    //工作中心信息列表
    IPage<ApsBasWorkcenterModel> queryBasWorkcenterList(Page<ApsBasWorkcenterModel> page, @Param("search") String search);

    //获取所有带工作中心的部门信息
    List<ApsBasWorkcenterModel> getDeptListByAll();

    //获取部门的工作中心信息
    List<ApsBasWorkcenterModel> getWCByDeptNo(@Param("deptno") String deptno);
}