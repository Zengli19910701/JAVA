package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasMaterial;

import com.example.demo.basic.model.BasMaterialModel;
import org.springframework.transaction.annotation.Transactional;


@Transactional
public interface BasMaterialService extends IBaseService<BasMaterial> {
    //查询ERP物料信息
    IPage<BasMaterialModel> queryMaterialList(Page<BasMaterialModel> page, String firstDataId, String search);
}
