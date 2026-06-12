package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasParts;
import com.example.demo.basic.model.BasPartsModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasPartsService extends IBaseService<BasParts> {
    //  零部件信息列表
    IPage<BasPartsModel> queryBasPartsList(Page<BasPartsModel> page,String search);
}
