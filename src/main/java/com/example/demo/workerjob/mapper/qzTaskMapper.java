package com.example.demo.workerjob.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.workerjob.entity.qzTask;
import com.example.demo.workerjob.model.qzTaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface qzTaskMapper extends BaseMapper<qzTask> {
    //  起重任务清单
    IPage<qzTaskModel> queryQZTaskList(Page<qzTaskModel> page, @Param("searchModel") qzTaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<qzTaskModel> getAlltoExcel(@Param("searchModel") qzTaskModel searchModel);
}
