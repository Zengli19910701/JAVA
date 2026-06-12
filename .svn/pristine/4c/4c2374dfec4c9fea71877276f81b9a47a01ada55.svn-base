package com.example.demo.inspectorjob.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;

import com.example.demo.inspectorjob.entity.bjTask;
import com.example.demo.inspectorjob.model.bjTaskModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface bjTaskService extends IBaseService<bjTask> {
    //  报检任务清单
    IPage<bjTaskModel> queryBJTaskList(Page<bjTaskModel> page, bjTaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<bjTaskModel> getAlltoExcel(bjTaskModel searchModel);
}
