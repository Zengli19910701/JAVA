package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.technology.entity.LaFafm;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;
import org.w3c.dom.Element;

import java.util.List;
import java.util.Map;

@Transactional
public interface ProcessService extends IBaseService<ManuProcess> {

    Boolean insertLavori(Map<String, String> map);

    List<Map<String,String>> getLaid(Map<String, String> map);

    List<Map<String,String>> getManuOrderData(Map<String, String> map);

    List<Map<String,Object>> getEquiMissionData(@Param("laId") String laId);

    List<Map<String,Object>> getEquiAbnorData(@Param("id") String id);

    List<Map<String,String>> getManuOrderNum(Map<String, String> map);

}
