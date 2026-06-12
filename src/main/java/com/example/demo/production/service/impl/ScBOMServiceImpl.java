package com.example.demo.production.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ScBOM;
import com.example.demo.production.mapper.ScBOMMapper;
import com.example.demo.production.service.ScBOMService;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ScBOMServiceImpl extends BaseServiceImpl<ScBOMMapper, ScBOM> implements ScBOMService {

    @Autowired
    BOMService bomService;
    @Autowired
    ScBOMService scBOMService;


    public void updateBOMInfoById(Map<String, Object> map) {
        baseMapper.updateBOMInfoById(map);
    }

}