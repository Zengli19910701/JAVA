package com.example.demo.abnormal.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.abnormal.entity.AbnPersonlist;
import com.example.demo.abnormal.entity.AbnPersonlist;
import com.example.demo.abnormal.model.AbnPersonlistModel;
import com.example.demo.abnormal.model.AbnPersonlistModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface AbnPersonlistService extends IBaseService<AbnPersonlist>  {
    IPage<AbnPersonlistModel> queryAbnPersonlistList(Page<AbnPersonlistModel> page, @Param("search")AbnPersonlistModel search);
    Boolean updateExceById(Map<String,String> param);
}
