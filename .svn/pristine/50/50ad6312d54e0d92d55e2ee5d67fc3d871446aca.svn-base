package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.SbfjList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.SbfjListModel;
import com.example.demo.device.model.YlghListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SbfjListMapper extends BaseMapper<SbfjList> {

    //  设备附件更换记录
    IPage<SbfjListModel> querySbfjList(Page<SbfjListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
