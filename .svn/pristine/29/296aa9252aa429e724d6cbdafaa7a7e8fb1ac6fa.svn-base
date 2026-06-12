package com.example.demo.equipmentmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.equipmentmanage.entity.faultTask;
import com.example.demo.equipmentmanage.mapper.faultTaskMapper;
import com.example.demo.equipmentmanage.model.faultTaskModel;
import com.example.demo.equipmentmanage.service.faultTaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class faultTaskServiceImpl extends BaseServiceImpl<faultTaskMapper, faultTask> implements faultTaskService {
    //  设备故障信息表
    public IPage<faultTaskModel> queryfaultTaskList(Page<faultTaskModel> page, faultTaskModel search){
        return baseMapper.queryfaultTaskList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<faultTaskModel> getAlltoExcel(faultTaskModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
