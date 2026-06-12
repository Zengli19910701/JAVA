package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasRouteMaterial;
import com.example.demo.basic.model.BasRouteMaterialModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasRouteMaterialMapper extends BaseMapper<BasRouteMaterial>
{
    //根据工艺路线ID和工序ID查询备料清单
    List<BasRouteMaterialModel> queryBasRouteMaterialList(
            @Param("routeId") String routeId,@Param("gxid") String gxid);
}
