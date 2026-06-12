package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500DevOpsPlan;
import com.example.demo.BC7500.mapper.Bc7500DevOpsPlanMapper;
import com.example.demo.BC7500.model.Bc7500DevOpsPlanModel;
import com.example.demo.BC7500.service.Bc7500DevOpsPlanService;
import org.springframework.stereotype.Service;

@Service
public class Bc7500DevOpsPlanServiceImpl extends ServiceImpl<Bc7500DevOpsPlanMapper, Bc7500DevOpsPlan>
    implements Bc7500DevOpsPlanService{
    @Override
    public IPage<Bc7500DevOpsPlanModel> getList(Page<Bc7500DevOpsPlanModel> page, String stime, String etime){
        return baseMapper.getList(page,stime,etime);
    }

}




