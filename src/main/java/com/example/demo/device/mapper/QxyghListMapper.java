package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.QxyghList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.QxyghListModel;
import com.example.demo.device.model.YlghListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface QxyghListMapper extends BaseMapper<QxyghList> {

    //切削液更换记录
    IPage<QxyghListModel> queryQxyghList(Page<QxyghListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
