package com.example.demo.equipmentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.equipmentmanage.entity.xtjs;
import com.example.demo.equipmentmanage.model.xtjsModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface xtjsMapper extends BaseMapper<xtjs> {
    //  系统计算的上月工时统计信息
    IPage<xtjsModel> queryXTJSList(Page<xtjsModel> page, @Param("searchModel") xtjsModel search);
}
