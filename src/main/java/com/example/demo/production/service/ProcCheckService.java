package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ProcCheck;
import com.example.demo.production.model.ProcCheckModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ProcCheckService extends IBaseService<ProcCheck> {
    //  自检信息表
    IPage<ProcCheckModel> getProcCheckList(Page<ProcCheckModel> page,
                                             String batchNumber,
                                             String procName,
                                             String search);
}