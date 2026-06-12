package com.example.demo.aps.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.ApsDht;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: jeecg-boot
 * @Date:   2020-09-28
 * @Version: V1.0
 */
public interface IApsDhtService extends IService<ApsDht> {
    void InsertShipJson(ApsDht apsDht);
    List<HashMap<String,Object>> SaveShowList();
    void  updateWipPlan(HashMap<String,Object> map);
}
