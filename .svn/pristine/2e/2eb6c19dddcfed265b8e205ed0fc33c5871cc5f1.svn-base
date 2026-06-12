package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300cjdr01;
import com.example.demo.LPG3300.model.Lpg3300cjdr01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import com.example.demo.LPG3300.service.Lpg3300cjdr01Service;
import com.example.demo.LPG3300.mapper.Lpg3300cjdr01Mapper;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【LPG3300CJDR01】的数据库操作Service实现
* @createDate 2024-07-19 16:01:14
*/
@Service
public class Lpg3300cjdr01ServiceImpl extends ServiceImpl<Lpg3300cjdr01Mapper, Lpg3300cjdr01>
    implements Lpg3300cjdr01Service{
    @Override
    public IPage<Lpg3300cjdr01Model> getHistoryList(Page<Lpg3300cjdr01Model> page, String stime, String etime){
        return baseMapper.getHistoryList(page,stime,etime);
    }

}




