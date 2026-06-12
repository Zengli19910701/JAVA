package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.model.BasDevPeopleModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasDevPeopleMapper extends BaseMapper<BasDevPeople> {
    //根据设备编号获取绑定人员信息
    IPage<BasDevPeopleModel> getPeopleByDevnum(Page<BasDevPeopleModel> page, @Param("devnum") String devnum);
}
