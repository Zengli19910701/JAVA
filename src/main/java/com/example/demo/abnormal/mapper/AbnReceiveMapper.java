package com.example.demo.abnormal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.abnormal.entity.AbnReceive;
import com.example.demo.abnormal.model.AbnReceiveModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface AbnReceiveMapper extends BaseMapper<AbnReceive>{
    IPage<AbnReceiveModel> queryAbnReceiveList(Page<AbnReceiveModel> page, @Param("search") AbnReceiveModel search);
    Boolean updateExceById(Map<String,String> param);
}
