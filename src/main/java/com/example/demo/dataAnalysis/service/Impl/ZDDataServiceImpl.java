package com.example.demo.dataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.dataAnalysis.entity.ZDData;
import com.example.demo.dataAnalysis.mapper.ZDDataMapper;
import com.example.demo.dataAnalysis.model.ZDDataModel;
import com.example.demo.dataAnalysis.service.ZDDataService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZDDataServiceImpl extends BaseServiceImpl<ZDDataMapper, ZDData> implements ZDDataService {
    @Override
    public IPage<ZDDataModel> getLastWeekData(Page<ZDDataModel> page,long ts)
    {
        //当前时间戳
        long ts_n = System.currentTimeMillis() / 1000;
        //提前时间戳
        long ts_new = ts_n - ts>0?ts_n - ts:0;
        return baseMapper.getLastWeekData(page,String.valueOf(ts_new));
    }
}
