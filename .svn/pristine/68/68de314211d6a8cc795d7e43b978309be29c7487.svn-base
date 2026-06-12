package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProduces;
import com.example.demo.basic.mapper.BasProducesMapper;
import com.example.demo.basic.model.BasProducesModel;
import com.example.demo.basic.service.BasProducesService;
import org.springframework.stereotype.Service;

@Service
public class BasProducesServiceImpl extends BaseServiceImpl<BasProducesMapper, BasProduces> implements BasProducesService {
    //  设备信息列表
    public IPage<BasProducesModel> queryProducesList(Page<BasProducesModel> page, String search){
        return baseMapper.queryProducesList(page,search);
    }
}
