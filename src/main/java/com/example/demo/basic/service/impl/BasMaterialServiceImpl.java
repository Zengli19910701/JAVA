package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasMaterial;
import com.example.demo.basic.mapper.BasMaterialMapper;
import com.example.demo.basic.model.BasMaterialModel;
import com.example.demo.basic.service.BasMaterialService;
import org.springframework.stereotype.Service;


@Service
public class BasMaterialServiceImpl extends BaseServiceImpl<BasMaterialMapper,BasMaterial> implements BasMaterialService {
    @Override
    public IPage<BasMaterialModel> queryMaterialList(Page<BasMaterialModel> page, String firstDataId, String search) {
        return baseMapper.queryMaterialList(page,firstDataId,search);
    }
}
