package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.entity.ClockingBlock;
import com.example.demo.aps.mapper.ClockingBlockMapper;
import com.example.demo.aps.model.ClockingBlockModel;
import com.example.demo.aps.service.IClockingBlockService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: YANGKAIYUE
 * @Date:   2020-09-28
 * @Version: V1.0
 */
@Service

public class ClockingBlockImpl extends ServiceImpl<ClockingBlockMapper, ClockingBlock> implements IClockingBlockService {

    public List<ClockingBlockModel> queryClockingBlockByTemId(String shiftTemplateId){
        return baseMapper.queryClockingBlockByTemId(shiftTemplateId);
    };
}
