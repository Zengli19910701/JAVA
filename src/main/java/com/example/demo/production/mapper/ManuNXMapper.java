package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuNX;
import com.example.demo.production.model.ManuNXModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ManuNXMapper extends BaseMapper<ManuNX> {
    //获取发起的内协申请单列表
    IPage<ManuNXModel> getManuNXList(Page<ManuNXModel> page, @Param("search") String search, @Param("deptcode") String deptcode);

    //获取接收的内协申请单列表
    IPage<ManuNXModel> getManuNXEDList(Page<ManuNXModel> page, @Param("search") String search, @Param("deptcode") String deptcode);
}
