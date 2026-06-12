package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasMaterialGroup;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface BasMaterialGroupMapper extends BaseMapper<BasMaterialGroup> {
        //查询物料分类
        List<BasMaterialGroup> queryMaterialGroupList();

        //物料分类：按level查询显示数据
        List<BasMaterialGroup> queryMaterialGroupListLevel(String flevel);
        //物料分类：按fparentid查询显示数据
        List<BasMaterialGroup> queryMaterialGroupListFparentid(String fparentid);
}
