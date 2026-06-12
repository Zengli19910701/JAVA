package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.ApsShiftTemplate;
import com.example.demo.aps.model.ApsShiftTemplateModel;

import java.util.HashMap;
import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: jeecg-boot
 * @Date:   2020-09-28
 * @Version: V1.0
 */
public interface IApsShiftTemplateService extends IService<ApsShiftTemplate> {

    IPage<ApsShiftTemplateModel> queryShiftTemplateList(Page<ApsShiftTemplateModel> page, String search);

    List<ApsShiftTemplate> selectApsShiftTemplateList(ApsShiftTemplate apsShiftTemplate);
}
