package com.example.demo.aps.controller;

//import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aps.entity.*;
import com.example.demo.aps.util.UserConstants;
import com.csicit.ace.bpm.controller.BaseController;
//import com.ktg.common.core.controller.BaseController;
//import com.ktg.common.core.domain.AjaxResult;
//import com.ktg.common.utils.StringUtils;
import com.example.demo.aps.service.ICalCalendarService;
import com.example.demo.aps.service.ICalHolidayService;
import com.example.demo.aps.service.ICalTeamHolidayService;
import com.example.demo.aps.util.CalendarUtil;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.aps.entity.CalTeamshift;
import com.example.demo.aps.service.ICalShiftService;
import com.example.demo.aps.service.ICalTeamshiftService;
import com.example.demo.aps.entity.CalTeam;
import com.example.demo.aps.service.ICalTeamService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 排班日历
 *
 * @author yinjinlu
 * @date 2022-06-10
 */
@RestController
@RequestMapping("/mes/cal/calendar")
public class CalCalendarController extends BaseController {

//    @Autowired
//    private ICalCalendarService calCalendarService;

    @Autowired
    private ICalHolidayService calHolidayService;
    @Autowired
    private ICalTeamHolidayService calTeamHolidayService;
    @Autowired
    private ICalShiftService calShiftService;
    @Autowired
    private ICalTeamshiftService calTeamshiftService;
    @Autowired
    private ICalTeamService calTeamService;




//    @PreAuthorize("@ss.hasPermi('mes:cal:calendar:list')")
    @GetMapping("/list")
    public R getCalendars(CalCalendar calCalendar) throws ParseException {

        Date day = calCalendar.getDate();
        List<CalCalendar> days = null;
        if(day==null){
            day = new Date();
        }

        if(UserConstants.CAL_QUERY_BY_TYPE.equals(calCalendar.getQueryType())){
            days=getCalendarByType(day,calCalendar.getCalendarType());
        }else if(UserConstants.CAL_QUERY_BY_TEAM.equals(calCalendar.getQueryType())){
            days=getCalendarByTeam(day,calCalendar.getTeamId());
        }else {
//            days=getCalendarByUser(day,calCalendar.getUserId());
        }
        return  R.ok().put("list", getCalendarsWithoutHoliday(days,calCalendar));
    }


