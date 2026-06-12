package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.TecTempChanged;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface TecTempChangedService extends IBaseService<TecTempChanged> {
    boolean addTemporaryTecUpdate(TecTempChanged tecTempChanged);

    List<Map<String,Object>> getFirstDeptname(String userId);
}
