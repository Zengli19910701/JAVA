package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.Maintain;
import com.example.demo.device.model.MaintainModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MaintainMapper extends BaseMapper<Maintain> {

    //  巡检信息列表
    IPage<MaintainModel> queryMaintainList(Page<MaintainModel> page, @Param("deviceId") String deviceId, @Param("search") String search);

}
