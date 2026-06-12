package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.check.entity.Unqualified;
import com.example.demo.check.model.UnqualifiedModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UnqualifiedMapper extends BaseMapper<Unqualified> {
    //  不合格品审理列表
    IPage<UnqualifiedModel> queryUnqualifiedList(Page<UnqualifiedModel> page, @Param("stateFlag") Integer stateFlag, @Param("search") String search);
}
