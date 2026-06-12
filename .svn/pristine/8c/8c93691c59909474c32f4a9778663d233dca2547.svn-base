package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.YlghListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface YlghListMapper extends BaseMapper<YlghList> {

    //  设备油料更换记录
    IPage<YlghListModel> queryYlghList(Page<YlghListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
