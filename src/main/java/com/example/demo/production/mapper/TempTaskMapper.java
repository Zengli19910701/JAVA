package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.TempTask;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TempTaskMapper extends BaseMapper<TempTask> {
}
