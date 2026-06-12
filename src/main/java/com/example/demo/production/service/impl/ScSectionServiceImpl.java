package com.example.demo.production.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ScSection;
import com.example.demo.production.mapper.ScSectionMapper;
import com.example.demo.production.model.ScSectionModel;
import com.example.demo.production.service.ScSectionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScSectionServiceImpl extends BaseServiceImpl<ScSectionMapper, ScSection> implements ScSectionService {

    public List<String> querySectionIdListByWorkOrderId(String workOrderId) {
        return baseMapper.querySectionIdListByWorkOrderId(workOrderId);
    }

    public List<ScSectionModel> querySectionListByWorkOrderId(String workOrderId) {
        List<ScSectionModel> scSectionList = baseMapper.querySectionListByWorkOrderId(workOrderId);
        return scSectionList;
    }


}