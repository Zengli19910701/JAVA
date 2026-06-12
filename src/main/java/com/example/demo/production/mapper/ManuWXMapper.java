package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuWX;
import com.example.demo.production.model.ManuWXModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ManuWXMapper extends BaseMapper<ManuWX> {
    //获取发起的外协申请单列表默认升序
    IPage<ManuWXModel> getManuWXList(Page<ManuWXModel> page, @Param("search") String search,
                                     @Param("deptcode") String deptcode);

    //查询所有外协申请列表默认升序
    IPage<ManuWXModel> getAllManuWXList(Page<ManuWXModel> page, @Param("search") String search);
}
