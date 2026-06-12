package com.example.demo.basic.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasCalendar;
import com.example.demo.basic.mapper.BasCalendarMapper;
import com.example.demo.basic.model.BasCalendarModel;
import com.example.demo.basic.service.BasCalendarService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasCalendarServiceImpl extends BaseServiceImpl<BasCalendarMapper, BasCalendar> implements BasCalendarService {
    @Override
    public List<BasCalendarModel> querBasCalendarList()
    {
        List<BasCalendarModel> pageList = baseMapper.querBasCalendarList();
        return pageList;
    }
    //  查询已编辑年份
    public List<BasCalendarModel> querYear(){
        List<BasCalendarModel> pageList = baseMapper.querYear();
        return pageList;
    }
    //按年份查看工作日状态
    public List<BasCalendarModel> querListByYear(String years){
        List<BasCalendarModel> pageList = baseMapper.querListByYear(years);
        return pageList;
    }


    //编辑工作日
    public void updateAlldays(String day, String workAddStatus){
        baseMapper.updateAlldays(day,workAddStatus);
    }

    //按年份删除一整年日期
    public void delteAllyear(String years){
        baseMapper.delteAllyear(years);
    }
}
