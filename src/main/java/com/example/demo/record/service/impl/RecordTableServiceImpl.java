package com.example.demo.record.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.record.entity.RecordTable;
import com.example.demo.record.mapper.RecordTableMapper;
import com.example.demo.record.model.RecordTableModel;
import com.example.demo.record.service.RecordTableService;
import org.springframework.stereotype.Service;

@Service
public class RecordTableServiceImpl extends BaseServiceImpl<RecordTableMapper, RecordTable> implements RecordTableService {
    //  记录表表格清单
    public IPage<RecordTableModel> queryRecordTableList(Page<RecordTableModel> page, RecordTableModel searchModel){
        return baseMapper.queryRecordTableList(page, searchModel);
    }
}
