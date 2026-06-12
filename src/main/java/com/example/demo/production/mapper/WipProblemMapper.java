package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.model.WipProblemModel;
import com.example.demo.station.entity.WipProblem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WipProblemMapper extends BaseMapper<WipProblem> {
    //  问题反馈列表
    IPage<WipProblemModel> queryProblemList(Page<WipProblemModel> page, @Param("stateFlag") String stateFlag, @Param("search") String search);

}
