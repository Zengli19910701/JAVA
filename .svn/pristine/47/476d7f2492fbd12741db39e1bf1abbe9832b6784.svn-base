package com.example.demo.aps.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aps.entity.CalPlanTeam;
import com.example.demo.aps.entity.CalTeamHoliday;
import com.example.demo.aps.entity.CalTeamshift;
import com.example.demo.aps.service.ICalPlanTeamService;
import com.example.demo.aps.service.ICalTeamHolidayService;
import com.example.demo.aps.service.ICalTeamshiftService;
import com.example.demo.aps.entity.CalTeam;
import com.example.demo.aps.service.ICalTeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

//import cn.hutool.core.collection.CollUtil;
//import org.springframework.security.access.prepost.PreAuthorize;

/**
 * 节假日设置Controller
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
@RestController
@RequestMapping("/mes/cal/calteamholiday")
public class CalTeamHolidayController extends BaseController {
    @Autowired
    private ICalTeamHolidayService calTeamHolidayService;
    @Autowired
    private ICalPlanTeamService calPlanTeamService;
    @Autowired
    private ICalTeamshiftService calTeamshiftService;
    @Autowired
    private ICalTeamService teamService;

    /**
     * 查询节假日设置列表
     */
    @GetMapping("/list")
    public R list(CalTeamHoliday calTeamHoliday)
    {
        List<CalTeamHoliday> list = calTeamHolidayService.selectCalTeamHolidayList(calTeamHoliday);
        return  R.ok().put("list", list);
    }

//    /**
//     * 导出节假日设置列表
//     */
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalTeamHoliday calTeamHoliday)
//    {
//        List<CalTeamHoliday> list = calTeamHolidayService.selectCalTeamHolidayList(calTeamHoliday);
//        ExcelUtil<CalTeamHoliday> util = new ExcelUtil<CalTeamHoliday>(CalTeamHoliday.class);
//        util.exportExcel(response, list, "节假日设置数据");
//    }

    /**
     * 获取节假日设置详细信息
     */
//    @GetMapping(value = "/{teamholidayId}")
//    public AjaxResult getInfo(@PathVariable("teamholidayId") Long teamholidayId)
//    {
//        return AjaxResult.success(calTeamHolidayService.selectCalTeamHolidayByHolidayId(teamholidayId));
//    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R getInfo(@PathVariable("id") Long teamholidayId) {
        CalTeamHoliday calTeamHoliday = calTeamHolidayService.selectCalTeamHolidayByHolidayId(teamholidayId);
        return R.ok().put("instance", calTeamHoliday);
    }

//    /**
//     * 新增节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calteamholiday:add')")
////    @Log(title = "节假日设置", businessType = BusinessType.INSERT)
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody CalTeamHoliday calTeamHoliday) {
//    public AjaxResult add(@RequestBody CalTeamHoliday calTeamHoliday)
//    {
        CalTeamHoliday param = new CalTeamHoliday();
        param.setTheDay(calTeamHoliday.getTheDay());
        List<CalTeamHoliday> days = calTeamHolidayService.selectCalTeamHolidayList(param);
        if(days.size()>0){
            calTeamHoliday.setTeamHolidayId(days.get(0).getTeamHolidayId());
            calTeamHolidayService.updateCalTeamHoliday(calTeamHoliday);
            return R.ok().put("instance","设置成功");
        }else{
            calTeamHolidayService.save(calTeamHoliday);
            return  R.ok().put("instance","设置成功");
        }
    }

    @Transactional
    //    @PutMapping
    @RequestMapping(value = "/updateCalTeamHoliday",method = RequestMethod.POST)
    public R updateCalTeamShift(@RequestParam(value = "teamShiftslist") String teamShiftslist,
                                @RequestParam(value = "theDay") String theDay,
                                @RequestParam(value = "teamId") String teamId,
                                @RequestParam(value = "holidayType") String holidayType) throws ParseException {
        JSONArray teamShiftsIdlist=JSON.parseArray(teamShiftslist);
        DateFormat fmt =new SimpleDateFormat("yyyy-MM-dd");
        Date date = fmt.parse(theDay);
        if(holidayType.equals("HOLIDAY")){
            for (int i = 0; i <teamShiftsIdlist.size() ; i++) {
                CalTeamHoliday param = new CalTeamHoliday();
                CalTeamshift calTeamshift=calTeamshiftService.selectCalTeamshiftByRecordId(Long.valueOf(teamShiftsIdlist.get(i).toString()));
                param.setTheDay(date);
                param.setTeamId(calTeamshift.getTeamId());
                param.setTeamName(calTeamshift.getTeamName());
                param.setHolidayType("HOLIDAY");
                List<CalTeamHoliday> days = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>().eq("THE_DAY",date)
                        .eq("TEAM_ID",calTeamshift.getTeamId()));
                if(days.size()>0){
                    days.get(0).setHolidayType(holidayType);
                    calTeamHolidayService.updateCalTeamHoliday(days.get(0));
                }else{
                    calTeamHolidayService.insertCalTeamHoliday(param);
                }
            }
        }else if(holidayType.equals("WORKDAY")){
            List<CalTeamHoliday> days = calTeamHolidayService.list(new QueryWrapper<CalTeamHoliday>().eq("THE_DAY",date)
                    .eq("TEAM_ID",teamId));
            if(days.size()>0){
                days.get(0).setHolidayType(holidayType);
                calTeamHolidayService.updateCalTeamHoliday(days.get(0));
            }else{
                CalTeamHoliday param = new CalTeamHoliday();
                CalTeam calTeam = teamService.getById(teamId);
                param.setTheDay(date);
                param.setTeamId(calTeam.getTeamId());
                param.setTeamName(calTeam.getTeamName());
                param.setHolidayType("WORKDAY");
                calTeamHolidayService.insertCalTeamHoliday(param);
            }
        }
        return R.ok().put("instance","设置成功");
    }
//
//    /**
//     * 修改节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calteamholiday:edit')")
////    @Log(title = "节假日设置", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public AjaxResult edit(@RequestBody CalTeamHoliday calTeamHoliday)
//    {
//        return AjaxResult.success(calTeamHolidayService.updateCalTeamHoliday(calTeamHoliday));
//    }
//
//    /**
//     * 删除节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calteamholiday:remove')")
////    @Log(title = "节假日设置", businessType = BusinessType.DELETE)
//	@DeleteMapping("/{teamholidayIds}")
//    public AjaxResult remove(@PathVariable Long[] teamholidayIds)
//    {
//        return AjaxResult.success(calTeamHolidayService.deleteCalTeamHolidayByHolidayIds(teamholidayIds));
//    }
}
