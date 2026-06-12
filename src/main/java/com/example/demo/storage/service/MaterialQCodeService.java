package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.model.MaterialQCodeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface MaterialQCodeService extends IBaseService<MaterialQCode> {

    //查询ERP物料信息
    IPage<MaterialQCodeModel> queryMaterialList(Page<MaterialQCodeModel> page,String firstDataId,String search);

}
