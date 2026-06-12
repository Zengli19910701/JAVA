package com.example.demo.aps.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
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
public interface ApsDhtMapper extends BaseMapper<ApsDht> {
    void InsertShipJson(ApsDht apsDht);
    List<HashMap<String,Object>> SaveShowList( );
    void  updateWipPlan(HashMap<String,Object> map);
}
