package com.example.demo.technology.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.technology.model.TechnologyManagementProcessModel;

import java.util.List;

/**
 * @Description: 工艺编制  BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
public interface ITechnologyManagementService extends IService<TechnologyManagementProcessModel> {


    List<TechnologyManagementProcessModel> selectTec(String boomId);

}


