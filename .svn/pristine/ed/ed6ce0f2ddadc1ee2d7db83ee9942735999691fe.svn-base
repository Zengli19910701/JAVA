package com.example.demo.record.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.record.entity.RecordTable;
import com.example.demo.record.model.RecordTableModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RecordTableService extends IBaseService<RecordTable> {
    //  记录表表格清单
    IPage<RecordTableModel> queryRecordTableList(Page<RecordTableModel> page, RecordTableModel searchModel);
}
