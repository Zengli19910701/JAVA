package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.Workshop;
import com.example.demo.basic.model.WorkshopNoAndNameModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface WorkshopService extends IBaseService<Workshop> {

    //  车间信息列表
    List<Map<String,Object>> SelectRealWorkShopList();
    IPage<Workshop> queryWorkshopList(IPage<?> page, String search);

    // 车间编码名称，用于二级界面下拉框
    List<WorkshopNoAndNameModel> queryWorkshopIdAndName();
}