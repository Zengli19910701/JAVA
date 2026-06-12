package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.model.ProcessToolsModel;
import com.example.demo.production.entity.ProcessTools;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ProcessToolsService  extends IBaseService<ProcessTools> {
    //根据派工任务单号获取该任务的刀工具信息
    IPage<ProcessToolsModel> getToolsListBySmId(Page<ProcessToolsModel> page, String smid);
}
