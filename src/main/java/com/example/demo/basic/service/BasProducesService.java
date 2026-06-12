package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasProduces;
import com.example.demo.basic.model.BasProducesModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasProducesService  extends IBaseService<BasProduces> {
    //  设备信息列表
    IPage<BasProducesModel> queryProducesList(Page<BasProducesModel> page,String search);
}
