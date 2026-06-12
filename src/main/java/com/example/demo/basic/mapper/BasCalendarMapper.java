package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasCalendar;
import com.example.demo.basic.model.BasCalendarModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasCalendarMapper extends BaseMapper<BasCalendar> {
    //  工作日历信息列表
    List<BasCalendarModel> querBasCalendarList();
    //  查询已编辑年份
    List<BasCalendarModel> querYear();
    //按年份查看工作日状态
    List<BasCalendarModel> querListByYear(String years);

    //编辑工作日
    void updateAlldays(@Param("day") String day, @Param("workAddStatus") String workAddStatus);

    //按年份删除一整年日期
    void delteAllyear(@Param("years") String years);


}
