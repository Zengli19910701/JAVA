package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.check.entity.InspectionStandardItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface InspectionStandardItemMapper extends BaseMapper<InspectionStandardItem> {
    //  检验记录项列表
    List<InspectionStandardItem> queryInspectionStandardItemList(Map<String, Object> map);
}
