package com.example.demo.record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.record.entity.RecordMain;
import com.example.demo.record.model.RecordMainModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RecordMainService extends IBaseService<RecordMain> {
    //  记录表清单
    IPage<RecordMainModel> queryRecordMainList(Page<RecordMainModel> page, RecordMainModel searchModel);
    //  记录模板清单
    IPage<RecordMainModel> queryRecordList(Page<RecordMainModel> page, RecordMainModel searchModel);
}
