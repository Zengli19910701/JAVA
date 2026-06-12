package com.example.demo.aps.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.entity.ApsBasCalendar;
import com.example.demo.aps.mapper.ApsBasCalendarMapper;
import com.example.demo.aps.service.IApsBasCalendarService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description: TODO
 * @author: scott
 * @date: 2020年06月23日 18:29
 */
@Service
public class ApsBasCalendarServiceImpl extends ServiceImpl<ApsBasCalendarMapper, ApsBasCalendar> implements IApsBasCalendarService {

    @Override
    public List<String> QueryWeekDayCalShowList(String id) {
        return baseMapper.QueryWeekDayCalShowList(id);
    }

    @Override
    public List<ApsBasCalendar> QueryRecordByteamNo(String sqp) {
        return baseMapper.QueryRecordByteamNo(sqp);
    }

    @Override
    public List<String> QueryVocationCalShowList(String id) {
        return baseMapper.QueryVocationCalShowList(id);
    }
}
