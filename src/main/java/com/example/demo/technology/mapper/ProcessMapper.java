package com.example.demo.technology.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.ManuProcess;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Description:
 * @Author: xdd
 * @Date: 2023-07-3
 * @Version: V1.0
 */
public interface ProcessMapper extends BaseMapper<ManuProcess> {

    Boolean insertLavori(Map<String, String> map);

    List<Map<String,String>> getLaid(Map<String, String> map);

    List<Map<String,String>> getManuOrderData(Map<String, String> map);

    List<Map<String,Object>> getEquiMissionData(@Param("laId") String laId);

    List<Map<String,Object>> getEquiAbnorData(@Param("id") String id);

    List<Map<String,String>> getManuOrderNum(Map<String, String> map);

}