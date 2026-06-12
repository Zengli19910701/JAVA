package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.model.BasKniftoolsTypeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasKniftoolsTypeService  extends IBaseService<BasKniftoolsType> {
    //  工装工具分类信息列表
    List<BasKniftoolsTypeModel> queryKniftoolsTypeList(String search);
}
