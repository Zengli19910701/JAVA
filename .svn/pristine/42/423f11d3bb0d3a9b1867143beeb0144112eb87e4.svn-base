package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.entity.ApsShiftTemplate;
import com.example.demo.aps.mapper.ApsShiftTemplateMapper;
import com.example.demo.aps.model.ApsShiftTemplateModel;
import com.example.demo.aps.service.IApsShiftTemplateService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: YANGKAIYUE
 * @Date:   2020-09-28
 * @Version: V1.0
 */
@Service

public class ApsShiftTemplateImpl extends ServiceImpl<ApsShiftTemplateMapper, ApsShiftTemplate> implements IApsShiftTemplateService {

    public IPage<ApsShiftTemplateModel> queryShiftTemplateList(Page<ApsShiftTemplateModel> page, String search){
        return baseMapper.queryShiftTemplateList(page,search);
    };

    public List<ApsShiftTemplate> selectApsShiftTemplateList(ApsShiftTemplate apsShiftTemplate)
    {
        return baseMapper.selectApsShiftTemplateList(apsShiftTemplate);
    }

}
