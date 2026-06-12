package com.example.demo.technology.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.mapper.TecInspectionBindMapper;
import com.example.demo.technology.model.TecInspectionModel;
import com.example.demo.technology.service.TecInspectionBindService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TecInspectionBindServiceImpl extends BaseServiceImpl<TecInspectionBindMapper, TecInspectionBind> implements TecInspectionBindService {
    public List<TecInspectionModel> queryInspectionStandardByTecRouteId(String tecRouteId) {
        return baseMapper.queryInspectionStandardByTecRouteId(tecRouteId);
    }

}