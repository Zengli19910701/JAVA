package com.example.demo.workerjob.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.workerjob.entity.qzTask;
import com.example.demo.workerjob.mapper.qzTaskMapper;
import com.example.demo.workerjob.model.qzTaskModel;
import com.example.demo.workerjob.service.qzTaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class qzTaskServiceImpl extends BaseServiceImpl<qzTaskMapper, qzTask> implements qzTaskService {
    //  起重任务清单
    public IPage<qzTaskModel> queryQZTaskList(Page<qzTaskModel> page, qzTaskModel searchModel){
        return baseMapper.queryQZTaskList(page, searchModel);
    }
    //  导出按条件搜索的所有数据
    public List<qzTaskModel> getAlltoExcel(qzTaskModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
