package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasParts;
import com.example.demo.basic.mapper.BasPartsMapper;
import com.example.demo.basic.model.BasPartsModel;
import com.example.demo.basic.service.BasPartsService;
import org.springframework.stereotype.Service;

@Service
public class BasPartsServiceImpl extends BaseServiceImpl<BasPartsMapper, BasParts> implements BasPartsService {
    //  零部件信息列表
    public IPage<BasPartsModel> queryBasPartsList(Page<BasPartsModel> page, String search){
        return baseMapper.queryBasPartsList(page,search);
    }
}
