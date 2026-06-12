package com.example.demo.workerjob.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.workerjob.entity.qzTask;
import com.example.demo.workerjob.model.qzTaskModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface qzTaskService extends IBaseService<qzTask> {
    //  起重任务清单
    IPage<qzTaskModel> queryQZTaskList(Page<qzTaskModel> page,qzTaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<qzTaskModel> getAlltoExcel(qzTaskModel searchModel);
}
