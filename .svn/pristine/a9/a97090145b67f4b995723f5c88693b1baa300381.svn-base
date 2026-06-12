package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.basic.model.BasTestgroupModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasTestgroupService extends IBaseService<BasTestgroup> {
    //检验组信息列表
    IPage<BasTestgroupModel> queryBasTestgroupList(Page<BasTestgroupModel> page, String search);
}
