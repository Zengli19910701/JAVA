package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.technology.entity.BomMiddle;
import com.example.demo.technology.model.BomMiddleEntryModel;
import com.example.demo.technology.model.BomMiddleModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BomMiddleMapper extends BaseMapper<BomMiddle> {

    List<BomMiddleModel> queryBomMiddleTreeList(@Param("fprojectname") String fprojectname);

//    List<BOMModel> queryBOMSelfMadeTreeList(@Param("versionId") String versionId);

//    //通过parentId 和 versionId 查询自制件
//    List<BOMModel> queryBomChildList(String parentId, String versionId,List<Integer> isSelfMade);
    //根据BOM ID获取直接下一级子BOM
    IPage<BomMiddleModel> getBOMChildList(Page<BomMiddleModel> page, @Param("search") String search, @Param("fid") String fid);

    //根据BOM ID获取工艺信息
    IPage<BomMiddleEntryModel> getBOMPorcessList(Page<BomMiddleEntryModel> page, @Param("search") String search, @Param("fid") String fid);

}
