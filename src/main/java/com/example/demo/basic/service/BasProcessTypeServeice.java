package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasProcessType;
import com.example.demo.basic.model.BasProcessTypeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasProcessTypeServeice extends IBaseService<BasProcessType> {
    //  工序分类信息列表
    IPage<BasProcessTypeModel> queryBasProcessTypeList(Page<BasProcessTypeModel> page, String search);
}
