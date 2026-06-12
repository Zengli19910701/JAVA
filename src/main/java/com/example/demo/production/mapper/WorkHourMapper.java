package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.WorkHour;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WorkHourMapper extends BaseMapper<WorkHour> {
    List<WorkHour> queryWeekWorkHourByYear(String year);

    List<WorkHour> queryQuarterWorkHourByYear(String year);

    List<WorkHour> queryMonthWorkHourByYear(String year);

    List<WorkHour> queryWorkHourByErpOrder(String year);

}
