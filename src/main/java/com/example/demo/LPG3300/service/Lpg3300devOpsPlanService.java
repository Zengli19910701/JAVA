package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.entity.Lpg3300devOpsPlan;
import com.example.demo.LPG3300.model.Lpg3300devOpsPlanModel;

import javax.transaction.Transactional;

/**
* @author admin
* @description 针对表【LPG3300DEV_OPS_PLAN】的数据库操作Service
* @createDate 2024-07-25 16:29:49
*/
@Transactional
public interface Lpg3300devOpsPlanService extends IService<Lpg3300devOpsPlan> {

    IPage<Lpg3300devOpsPlanModel> getList(Page<Lpg3300devOpsPlanModel> page, String stime, String etime);
}
