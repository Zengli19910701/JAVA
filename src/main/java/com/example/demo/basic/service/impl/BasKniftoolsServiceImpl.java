package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.mapper.BasKniftoolsMapper;
import com.example.demo.basic.model.BasKniftoolsModel;
import com.example.demo.basic.service.BasKniftoolsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BasKniftoolsServiceImpl extends BaseServiceImpl<BasKniftoolsMapper, BasKniftools> implements BasKniftoolsService {
    //  刀工具信息列表
    public IPage<BasKniftoolsModel> queryKniftoolList(Page<BasKniftoolsModel> page, String search){
        return baseMapper.queryKniftoolList(page, search);
    }

    @Override
    public IPage<BasKniftoolsModel> queryKniftoolByDeptList(Page<BasKniftoolsModel> page, String search, String dept) {
        return baseMapper.queryKniftoolByDeptList(page,search,dept);
    }

    //  工作中心选项列表
    public List<Map<String, Object>> getworkcenter(){
        return baseMapper.getworkcenter();
    }

    //  查询单个刀工具及其条码信息
    public BasKniftoolsModel queryToolById(String id){
        return baseMapper.queryToolById(id);
    }

}
