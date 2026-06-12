package com.example.demo.safaproduction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.safaproduction.entity.yhd;
import com.example.demo.safaproduction.model.yhdModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface yhdMapper extends BaseMapper<yhd> {
    //  月度隐患点信息表
    IPage<yhdModel> queryYhdList(Page<yhdModel> page, @Param("searchModel") yhdModel searchModel);
    //  导出按条件搜索的所有数据
    List<yhdModel> getAlltoExcel(@Param("searchModel") yhdModel searchModel);
    //  导出按条件搜索的无照片的所有数据
    List<yhdModel> getWZPtoExcel(@Param("searchModel") yhdModel searchModel);
}
