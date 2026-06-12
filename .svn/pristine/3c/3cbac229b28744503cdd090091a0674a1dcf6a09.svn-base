package com.example.demo.abnormal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.abnormal.entity.AbnManagement;
import com.example.demo.abnormal.model.AbnManagementModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface AbnManagementMapper extends BaseMapper<AbnManagement> {

    IPage<AbnManagementModel> queryAbnManagementList(Page<AbnManagementModel> page, @Param("search") AbnManagementModel search);

    Boolean updateExceById(Map<String, String> param);

    List<Map<String, Object>> getaTypedata(@Param("aType") String aType);

    List<AbnManagementModel> querygetfname(String department);

    Map<String, Object> getmap(@Param("sbbm") String sbbm);


}
