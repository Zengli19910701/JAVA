package com.example.demo.record.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.record.entity.RecordTable;
import com.example.demo.record.model.RecordTableModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RecordTableMapper extends BaseMapper<RecordTable> {
    //  记录表表格清单
    IPage<RecordTableModel> queryRecordTableList(Page<RecordTableModel> page, @Param("searchModel") RecordTableModel searchModel);
}
