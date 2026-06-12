package com.example.demo.abnormal.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.abnormal.entity.AbnManagement;
import com.example.demo.abnormal.mapper.AbnManagementMapper;
import com.example.demo.abnormal.model.AbnManagementModel;
import com.example.demo.abnormal.service.AbnManagementService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AbnManagementServiceImpl extends BaseServiceImpl<AbnManagementMapper, AbnManagement> implements AbnManagementService {

    public IPage<AbnManagementModel> queryAbnManagementList(Page<AbnManagementModel> page, AbnManagementModel search) {
        return baseMapper.queryAbnManagementList(page, search);
    }

    public Boolean updateExceById(Map<String, String> param) {
        return baseMapper.updateExceById(param);
    }

    public List<Map<String, Object>> getaTypedata(String aType) {

        return baseMapper.getaTypedata(aType);

    }

    public List<AbnManagementModel> querygetfname(String department) {
        return baseMapper.querygetfname(department);
    }

    public Map<String, Object> getmap(String sbbm) {
        return baseMapper.getmap(sbbm);
    }
}
