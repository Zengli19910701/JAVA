package com.example.demo.logistics.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.logistics.entity.Project;
import com.example.demo.logistics.model.ProjectModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectMapper extends BaseMapper<Project> {
    //  在制品项目序时簿
    IPage<ProjectModel> queryProjectList(Page<ProjectModel> page, @Param("search") String search);
    //  导出按条件搜索的所有数据
    List<ProjectModel> getAlltoExcel(@Param("search") String search);
}
