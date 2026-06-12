package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.WxjlList;
import com.example.demo.device.model.WxjlListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WxjlListMapper extends BaseMapper<WxjlList> {

    //  设备维修记录
    IPage<WxjlListModel> queryWxjlList(Page<WxjlListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
