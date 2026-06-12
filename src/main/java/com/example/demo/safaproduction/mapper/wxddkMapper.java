package com.example.demo.safaproduction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.safaproduction.entity.wxddk;
import com.example.demo.safaproduction.model.wxddkModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface wxddkMapper extends BaseMapper<wxddk> {
    //  月度危险点打卡信息表
    IPage<wxddkModel> queryWxddkList(Page<wxddkModel> page, @Param("searchModel") wxddkModel searchModel);
    //  导出按条件搜索的所有数据
    List<wxddkModel> getAlltoExcel(@Param("searchModel") wxddkModel searchModel);
}
