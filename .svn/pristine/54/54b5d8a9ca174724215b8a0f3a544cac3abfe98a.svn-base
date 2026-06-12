package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300djzt02;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt02Model;
import com.example.demo.LPG3300.service.Lpg3300djzt02Service;
import com.example.demo.LPG3300.mapper.Lpg3300djzt02Mapper;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【LPG3300DJZT02】的数据库操作Service实现
* @createDate 2024-07-19 16:00:53
*/
@Service
public class Lpg3300djzt02ServiceImpl extends ServiceImpl<Lpg3300djzt02Mapper, Lpg3300djzt02>
    implements Lpg3300djzt02Service{
    @Override
    public IPage<Lpg3300djzt02Model> getHistoryList(Page<Lpg3300djzt02Model> page, String stime, String etime){
        return baseMapper.getHistoryList(page,stime,etime);
    }

}




