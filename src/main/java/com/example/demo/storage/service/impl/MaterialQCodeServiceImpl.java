package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.mapper.MaterialQCodeMapper;
import com.example.demo.storage.model.MaterialQCodeModel;
import com.example.demo.storage.service.MaterialQCodeService;
import org.springframework.stereotype.Service;

@Service
public class MaterialQCodeServiceImpl extends BaseServiceImpl<MaterialQCodeMapper, MaterialQCode> implements MaterialQCodeService {
    //查询ERP物料信息
    public IPage<MaterialQCodeModel> queryMaterialList(Page<MaterialQCodeModel> page, String firstDataId, String search){
        return baseMapper.queryMaterialList(page,firstDataId,search);
    }
}
