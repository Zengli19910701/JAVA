package com.example.demo.record.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.record.entity.RecordMain;
import com.example.demo.record.mapper.RecordMainMapper;
import com.example.demo.record.model.RecordMainModel;
import com.example.demo.record.service.RecordMainService;
import org.springframework.stereotype.Service;

@Service
public class RecordMainServiceImpl extends BaseServiceImpl<RecordMainMapper, RecordMain> implements RecordMainService {
    //  记录表清单
    public IPage<RecordMainModel> queryRecordMainList(Page<RecordMainModel> page, RecordMainModel searchModel){
        return baseMapper.queryRecordMainList(page, searchModel);
    }
    //  记录模板清单
    public IPage<RecordMainModel> queryRecordList(Page<RecordMainModel> page, RecordMainModel searchModel){
        return baseMapper.queryRecordList(page, searchModel);
    }
}
