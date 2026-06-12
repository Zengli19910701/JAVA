package com.example.demo.erp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.erp.entity.HandlQR;
import com.example.demo.erp.model.HandlQRModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface HandlQRMapper extends BaseMapper<HandlQR> {
    IPage<HandlQRModel> getHandlQRList(Page<HandlQRModel> page, @Param("search") String search);
}
