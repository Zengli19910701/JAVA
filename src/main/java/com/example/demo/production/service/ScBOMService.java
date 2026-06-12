package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ScBOM;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface ScBOMService extends IBaseService<ScBOM> {
    //更新BOM节点信息 （主计划排程）
    void updateBOMInfoById(Map<String, Object> map);

}