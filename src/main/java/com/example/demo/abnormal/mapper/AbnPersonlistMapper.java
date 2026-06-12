package com.example.demo.abnormal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.abnormal.entity.AbnPersonlist;
import com.example.demo.abnormal.model.AbnPersonlistModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface AbnPersonlistMapper extends BaseMapper<AbnPersonlist>{
    IPage<AbnPersonlistModel> queryAbnPersonlistList(Page<AbnPersonlistModel> page, @Param("search") AbnPersonlistModel search);
    Boolean updateExceById(Map<String,String> param);

}
