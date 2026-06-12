package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.mapper.BasKniftoolsTypeMapper;
import com.example.demo.basic.model.BasKniftoolsTypeModel;
import com.example.demo.basic.service.BasKniftoolsTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasKniftoolsTypeServiceImpl extends BaseServiceImpl<BasKniftoolsTypeMapper, BasKniftoolsType> implements BasKniftoolsTypeService {
    //  工装工具分类信息列表
    public List<BasKniftoolsTypeModel> queryKniftoolsTypeList(String search){
        return baseMapper.queryKniftoolsTypeList(search);
    }
}
