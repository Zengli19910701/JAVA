package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.model.BOMModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BOMMapper extends BaseMapper<BOM> {
    List<BOMModel> queryBOMTreeList(@Param("versionId") String versionId);

    List<BOMModel> queryBOMSelfMadeTreeList(@Param("versionId") String versionId);

    //通过parentId 和 versionId 查询自制件
    List<BOMModel> queryBomChildList(String parentId, String versionId,List<Integer> isSelfMade);

    //获取工号名称
    List<String> queryProjectList(@Param("queryString") String queryString);

}
