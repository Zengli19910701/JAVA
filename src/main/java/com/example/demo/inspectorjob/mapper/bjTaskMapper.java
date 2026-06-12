package com.example.demo.inspectorjob.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.inspectorjob.entity.bjTask;
import com.example.demo.inspectorjob.model.bjTaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface bjTaskMapper extends BaseMapper<bjTask> {
    //  报检任务清单
    IPage<bjTaskModel> queryBJTaskList(Page<bjTaskModel> page, @Param("searchModel") bjTaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<bjTaskModel> getAlltoExcel(@Param("searchModel") bjTaskModel searchModel);
}
