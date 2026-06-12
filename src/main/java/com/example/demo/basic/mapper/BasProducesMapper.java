package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasProduces;
import com.example.demo.basic.model.BasProducesModel;
import org.apache.ibatis.annotations.Param;

public interface BasProducesMapper extends BaseMapper<BasProduces> {
    //  设备信息列表
    IPage<BasProducesModel> queryProducesList(Page<BasProducesModel> page, @Param("search") String search);
}
