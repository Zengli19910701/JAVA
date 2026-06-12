package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.BydocList;
import com.example.demo.device.model.BydocListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BydocListMapper extends BaseMapper<BydocList> {

    //  设备保养资料
    IPage<BydocListModel> queryBydocList(Page<BydocListModel> page, @Param("gdzcbh") String gdzcbh, @Param("search") String search);

}
