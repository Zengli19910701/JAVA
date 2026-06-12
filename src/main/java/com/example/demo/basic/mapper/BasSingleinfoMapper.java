package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.model.BasSingleinfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface BasSingleinfoMapper extends BaseMapper<BasSingleinfo> {
    //  单件信息列表
    IPage<BasSingleinfoModel> querySingleinfoList(Page<BasSingleinfoModel> page, @Param("search") String search);

    //查询单件信息对应的报检数据
    List<Map<String, Object>> getCheckListByLaid(@Param("laId") String laid);

    // 工序单件报检数量
    int getSingleCheckedCount(@Param("laId") String laId);

}
