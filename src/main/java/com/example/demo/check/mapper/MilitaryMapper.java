package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.check.entity.Military;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MilitaryMapper extends BaseMapper<Military> {
    IPage<Military> queryMilitaryList(Page<Military> page, List<String> idList, String search);

    Military getMilitaryInfo(String id);

}
