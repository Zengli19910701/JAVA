package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.basic.entity.Workshop;
import com.example.demo.basic.model.WorkshopNoAndNameModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WorkshopMapper extends BaseMapper<Workshop> {

    //  车间信息列表
    List<Map<String, Object>> SelectRealWorkShopList();

    IPage<Workshop> queryWorkshopList(IPage<?> page, @Param("search") String search);

    // 车间编码名称，用于二级界面下拉框
    List<WorkshopNoAndNameModel> queryWorkshopNoAndName();
}
