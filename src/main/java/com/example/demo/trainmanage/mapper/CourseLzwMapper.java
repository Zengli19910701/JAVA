package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.trainmanage.entity.CourseLzw;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.transaction.annotation.Transactional;

@Mapper
public interface CourseLzwMapper extends BaseMapper<CourseLzw> {
}
