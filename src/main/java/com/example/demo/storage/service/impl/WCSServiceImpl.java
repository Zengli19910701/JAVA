package com.example.demo.storage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.WCSMapper;
import com.example.demo.storage.model.kniftoolsModel;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.service.WCSService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@DS("slave_3")
public class WCSServiceImpl extends BaseServiceImpl<WCSMapper, materialIn> implements WCSService {

    @Override
    public int inswcs(@Param("bh") String bh, @Param("nowdate") String nowdate,
                      @Param("OrderWms") String OrderWms) {
        return baseMapper.inswcs(bh, nowdate, OrderWms);
    }



}