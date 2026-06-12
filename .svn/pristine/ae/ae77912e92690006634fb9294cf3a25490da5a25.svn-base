package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.GjjList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.GjjListModel;
import com.example.demo.device.model.YlghListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GjjListMapper extends BaseMapper<GjjList> {

    //  设备随机工具表
    IPage<GjjListModel> queryGjjList(Page<GjjListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
