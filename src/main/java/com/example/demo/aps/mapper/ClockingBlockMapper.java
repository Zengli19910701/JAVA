package com.example.demo.aps.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ClockingBlock;
import com.example.demo.aps.model.ClockingBlockModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: jeecg-boot
 * @Date:   2020-09-28
 * @Version: V1.0
 */
public interface ClockingBlockMapper extends BaseMapper<ClockingBlock> {
    List<ClockingBlockModel> queryClockingBlockByTemId(@Param("shiftTemplateId") String shiftTemplateId);
}
