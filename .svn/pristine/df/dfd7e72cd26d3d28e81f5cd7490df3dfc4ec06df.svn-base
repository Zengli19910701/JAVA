package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.model.InspectionStandardModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InspectionStandardMapper extends BaseMapper<InspectionStandard> {

    //检验标准 的列表
    IPage<InspectionStandardModel> queryInspectionStandardList(Page<InspectionStandardModel> page, @Param("idList") List<String> idList, @Param("inspectionFlagList") List<String> inspectionFlagList, @Param("search") String search);

    InspectionStandardModel findInspectionStandardInfo(String id);

}
