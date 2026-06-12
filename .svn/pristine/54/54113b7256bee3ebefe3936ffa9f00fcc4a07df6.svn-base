package com.example.demo.aps.service.impl;

//import cn.hutool.core.collection.CollUtil;
import com.example.demo.aps.entity.CalCalendar;
import com.example.demo.aps.entity.CalTeamMember;
import com.example.demo.aps.entity.CalTeamshift;
import com.example.demo.aps.mapper.CalPlanMapper;
import com.example.demo.aps.mapper.CalTeamMemberMapper;
import com.example.demo.aps.mapper.CalTeamshiftMapper;
import com.example.demo.aps.service.ICalCalendarService;
import com.example.demo.aps.util.CalendarUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;

@Service
public abstract class CalCalendarServiceImpl implements ICalCalendarService {

//    @Autowired
    private CalPlanMapper calPlanMapper;

//    @Autowired
    private CalTeamshiftMapper calTeamshiftMapper;

//    @Autowired
    private CalTeamMemberMapper calTeamMemberMapper;




   /**
     * 1.循环生成当前月份每一天的CalCalendar
     * 2.根据月份和班组类型查询合适的plan
     * 3.根据plan上的Shift_type和shift_method计算每个班组的班次
     * 4.设置CalShiftTeamBean
     * @param day
     * @param calenderType
     * @return
     */
//    @Override
    public List<CalCalendar> getCalendarByType(Date day, String calenderType) {
        List<CalCalendar>  calendars = null;
        calendars = CalendarUtil.getDays(day);
        for (CalCalendar cal:calendars
                ) {
            CalTeamshift param2 = new CalTeamshift();
            param2.setTheDay(cal.getTheDay());
            param2.setCalendarType(calenderType);
            List<CalTeamshift> teamshifts = calTeamshiftMapper.selectCalTeamshiftList(param2);
            cal.setTeamShifts(teamshifts);
            if(teamshifts.size()>0){
                cal.setShiftType(teamshifts.get(0).getShiftType());
            }
        }
        return calendars;
    }


    public List<CalCalendar> getCalendarByTeam(Date day, String teamId) {
        List<CalCalendar>  calendars = null;
        calendars = CalendarUtil.getDays(day);
        for (CalCalendar cal:calendars
                ) {
            CalTeamshift param2 = new CalTeamshift();
            param2.setTheDay(cal.getTheDay());
            param2.setTeamId(teamId);
            List<CalTeamshift> teamshifts = calTeamshiftMapper.selectCalTeamshiftList(param2);
            cal.setTeamShifts(teamshifts);
            if(teamshifts.size()>0){
                cal.setShiftType(teamshifts.get(0).getShiftType());
            }
        }
        return calendars;
    }


    public List<CalCalendar> getCalendarByUser(Date day, String userId) {
        List<CalCalendar>  calendars = null;

        CalTeamMember param = new CalTeamMember();
        param.setUserId(userId);
        List<CalTeamMember> members = calTeamMemberMapper.selectCalTeamMemberList(param);
        if(members.size()>0){
            String teamId = members.get(0).getTeamId();
            calendars = CalendarUtil.getDays(day);
            for (CalCalendar cal:calendars
                    ) {
                CalTeamshift param2 = new CalTeamshift();
                param2.setTheDay(cal.getTheDay());
                param2.setTeamId(teamId);
                List<CalTeamshift> teamshifts = calTeamshiftMapper.selectCalTeamshiftList(param2);
                cal.setTeamShifts(teamshifts);
                if(teamshifts.size()>0){
                    cal.setShiftType(teamshifts.get(0).getShiftType());
                }
            }
        }

        return calendars;
    }
}
