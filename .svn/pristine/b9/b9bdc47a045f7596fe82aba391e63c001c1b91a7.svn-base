package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasCalendar;
import com.example.demo.basic.model.BasCalendarModel;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Transactional
public interface BasCalendarService extends IBaseService<BasCalendar> {
    //  工作日历信息列表
    List<BasCalendarModel> querBasCalendarList();
    //  查询已编辑年份
    List<BasCalendarModel> querYear();
    //按年份查看工作日状态
    List<BasCalendarModel> querListByYear(String years);

    //编辑工作日
    void updateAlldays(String day, String workAddStatus);

    //按年份删除一整年日期
    void delteAllyear(String years);
}
