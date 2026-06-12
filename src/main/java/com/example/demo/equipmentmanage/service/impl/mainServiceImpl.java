package com.example.demo.equipmentmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.equipmentmanage.entity.main;
import com.example.demo.equipmentmanage.mapper.mainMapper;
import com.example.demo.equipmentmanage.model.mainModel;
import com.example.demo.equipmentmanage.service.mainService;

import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class mainServiceImpl extends BaseServiceImpl<mainMapper, main> implements mainService {
    //  设备保养信息表
    public IPage<mainModel> querymainList(Page<mainModel> page, mainModel search){
        return baseMapper.queryMaintainList(page,search );
    }
    //  导出按条件搜索的所有数据
    public List<mainModel> getAlltoExcel(mainModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