    /**
     * 过滤掉节假日
     * @param days
     * @param calCalendar
     * @return
     */
    private List<CalCalendar> getCalendarsWithoutHoliday(List<CalCalendar> days, CalCalendar calCalendar) throws ParseException {
        CalHoliday param = new CalHoliday();
        List<CalHoliday> holidays = calHolidayService.selectCalHolidayList(param);
        SimpleDateFormat sdFormat = new SimpleDateFormat("yyyy-MM-dd");
        if(holidays.size()>0){
//            List<CalCalendar> results = days.stream().filter(
//                    calCalendar -> holidays.stream().filter(calHoliday -> calCalendar.getTheDay().equals(CalendarUtil.getDateStr(calHoliday.getTheDay()))).collect(Collectors.toList()).size()==0
//            ).collect(Collectors.toList());
////            return results;
//            System.out.println(results);
            for(int i=0;i<days.size();i++){
                    List<CalHoliday> CalHolidayList = calHolidayService.list(new QueryWrapper<CalHoliday>()
                        .eq("THE_DAY", sdFormat.parse(days.get(i).getTheDay()))
                        .eq("HOLIDAY_TYPE", "HOLIDAY"));
                if(calCalendar.getQueryType().equals(UserConstants.CAL_QUERY_BY_TEAM)){
                    List<CalTeamHoliday> CalTeamHolidayList = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>()
                            .eq("THE_DAY", sdFormat.parse(days.get(i).getTheDay()))
                            .eq("HOLIDAY_TYPE", "WORKDAY")
                            .eq("TEAM_ID", calCalendar.getTeamId()));
                    if(CalTeamHolidayList.size()>0){
                        continue;
                    }else{
                        if(CalHolidayList.size()>0){
                            days.remove(days.get(i));
                        }
                    }
                }else if(calCalendar.getQueryType().equals(UserConstants.CAL_QUERY_BY_TYPE)){
                    List<String> CalTeamIdList=calTeamService.list(new QueryWrapper<CalTeam>().eq("CALENDAR_TYPE","CNC"))
                            .stream().map(CalTeam::getTeamId).collect(Collectors.toList());;
                    List<CalTeamHoliday> CalTeamHolidayList = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>()
                            .eq("THE_DAY", sdFormat.parse(days.get(i).getTheDay()))
                            .eq("HOLIDAY_TYPE", "WORKDAY")
                            .in("TEAM_ID",CalTeamIdList));
                    if(CalTeamHolidayList.size()>0){
                        List<CalTeamshift> CalTeamshiftShifts=days.get(i).getTeamShifts().stream().filter(calTeamshift -> CalTeamHolidayList.stream().map(CalTeamHoliday::getTeamId).collect(Collectors.toList()).contains(calTeamshift.getTeamId())).collect(Collectors.toList());
                        days.get(i).setTeamShifts(CalTeamshiftShifts);
                        continue;
                    }else{
                        if(CalHolidayList.size()>0){
                            days.remove(days.get(i));
                        }
                    }
                }
            }
            System.out.println(days);
        }
        return days;
    }

    public List<CalCalendar> getCalendarByType(Date day, String calenderType) throws ParseException {
        List<CalCalendar>  calendars = null;
        SimpleDateFormat sdFormat = new SimpleDateFormat("yyyy-MM-dd");
        calendars = CalendarUtil.getDays(day);
        for (CalCalendar cal:calendars
                ) {
            CalTeamshift param2 = new CalTeamshift();
            param2.setTheDay(cal.getTheDay());
            param2.setCalendarType(calenderType);
            List<CalTeamshift> teamshifts = calTeamshiftService.selectCalTeamshiftList(param2);
            List<CalTeamshift> removeteamshifts=calTeamshiftService.selectCalTeamshiftList(param2);
            removeteamshifts.clear();
            for (int i = 0; i < teamshifts.size(); i++) {
                List<CalTeamHoliday> CalTeamHolidayList = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>()
                        .eq("THE_DAY", sdFormat.parse(teamshifts.get(i).getTheDay()))
                        .eq("HOLIDAY_TYPE", "HOLIDAY")
                        .eq("TEAM_ID", teamshifts.get(i).getTeamId()));
                if(CalTeamHolidayList.size()>0){
                    removeteamshifts.add(teamshifts.get(i));
                }
            }
            if(removeteamshifts.size()>0){
                teamshifts.removeAll(removeteamshifts);
            }
            if(teamshifts.size()>0){
                cal.setShiftType(teamshifts.get(0).getShiftType());
                cal.setTeamShifts(teamshifts);
            }
        }
        return calendars;
    }


    public List<CalCalendar> getCalendarByTeam(Date day, String teamId) throws ParseException {
        List<CalCalendar>  calendars = null;
        SimpleDateFormat sdFormat = new SimpleDateFormat("yyyy-MM-dd");
        calendars = CalendarUtil.getDays(day);
        for (CalCalendar cal:calendars
                ) {
            CalTeamshift param2 = new CalTeamshift();
            param2.setTheDay(cal.getTheDay());
            param2.setTeamId(teamId);
            List<CalTeamshift> teamshifts = calTeamshiftService.selectCalTeamshiftList(param2);
            List<CalTeamshift> removeteamshifts=calTeamshiftService.selectCalTeamshiftList(param2);
            removeteamshifts.clear();
            for (int i = 0; i < teamshifts.size(); i++) {
                List<CalTeamHoliday> CalTeamHolidayList = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>()
                        .eq("THE_DAY", sdFormat.parse(teamshifts.get(i).getTheDay()))
                        .eq("HOLIDAY_TYPE", "HOLIDAY")
                        .eq("TEAM_ID", teamshifts.get(i).getTeamId()));
                if(CalTeamHolidayList.size()>0){
                    removeteamshifts.add(teamshifts.get(i));
                }
            }
            if(removeteamshifts.size()>0){
                teamshifts.removeAll(removeteamshifts);
            }
            if(teamshifts.size()>0){
                cal.setTeamShifts(teamshifts);
                cal.setShiftType(teamshifts.get(0).getShiftType());
            }
        }
        return calendars;
    }


//    public List<CalCalendar> getCalendarByUser(Date day, String userId) {
//        List<CalCalendar>  calendars = null;
//
//        CalTeamMember param = new CalTeamMember();
//        param.setUserId(userId);
//        List<CalTeamMember> members = calShiftService.selectCalTeamMemberList(param);
//        if(members.size()>0){
//            String teamId = members.get(0).getTeamId();
//            calendars = CalendarUtil.getDays(day);
//            for (CalCalendar cal:calendars
//                    ) {
//                CalTeamshift param2 = new CalTeamshift();
//                param2.setTheDay(cal.getTheDay());
//                param2.setTeamId(teamId);
//                List<CalTeamshift> teamshifts = calTeamshiftMapper.selectCalTeamshiftList(param2);
//                cal.setTeamShifts(teamshifts);
//                if(teamshifts.size()>0){
//                    cal.setShiftType(teamshifts.get(0).getShiftType());
//                }
//            }
//        }
//
//        return calendars;
//    }
}
