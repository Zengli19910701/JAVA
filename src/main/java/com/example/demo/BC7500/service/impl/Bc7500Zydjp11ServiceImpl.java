package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500Zydjp11;
import com.example.demo.BC7500.mapper.Bc7500Zydjp11Mapper;
import com.example.demo.BC7500.service.Bc7500Zydjp11Service;
import org.springframework.stereotype.Service;

@Service
public class Bc7500Zydjp11ServiceImpl extends ServiceImpl<Bc7500Zydjp11Mapper, Bc7500Zydjp11>
    implements Bc7500Zydjp11Service{
    @Override
    public IPage<Bc7500Zydjp11> getHistoryList(Page<Bc7500Zydjp11> page, String stime, String etime){
        return baseMapper.getHistoryList(page,stime,etime);
    }

}




