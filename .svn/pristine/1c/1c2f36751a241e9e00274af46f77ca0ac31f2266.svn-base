package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300devOpsPlan;
import com.example.demo.LPG3300.model.Lpg3300devOpsPlanModel;
import com.example.demo.LPG3300.service.Lpg3300devOpsPlanService;
import com.example.demo.LPG3300.mapper.Lpg3300devOpsPlanMapper;
import org.springframework.stereotype.Service;

@Service
public class Lpg3300devOpsPlanServiceImpl extends ServiceImpl<Lpg3300devOpsPlanMapper, Lpg3300devOpsPlan>
    implements Lpg3300devOpsPlanService{
    @Override
    public IPage<Lpg3300devOpsPlanModel> getList(Page<Lpg3300devOpsPlanModel> page, String stime, String etime){
        return baseMapper.getList(page,stime,etime);
    }

}




