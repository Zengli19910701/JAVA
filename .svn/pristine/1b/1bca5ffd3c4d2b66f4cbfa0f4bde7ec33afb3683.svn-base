package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.CheckedHead;
import com.example.demo.device.model.CheckedHeadModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CheckedHeadMapper extends BaseMapper<CheckedHead> {

    //  设备保养信息表头
    IPage<CheckedHeadModel> queryCheckedHead(Page<CheckedHeadModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
