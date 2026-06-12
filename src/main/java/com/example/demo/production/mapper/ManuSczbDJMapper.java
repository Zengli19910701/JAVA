package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuSczbDJ;
import com.example.demo.production.model.ManuSczbDJModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ManuSczbDJMapper extends BaseMapper<ManuSczbDJ> {
    //获取生产准备单件列表
    IPage<ManuSczbDJModel> getManuSczbDJList(Page<ManuSczbDJModel> page,
                                               @Param("search") String search, @Param("deptcode") String deptcode);

    //根据派工单号，获取单件齐套分录详细信息
    List<ManuSczbDJModel> getManuDJQTList(@Param("num") String num);

    //根据ERPcode获取库位信息
    String getECardKWByERPcode(@Param("erpcode") String ss);
}
