package com.example.demo.logistics.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.logistics.entity.Project;
import com.example.demo.logistics.mapper.ProjectMapper;
import com.example.demo.logistics.model.ProjectModel;
import com.example.demo.logistics.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class ProjectServiceImpl extends BaseServiceImpl<ProjectMapper, Project> implements ProjectService {
    //  在制品项目序时簿
    public IPage<ProjectModel> queryProjectList(Page<ProjectModel> page, String search){
        return baseMapper.queryProjectList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<ProjectModel> getAlltoExcel(String search){
        return baseMapper.getAlltoExcel(search);
    }
}
