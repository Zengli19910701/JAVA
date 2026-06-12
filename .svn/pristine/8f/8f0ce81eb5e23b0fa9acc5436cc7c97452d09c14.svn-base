package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasShift;
import com.example.demo.aps.model.ApsBasShiftModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApsBasShiftMapper extends BaseMapper<ApsBasShift> {
    //  项目信息列表
    IPage<ApsBasShiftModel> queryApsBasShiftList(Page<ApsBasShiftModel> page, @Param("search") String search);

}
