package com.example.demo.basic.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasRoueteProcess;
import com.example.demo.basic.model.BasRoueteProcessModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasRoueteProcessMapper extends BaseMapper<BasRoueteProcess>
{
    //工艺路线工序信息列表
    IPage<BasRoueteProcessModel> queryBasRoueteProcessList(Page<BasRoueteProcessModel> page,
                                 @Param("search") String search, @Param("routeId") String routeId);

    void sideProcessXHReduceOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void sideProcessXHPlusOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void nowProcessXHReduceOne(@Param("routeDetailId") String routeDetailId);

    void nowProcessXHPlusOne(@Param("routeDetailId") String routeDetailId);

    void largeProcessXHReduceOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void largeProcessXHPlusN(@Param("routeId") String routeId, @Param("sequence") String sequence, @Param("num") String num);

    int findMaxXHByRouteId(@Param("basRouteId") String basDetailId);

    void markEndProcess(@Param("routeId") String routeId,@Param("maxXH") String maxXH);

    void markNoEndProcess(@Param("routeId") String routeId,@Param("maxXH") String maxXH);

    void markMaterial(@Param("routeId") String routeId,@Param("gxId") String gxId,@Param("bl") String bl);
}
