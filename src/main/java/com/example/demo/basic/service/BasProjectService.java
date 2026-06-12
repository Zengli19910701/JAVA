package com.example.demo.basic.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.model.BasProjectModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasProjectService extends IBaseService<BasProject> {
    //  所有项目信息列表
    IPage<BasProjectModel> queryBasProjectList(Page<BasProjectModel> page, String search);

    //  非MES上线项目信息列表
    IPage<BasProjectModel> getUnMESProjectList(Page<BasProjectModel> page, String search);
}
