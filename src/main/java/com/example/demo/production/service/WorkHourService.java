package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.WorkHour;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface WorkHourService extends IBaseService<WorkHour> {
    List<WorkHour> queryWeekWorkHourByYear(String year);
    List<WorkHour> queryQuarterWorkHourByYear(String year);
    List<WorkHour> queryMonthWorkHourByYear(String year);
    List<WorkHour> queryWorkHourByErpOrder(String year);

}