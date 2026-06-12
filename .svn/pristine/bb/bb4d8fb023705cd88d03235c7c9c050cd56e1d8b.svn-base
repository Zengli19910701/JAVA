package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.BasInventoryModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasInventoryMapper extends BaseMapper<BasInventory> {

    //查询存货分类
    List<BasInventoryCategory> queryInventoryCategoryList();
    //存货档案查询
    IPage<BasInventoryModel> queryInventoryList(Page<BasInventoryModel> page, @Param("idList") List<String> idList, @Param("isSelfMade") Integer isSelfMade, @Param("search") String search);

    List<BasInventoryModel> queryAllInventory(@Param("idList") List<String> idList, @Param("isSelfMade") Integer isSelfMade, @Param("search") String search);

}
