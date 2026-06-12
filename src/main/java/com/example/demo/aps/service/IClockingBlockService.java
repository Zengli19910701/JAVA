package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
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
public interface IClockingBlockService extends IService<ClockingBlock> {

    List<ClockingBlockModel> queryClockingBlockByTemId( @Param("shiftTemplateId") String shiftTemplateId);
}
