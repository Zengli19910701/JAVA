package com.example.demo.aps.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsShiftTemplate;
import com.example.demo.aps.model.ApsShiftTemplateModel;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: jeecg-boot
 * @Date:   2020-09-28
 * @Version: V1.0
 */
public interface ApsShiftTemplateMapper extends BaseMapper<ApsShiftTemplate> {
    IPage<ApsShiftTemplateModel> queryShiftTemplateList(Page<ApsShiftTemplateModel> page, @Param("search") String search);
    List<ApsShiftTemplate> selectApsShiftTemplateList(ApsShiftTemplate apsShiftTemplate);
}
