package com.example.demo.abnormal.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.abnormal.entity.AbnManagement;
import com.example.demo.abnormal.model.AbnManagementModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface AbnManagementService extends IBaseService<AbnManagement> {
    IPage<AbnManagementModel> queryAbnManagementList(Page<AbnManagementModel> page, @Param("search") AbnManagementModel search);

    Boolean updateExceById(Map<String, String> param);

    List<Map<String, Object>> getaTypedata(String aType);

    List<AbnManagementModel> querygetfname(String department);

    Map<String, Object> getmap(@Param("sbbm") String sbbm);
}
