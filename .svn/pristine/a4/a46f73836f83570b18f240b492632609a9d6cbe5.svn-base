package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.FadocList;
import com.example.demo.device.model.FadocListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface FadocListMapper extends BaseMapper<FadocList> {

    //  设备出厂随机资料
    IPage<FadocListModel> queryFadocList(Page<FadocListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
