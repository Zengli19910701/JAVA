package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasCalendar;
import com.example.demo.basic.model.BasCalendarModel;
import com.example.demo.basic.model.BasCalendarStatusModel;
import com.example.demo.basic.service.BasCalendarService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/BasCalendar")
public class BasCalendarController extends BaseController {
    @Autowired
    private BasCalendarService  basCalendarService;

    //获取工作日历全部信息
    @RequestMapping(method = RequestMethod.GET)
    public R list() {
        //  获取工作日历信息列表
        List<BasCalendarModel> basCalendarList =basCalendarService.querBasCalendarList();
        return R.ok().put("page", basCalendarList);
    }

    //@AceAuth("获取单个信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasCalendar basCalendar = basCalendarService.getById(id);
        return R.ok().put("instance", basCalendar);
    }

    //获取已编辑年份信息
    @RequestMapping(value = "/getYear",method = RequestMethod.GET)
    public R year() {
        //  获取已编辑年份列表
        List<BasCalendarModel> yearList =basCalendarService.querYear();
        return R.ok().put("page", yearList);
    }

    //编辑工作日
    @RequestMapping(value = "/setday",method = RequestMethod.POST)
    public R setlist(@RequestBody BasCalendarStatusModel dataForm) {
        /**选择年份*/
        String workday = dataForm.getWorkday();
        int year =Integer.parseInt(workday);
        /**休息日选项*/
        String weenkend = dataForm.getOffday();
        if (basCalendarService.querListByYear(workday).size() == 0){
            //遍历一整年日期
            LocalDate startDate = LocalDate.of(year ,01,01);
            LocalDate endDate = LocalDate.of(year ,12,31);
            while (!startDate.isAfter(endDate)){
                //LocalDate转String
                String setday =startDate.toString();

                BasCalendar basCalendar=new BasCalendar();
                basCalendar.setDay(setday);
                basCalendar.setYear(workday);
                basCalendar.setState("1");
                basCalendar.setWorkstaff("0");
                basCalendarService.save(basCalendar);

                //LocalDate转时间戳（long）
                long days = LocalDateTime.of(startDate,LocalTime.MIN).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
                //时间戳（long）转Date
                Date timedays = new Date(days);

                //LocalDate转String，获取日期
                String setdays =startDate.toString();
                //判断星期六日
                if(weenkend.length() == 3) {
                    if (timedays.getDay() == 6 || timedays.getDay() == 0) {
                        basCalendarService.updateAlldays(setdays, "0");
                    }
                }else if(weenkend.length() == 1){
                    int day1 , day2=0;
                    day1 = Integer.parseInt(weenkend);
                    if (day1 == 6){
                        day2 = 0;
                    }else if(day1 == 0){
                        day2 = 6;
                    }
                    if (timedays.getDay() == day1) {
                        basCalendarService.updateAlldays(setdays, "0");
                    }else if (timedays.getDay() == day2){
                        basCalendarService.updateAlldays(setdays, "1");

                    }
                }else if (weenkend.length( )== 0){
                    if (timedays.getDay() == 6 || timedays.getDay() == 0) {
                        basCalendarService.updateAlldays(setdays, "1");
                    }
                }

                startDate = startDate.plusDays(1);
            }
        }else {
            LocalDate startDate = LocalDate.of(year ,01,01);
            LocalDate endDate = LocalDate.of(year ,12,31);
            while (!startDate.isAfter(endDate)){
                //LocalDate转String
                String setday =startDate.toString();

                basCalendarService.updateAlldays(setday,"1");

                //LocalDate转时间戳（long）
                long days = LocalDateTime.of(startDate,LocalTime.MIN).toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
                //时间戳（long）转Date
                Date timedays = new Date(days);

                //LocalDate转String，获取日期
                String setdays =startDate.toString();
                //判断星期六日
                if(weenkend.length() == 3) {
                    if (timedays.getDay() == 6 || timedays.getDay() == 0) {
                        basCalendarService.updateAlldays(setdays, "0");
                    }
                }else if(weenkend.length() == 1){
                    int day1;
                    day1 = Integer.parseInt(weenkend);

                    if (timedays.getDay() == day1) {
                        basCalendarService.updateAlldays(setdays, "0");
                    }
                }
                startDate = startDate.plusDays(1);
            }
        }

        /**自定义休息日*/
        String[] workdayset=dataForm.getWorkdayset();
        if (workdayset.length != 0) {
            for (int i =0;i<workdayset.length;i++){
                String[] setweenkend = workdayset[i].split(",");

                //String转LocalDate
                DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate startDate1 = LocalDate.parse(setweenkend[0], df);
                LocalDate endDate1 = LocalDate.parse(setweenkend[1], df);
                while (!startDate1.isAfter(endDate1)) {
                    String setdays1 = startDate1.toString();
                    basCalendarService.updateAlldays(setdays1, "0");
                    startDate1 = startDate1.plusDays(1);
                }
            }
        }

        //修改日期信息
        List<BasCalendarModel> basCalendarList =basCalendarService.querBasCalendarList();
        return R.ok().put("page", basCalendarList);
    }

    //按日期修改信息
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasCalendar instance) {
        if (basCalendarService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String years) {
        if(basCalendarService.querListByYear(years).size() != 0){
            basCalendarService.delteAllyear(years);
            if (basCalendarService.querListByYear(years).size() == 0) {
                return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        }else {
            return R.ok("该年份已不存在");
        }

    }
}
