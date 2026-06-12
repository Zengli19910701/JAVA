package com.example.demo.aps.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.model.ApsDhtModel;
import com.example.demo.aps.model.ApsScProductionOrderModel;
import com.example.demo.aps.model.WipTaskGantModel;
import com.example.demo.basic.entity.Team;
import org.apache.ibatis.annotations.Param;


import java.util.HashMap;
import java.util.List;

/**
 * @Description: aps_planed
 * @Author: jeecg-boot
 * @Date:   2020-03-06
 * @Version: V1.0
 */
public interface IApsScProductionOrderModelService extends IService<ApsScProductionOrderModel> {

        public List<ApsScProductionOrderModel> queryApsProducionOrder();


        List<HashMap<String,String>>  getOrderDate(String orderid);

        List<ApsDhtModel>   getDhtModel();
        List<WipTaskGantModel>  getRouteByBom(int pcStateFlag);
        Boolean teamEmptySelect();
        void insertTeamEmpty(Team team);

}
