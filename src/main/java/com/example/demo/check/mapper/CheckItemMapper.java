package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.check.entity.CheckItem;
import com.example.demo.check.model.CheckItemModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CheckItemMapper extends BaseMapper<CheckItem> {

    //Check_Item 的列表
    IPage<CheckItemModel> queryCheckItemList(IPage<?> page, @Param("idList") List<String> idList, @Param("search") String search);

    CheckItemModel getCheckItemInfo(String id);

}
