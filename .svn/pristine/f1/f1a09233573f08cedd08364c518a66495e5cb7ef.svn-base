package com.example.demo.record.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.record.entity.RecordMain;
import com.example.demo.record.model.RecordMainModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RecordMainMapper extends BaseMapper<RecordMain> {
    //  记录表清单
    IPage<RecordMainModel> queryRecordMainList(Page<RecordMainModel> page, @Param("searchModel") RecordMainModel searchModel);
    //  记录模板清单
    IPage<RecordMainModel> queryRecordList(Page<RecordMainModel> page, @Param("searchModel") RecordMainModel searchModel);
}
