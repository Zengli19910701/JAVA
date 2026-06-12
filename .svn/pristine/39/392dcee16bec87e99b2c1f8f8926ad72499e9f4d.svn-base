package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.check.entity.InspectionSheet;
import com.example.demo.check.entity.InspectionSheetItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InspectionSheetMapper extends BaseMapper<InspectionSheet> {
    IPage<InspectionSheet> queryInspectionSheetList(Page<InspectionSheet> page, @Param("search") String search);

}
