package com.example.demo.basic.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasRouteInfo;
import com.example.demo.basic.model.BasRouteInfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BasRouteInfoMapper extends BaseMapper<BasRouteInfo>
{
    //查询工艺路线
    List<BasRouteInfo> queryRouteTreeList();
    //工艺路线信息列表
    IPage<BasRouteInfoModel> queryBasRouteInfoList(Page<BasRouteInfoModel> page, @Param("search") String search);
}
