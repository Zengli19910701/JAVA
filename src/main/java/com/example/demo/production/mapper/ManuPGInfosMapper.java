package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuPGInfos;
import com.example.demo.production.model.ManuPGInfosModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ManuPGInfosMapper extends BaseMapper<ManuPGInfos> {
    //获取派工单详细信息
    IPage<ManuPGInfosModel> getManuPGInfos(Page<ManuPGInfosModel> page, @Param("num") String num);

    //根据派工单号，获取派工单分录详细信息
    List<ManuPGInfosModel> getPGInfosByNum(@Param("num") String num);
}
