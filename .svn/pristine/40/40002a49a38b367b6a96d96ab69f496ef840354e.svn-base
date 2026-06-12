package com.example.demo.production.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.WorkHour;
import com.example.demo.production.mapper.WorkHourMapper;
import com.example.demo.production.service.WorkHourService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkHourServiceImpl extends BaseServiceImpl<WorkHourMapper, WorkHour> implements WorkHourService {
    public List<WorkHour> queryWeekWorkHourByYear(String year) {
        return baseMapper.queryWeekWorkHourByYear(year);
    }

    public List<WorkHour> queryQuarterWorkHourByYear(String year) {
        return baseMapper.queryQuarterWorkHourByYear(year);
    }

    public List<WorkHour> queryMonthWorkHourByYear(String year) {
        return baseMapper.queryMonthWorkHourByYear(year);
    }


    public List<WorkHour> queryWorkHourByErpOrder(String year) {
        return baseMapper.queryWorkHourByErpOrder(year);
    }


}