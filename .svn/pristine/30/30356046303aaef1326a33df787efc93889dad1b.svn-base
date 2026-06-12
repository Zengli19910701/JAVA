package com.example.demo.technology.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.technology.mapper.ProcessMapper;
import com.example.demo.technology.service.ProcessService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public class ProcessServiceImpl extends BaseServiceImpl<ProcessMapper, ManuProcess> implements ProcessService {

    @Override
    public Boolean insertLavori(Map<String,String> param) {
        return baseMapper.insertLavori(param);
    }

    @Override
    public List<Map<String,String>> getLaid(Map<String,String> param) {
        return baseMapper.getLaid(param);
    }

    @Override
    public List<Map<String,String>> getManuOrderData(Map<String,String> param) {
        return baseMapper.getManuOrderData(param);
    }

    @Override
    public List<Map<String,Object>> getEquiMissionData(String laId) {
        return baseMapper.getEquiMissionData(laId);
    }

    @Override
    public List<Map<String,Object>> getEquiAbnorData(String id) {
        return baseMapper.getEquiAbnorData(id);
    }

    @Override
    public List<Map<String,String>> getManuOrderNum(Map<String,String> param) {

        return baseMapper.getManuOrderNum(param);

    }

}
