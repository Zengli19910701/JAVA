package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500Zydjp21;
import com.example.demo.BC7500.mapper.Bc7500Zydjp21Mapper;
import com.example.demo.BC7500.service.Bc7500Zydjp21Service;
import org.springframework.stereotype.Service;

@Service
public class Bc7500Zydjp21ServiceImpl extends ServiceImpl<Bc7500Zydjp21Mapper, Bc7500Zydjp21>
    implements Bc7500Zydjp21Service{
    @Override
    public IPage<Bc7500Zydjp21> getHistoryList(Page<Bc7500Zydjp21> page, String stime, String etime){
        return baseMapper.getHistoryList(page,stime,etime);
    }

}




