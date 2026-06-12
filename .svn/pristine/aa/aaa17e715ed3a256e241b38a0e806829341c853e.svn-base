package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.kniftoolsModel;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialSerchModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WCSMapper extends BaseMapper<materialIn> {

    int inswcs(@Param("bh") String bh, @Param("nowdate") String nowdate,
               @Param("OrderWms") String OrderWms);


}
