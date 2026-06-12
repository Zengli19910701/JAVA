package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.model.TecInspectionModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface TecInspectionBindService extends IBaseService<TecInspectionBind> {
    List<TecInspectionModel> queryInspectionStandardByTecRouteId(String tecRouteId);

}