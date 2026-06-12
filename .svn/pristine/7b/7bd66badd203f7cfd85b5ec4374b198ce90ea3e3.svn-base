package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.CtwojdHead;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.CtwojdHeadModel;
import com.example.demo.device.model.YlghListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CtwojdHeadMapper extends BaseMapper<CtwojdHead> {

    //  设备二级保养精度检验-表头
    IPage<CtwojdHeadModel> queryCtwojdHead(Page<CtwojdHeadModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
