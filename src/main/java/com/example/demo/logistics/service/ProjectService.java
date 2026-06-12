package com.example.demo.logistics.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.logistics.entity.Project;
import com.example.demo.logistics.model.ProjectModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ProjectService extends IBaseService<Project> {
    //  在制品项目序时簿
    IPage<ProjectModel> queryProjectList(Page<ProjectModel> page, String search);
    //  导出按条件搜索的所有数据
    List<ProjectModel> getAlltoExcel(String search);
}
