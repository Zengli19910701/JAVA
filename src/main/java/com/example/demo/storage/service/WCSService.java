package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.kniftoolsModel;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialSerchModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface WCSService extends IBaseService<materialIn> {

    int inswcs(@Param("bh") String bh, @Param("nowdate") String nowdate,
               @Param("OrderWms") String OrderWms);


}