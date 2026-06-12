package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasDevPeople;
import com.example.demo.aps.model.ApsBasDevPeopleModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApsBasDevPeopleMapper extends BaseMapper<ApsBasDevPeople> {
    //根据设备编号获取绑定人员信息
    IPage<ApsBasDevPeopleModel> getPeopleByDevnum(Page<ApsBasDevPeopleModel> page, @Param("devnum") String devnum);
}
