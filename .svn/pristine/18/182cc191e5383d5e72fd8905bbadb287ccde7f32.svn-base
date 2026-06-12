package com.example.demo.inspectorjob.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.inspectorjob.entity.bjTask;
import com.example.demo.inspectorjob.mapper.bjTaskMapper;
import com.example.demo.inspectorjob.model.bjTaskModel;
import com.example.demo.inspectorjob.service.bjTaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class bjTaskServiceImpl extends BaseServiceImpl<bjTaskMapper, bjTask> implements bjTaskService {
    //  报检任务清单
    public IPage<bjTaskModel> queryBJTaskList(Page<bjTaskModel> page, bjTaskModel searchModel){
        return baseMapper.queryBJTaskList(page, searchModel);
    }
    //  导出按条件搜索的所有数据
    public List<bjTaskModel> getAlltoExcel(bjTaskModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
