package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBom;
import com.example.demo.aps.model.ApsBomEntryModel;
import com.example.demo.aps.model.ApsBomModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApsBomMapper extends BaseMapper<ApsBom> {
    List<ApsBomModel> queryBomMiddleTreeList(@Param("fprojectid") String fprojectid);
//    List<ApsBomModel> queryBomMiddleTreeList(@Param("fprojectid") String fprojectid);
    List<String> QueryDistProject();

    //根据BOM ID获取直接下一级子BOM
    IPage<ApsBomModel> getBOMChildList(Page<ApsBomModel> page, @Param("search") String search, @Param("fid") String fid);

    //根据BOM ID获取工艺信息
    IPage<ApsBomEntryModel> getBOMPorcessList(Page<ApsBomEntryModel> page, @Param("search") String search, @Param("fid") String fid);
}
