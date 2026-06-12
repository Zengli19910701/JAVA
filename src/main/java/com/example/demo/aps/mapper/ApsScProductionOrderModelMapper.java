package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.aps.model.ApsDhtModel;
import com.example.demo.aps.model.ApsScProductionOrderModel;
import com.example.demo.aps.model.WipTaskGantModel;
import com.example.demo.basic.entity.Team;
import org.apache.ibatis.annotations.Param;


import java.util.HashMap;
import java.util.List;

/**
 * @Description: aps_ability
 * @Author: jeecg-boot
 * @Date:   2020-03-06
 * @Version: V1.0
 */
public interface ApsScProductionOrderModelMapper extends BaseMapper<ApsScProductionOrderModel> {

    List<ApsScProductionOrderModel> queryApsProducionOrder();


    List<HashMap<String,String>>  getOrderDate(String orderid);
    List<ApsDhtModel>   getDhtModel();
    List<WipTaskGantModel>  getRouteByBom(@Param("pcStateFlag") int pcStateFlag);
    Boolean teamEmptySelect();
    void insertTeamEmpty(@Param("team")Team team);

}
