package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasProtechnology;
import com.example.demo.basic.model.BasProtechnologyModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasProtechnologyService extends IBaseService<BasProtechnology> {
    //  项目信息列表
    IPage<BasProtechnologyModel> getProtechnologyList(Page<BasProtechnologyModel> page,String search);
}
