package com.example.demo.aps.controller;

//import cn.hutool.core.collection.CollectionUtil;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aps.entity.*;
import com.example.demo.aps.service.*;
import com.example.demo.aps.util.CalendarUtil;
import com.example.demo.aps.util.UserConstants;
import com.csicit.ace.bpm.controller.BaseController;
import com.example.demo.aps.entity.CalTeamshift;
//import com.ktg.common.annotation.Log;
//import com.ktg.common.constant.UserConstants;
//import com.ktg.common.core.controller.BaseController;
//import com.ktg.common.core.domain.AjaxResult;
//import com.ktg.common.core.page.TableDataInfo;
//import com.ktg.common.enums.BusinessType;
//import com.ktg.common.utils.poi.ExcelUtil;
//import com.ktg.mes.cal.domain.CalPlan;
//import com.ktg.mes.cal.domain.CalPlanTeam;
//import com.ktg.mes.cal.service.ICalPlanService;
//import com.ktg.mes.cal.service.ICalPlanTeamService;
//import com.ktg.mes.cal.service.ICalShiftService;
//import com.ktg.mes.cal.service.ICalTeamshiftService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 排班计划Controller
 * 
 * @author yinjinlu
 * @date 2022-06-06
 */
@RestController
@RequestMapping("/mes/cal/calplan")
public class CalPlanController extends BaseController
{
    @Autowired
    private ICalPlanService calPlanService;

    @Autowired
    private ICalShiftService calShiftService;

    @Autowired
    private ICalPlanTeamService calPlanTeamService;

    @Autowired
    private ICalTeamshiftService calTeamshiftService;
    @Autowired
    private IApsShiftTemplateService iApsShiftTemplateService;

    /**
     * 查询排班计划列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:list')")
    @GetMapping("/list")
    public R list(CalPlan calPlan)
    {
//        startPage();
        List<CalPlan> list = calPlanService.selectCalPlanList(calPlan);
//        return getDataTable(list);
        return R.ok().put("list", list);
    }

    /**
     * 导出排班计划列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:export')")
//    @Log(title = "排班计划", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalPlan calPlan)
//    {
//        List<CalPlan> list = calPlanService.selectCalPlanList(calPlan);
//        ExcelUtil<CalPlan> util = new ExcelUtil<CalPlan>(CalPlan.class);
//        util.exportExcel(response, list, "排班计划数据");
//    }

    /**
     * 获取排班计划详细信息
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:query')")
//    @GetMapping(value = "/{planId}")
    @RequestMapping(value = "/{planId}", method = RequestMethod.GET)
    public R getInfo(@PathVariable("planId") Long planId)
    {
        CalPlan calPlan=calPlanService.selectCalPlanByPlanId(planId);
        ApsShiftTemplate apsShiftTemplate = iApsShiftTemplateService.getById(calPlan.getAttr1());
        return R.ok().put("instance", calPlan).put("ApsShiftTemplate",apsShiftTemplate);
//        return AjaxResult.success(calPlanService.selectCalPlanByPlanId(planId));
    }

    /**
     * 新增排班计划
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:add')")
//    @Log(title = "排班计划", businessType = BusinessType.INSERT)
//    @Transactional
//    @PostMapping
    @RequestMapping(method = RequestMethod.POST)
    public R add(@RequestBody CalPlan calPlan)
    {
        calPlanService.save(calPlan);
        //根据选择的轮班方式生成默认的班次
        calShiftService.addDefaultShift(Long.valueOf(calPlan.getPlanId()),calPlan.getShiftType());
//        return toAjax(ret);
        return R.ok().put("instance","设置成功");
    }


    /**
     * 修改排班计划
//     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:edit')")
//    @Log(title = "排班计划", businessType = BusinessType.UPDATE)
    @Transactional
//    @PutMapping
    @RequestMapping(method = RequestMethod.PUT)
    public R edit(@RequestBody CalPlan calPlan)
    {
        if(UserConstants.ORDER_STATUS_CONFIRMED.equals(calPlan.getStatus())){

            //检查班组配置
            List<CalPlanTeam> teams = calPlanTeamService.selectCalPlanTeamListByPlanId(Long.valueOf(calPlan.getPlanId()));
//            if(CollectionUtil.isEmpty(teams)){
            if(teams.size()<=0){
                return R.error().put("instance","请配置班组");
//                return AjaxResult.error("请配置班组!");
            } else if(teams.size() != 2 && UserConstants.CAL_SHIFT_TYPE_TWO.equals(calPlan.getShiftType())){
                return R.error().put("instance","两班倒请配置两个班组");
//                return AjaxResult.error("两班倒请配置两个班组!");
            } else if(teams.size() !=3 && UserConstants.CAL_SHIFT_TYPE_THREE.equals(calPlan.getShiftType())){
//                return AjaxResult.error("三倒请配置三个班组!");
                return R.error().put("instance","三倒请配置三个班组");
            }

//            calTeamshiftService.
            genRecords(Long.valueOf(calPlan.getPlanId()),calPlan.getAttr1());
        }
        calPlanService.updateCalPlan(calPlan);
        return R.ok().put("instance","设置成功");
//        return toAjax(calPlanService.updateCalPlan(calPlan));
    }

    /**
     * 删除排班计划
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:calplan:remove')")
//    @Log(title = "排班计划", businessType = BusinessType.DELETE)
    @Transactional
//	@DeleteMapping("/{planIds}")
    @RequestMapping(value = "/{planIds}", method = RequestMethod.DELETE)
    public R remove(@PathVariable Long[] planIds)
    {
        for (Long planId:planIds
             ) {
            //状态判断
            CalPlan plan = calPlanService.selectCalPlanByPlanId(planId);
            if(!UserConstants.ORDER_STATUS_PREPARE.equals(plan.getStatus())){
                return R.error("只能删除草稿状态单据！");
            }
            calShiftService.deleteByPlanId(planId);
            calPlanTeamService.deleteByPlanId(planId);
        }
        calPlanService.deleteCalPlanByPlanIds(planIds);
//        return toAjax(calPlanService.deleteCalPlanByPlanIds(planIds));
        return R.ok("设置成功");
    }

    public void genRecords(Long plandId,String apsShiftTemplateId) {
        CalPlan plan =calPlanService.selectCalPlanByPlanId(plandId);
        CalShift p1 = new CalShift();
        p1.setPlanId(plandId);
        List<CalShift> shifts = calShiftService.selectCalShiftList(p1);
        CalPlanTeam p2 = new CalPlanTeam();
        p2.setPlanId(plandId.toString());
        List<CalPlanTeam> teams = calPlanTeamService.selectCalPlanTeamList(p2);
        Long days = CalendarUtil.getDateDiff(plan.getStartDate(),plan.getEndDate());
        ApsShiftTemplate apsShiftTemplate=iApsShiftTemplateService.getById(plan.getAttr1());//出勤模板
        int shiftIndex =0;
        Date nowDate =null;
        for(int i =0;i<days;i++){
            //当前遍历到的日期
            nowDate = CalendarUtil.addDays(plan.getStartDate(),i);

            //按季度轮班
            if(UserConstants.CAL_SHIFT_METHOD_QUARTER.equals(plan.getShiftMethod())){
                //获取季度第一天
                String quarterStart = CalendarUtil.getQuarterStartStr(nowDate);

                //如果到了季度第一天，并且不是排班计划的开始季度
                if(quarterStart.equals(CalendarUtil.getDateStr(nowDate)) && !quarterStart.equals(CalendarUtil.getQuarterStartStr(plan.getStartDate()))){
                    shiftIndex ++; //轮班一次
                }
            }
            //按月轮班
            else if(UserConstants.CAL_SHIFT_METHOD_MONTH.equals(plan.getShiftMethod())){
                //获取月份第一天
                String monthStart = CalendarUtil.getMonthStartStr(nowDate);

                //如果到了月初，并且不是排班计划开始月份
                if(monthStart.equals(CalendarUtil.getDateStr(nowDate)) && !monthStart.equals(CalendarUtil.getMonthStartStr(plan.getStartDate()))){
                    shiftIndex ++; //轮班一次
                }
            }
            //按周轮班
            else if(UserConstants.CAL_SHIFT_METHOD_WEEK.equals(plan.getShiftMethod())){
                //获取周的第一天
                String weekStart = CalendarUtil.getWeekStartTimeStr(nowDate);

                //如果是每周一，并且不是排班计划开始周
                if(weekStart.equals(CalendarUtil.getDateStr(nowDate)) && !weekStart.equals(CalendarUtil.getWeekStartTimeStr(plan.getStartDate()))){
                    shiftIndex ++;
                }
            }
            //按天
            else{
                //如果到了指定的轮班天数，并且不是刚开始
                if(i%(plan.getShiftCount())==0 && i!=0){
                    shiftIndex ++;
                }
            }
            //默认周一
            String quarterStart="0";
            if(apsShiftTemplate.getTemplateType()==0) {
                //周模板
                quarterStart = CalendarUtil.getWeekOfDate(nowDate);
            }
            //如果是单白班，不需要倒班
            if(UserConstants.CAL_SHIFT_TYPE_SINGLE.equals(plan.getShiftType())){
                for(int k=0;k<teams.size();k++) {
                    CalTeamshift bean = new CalTeamshift();
                    bean.setPlanId(plandId.toString());
                    bean.setCalendarType(plan.getCalendarType());
                    bean.setShiftType(plan.getShiftType());
                    bean.setTheDay(CalendarUtil.getDateStr(nowDate));
                    bean.setTeamId(teams.get(k).getTeamId());
                    bean.setTeamName(teams.get(k).getTeamName());
                    bean.setShiftId(shifts.get(0).getShiftId());
                    bean.setShiftName(shifts.get(0).getShiftName());
                    bean.setAttr1(apsShiftTemplateId);//apsShiftTemplateId
                    bean.setAttr2(quarterStart);//Row_index
                    bean.setOrderNum(1L);
                    saveTeamShift(bean);
                }
            }

            //如果是两班倒
            if(UserConstants.CAL_SHIFT_TYPE_TWO.equals(plan.getShiftType())){
                if(shiftIndex%2 == 0){
                    //A组上白班
                    CalTeamshift beanA = new CalTeamshift();
                    beanA.setPlanId(plandId.toString());
                    beanA.setCalendarType(plan.getCalendarType());
                    beanA.setShiftType(plan.getShiftType());
                    beanA.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanA.setTeamId(teams.get(0).getTeamId());
                    beanA.setTeamName(teams.get(0).getTeamName());
                    beanA.setShiftId(shifts.get(0).getShiftId());
                    beanA.setShiftName(shifts.get(0).getShiftName());
                    beanA.setOrderNum(1L);
                    saveTeamShift(beanA);
                    //B组上夜班
                    CalTeamshift beanB = new CalTeamshift();
                    beanB.setPlanId(plandId.toString());
                    beanB.setCalendarType(plan.getCalendarType());
                    beanB.setShiftType(plan.getShiftType());
                    beanB.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanB.setTeamId(teams.get(1).getTeamId());
                    beanB.setTeamName(teams.get(1).getTeamName());
                    beanB.setShiftId(shifts.get(1).getShiftId());
                    beanB.setShiftName(shifts.get(1).getShiftName());
                    beanB.setOrderNum(2L);
                    saveTeamShift(beanB);
                }else{
                    //A组上夜班
                    CalTeamshift beanA = new CalTeamshift();
                    beanA.setPlanId(plandId.toString());
                    beanA.setCalendarType(plan.getCalendarType());
                    beanA.setShiftType(plan.getShiftType());
                    beanA.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanA.setTeamId(teams.get(0).getTeamId());
                    beanA.setTeamName(teams.get(0).getTeamName());
                    beanA.setShiftId(shifts.get(1).getShiftId());
                    beanA.setShiftName(shifts.get(1).getShiftName());
                    beanA.setOrderNum(2L);
                    saveTeamShift(beanA);
                    //B组上白班
                    CalTeamshift beanB = new CalTeamshift();
                    beanB.setPlanId(plandId.toString());
                    beanB.setCalendarType(plan.getCalendarType());
                    beanB.setShiftType(plan.getShiftType());
                    beanB.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanB.setTeamId(teams.get(1).getTeamId());
                    beanB.setTeamName(teams.get(1).getTeamName());
                    beanB.setShiftId(shifts.get(0).getShiftId());
                    beanB.setShiftName(shifts.get(0).getShiftName());
                    beanB.setOrderNum(1L);
                    saveTeamShift(beanB);
                }
            }

            //如果是三班倒
            if(UserConstants.CAL_SHIFT_TYPE_THREE.equals(plan.getShiftType())){
                if(shiftIndex%2 == 0){
                    //A组上白班
                    CalTeamshift beanA = new CalTeamshift();
                    beanA.setPlanId(plandId.toString());
                    beanA.setCalendarType(plan.getCalendarType());
                    beanA.setShiftType(plan.getShiftType());
                    beanA.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanA.setTeamId(teams.get(0).getTeamId());
                    beanA.setTeamName(teams.get(0).getTeamName());
                    beanA.setShiftId(shifts.get(0).getShiftId());
                    beanA.setShiftName(shifts.get(0).getShiftName());
                    beanA.setOrderNum(1L);
                    saveTeamShift(beanA);
                    //B组上中班
                    CalTeamshift beanB = new CalTeamshift();
                    beanB.setPlanId(plandId.toString());
                    beanB.setCalendarType(plan.getCalendarType());
                    beanB.setShiftType(plan.getShiftType());
                    beanB.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanB.setTeamId(teams.get(1).getTeamId());
                    beanB.setTeamName(teams.get(1).getTeamName());
                    beanB.setShiftId(shifts.get(1).getShiftId());
                    beanB.setShiftName(shifts.get(1).getShiftName());
                    beanB.setOrderNum(2L);
                    saveTeamShift(beanB);
                    //C组上夜班
                    CalTeamshift beanC = new CalTeamshift();
                    beanC.setPlanId(plandId.toString());
                    beanC.setCalendarType(plan.getCalendarType());
                    beanC.setShiftType(plan.getShiftType());
                    beanC.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanC.setTeamId(teams.get(2).getTeamId());
                    beanC.setTeamName(teams.get(2).getTeamName());
                    beanC.setShiftId(shifts.get(2).getShiftId());
                    beanC.setShiftName(shifts.get(2).getShiftName());
                    beanC.setOrderNum(3L);
                    saveTeamShift(beanC);
                }else if(shiftIndex%2 == 1){
                    //A组上中班
                    CalTeamshift beanA = new CalTeamshift();
                    beanA.setPlanId(plandId.toString());
                    beanA.setCalendarType(plan.getCalendarType());
                    beanA.setShiftType(plan.getShiftType());
                    beanA.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanA.setTeamId(teams.get(0).getTeamId());
                    beanA.setTeamName(teams.get(0).getTeamName());
                    beanA.setShiftId(shifts.get(1).getShiftId());
                    beanA.setShiftName(shifts.get(1).getShiftName());
                    beanA.setOrderNum(2L);
                    saveTeamShift(beanA);
                    //B组上夜班
                    CalTeamshift beanB = new CalTeamshift();
                    beanB.setPlanId(plandId.toString());
                    beanB.setCalendarType(plan.getCalendarType());
                    beanB.setShiftType(plan.getShiftType());
                    beanB.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanB.setTeamId(teams.get(1).getTeamId());
                    beanB.setTeamName(teams.get(1).getTeamName());
                    beanB.setShiftId(shifts.get(2).getShiftId());
                    beanB.setShiftName(shifts.get(2).getShiftName());
                    beanB.setOrderNum(3L);
                    saveTeamShift(beanB);
                    //C组上白班
                    CalTeamshift beanC = new CalTeamshift();
                    beanC.setPlanId(plandId.toString());
                    beanC.setCalendarType(plan.getCalendarType());
                    beanC.setShiftType(plan.getShiftType());
                    beanC.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanC.setTeamId(teams.get(2).getTeamId());
                    beanC.setTeamName(teams.get(2).getTeamName());
                    beanC.setShiftId(shifts.get(0).getShiftId());
                    beanC.setShiftName(shifts.get(0).getShiftName());
                    beanC.setOrderNum(1L);
                    saveTeamShift(beanC);
                }else{
                    //A组上夜班
                    CalTeamshift beanA = new CalTeamshift();
                    beanA.setPlanId(plandId.toString());
                    beanA.setCalendarType(plan.getCalendarType());
                    beanA.setShiftType(plan.getShiftType());
                    beanA.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanA.setTeamId(teams.get(0).getTeamId());
                    beanA.setTeamName(teams.get(0).getTeamName());
                    beanA.setShiftId(shifts.get(2).getShiftId());
                    beanA.setShiftName(shifts.get(2).getShiftName());
                    beanA.setOrderNum(3L);
                    saveTeamShift(beanA);
                    //B组上白班
                    CalTeamshift beanB = new CalTeamshift();
                    beanB.setPlanId(plandId.toString());
                    beanB.setCalendarType(plan.getCalendarType());
                    beanB.setShiftType(plan.getShiftType());
                    beanB.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanB.setTeamId(teams.get(1).getTeamId());
                    beanB.setTeamName(teams.get(1).getTeamName());
                    beanB.setShiftId(shifts.get(0).getShiftId());
                    beanB.setShiftName(shifts.get(0).getShiftName());
                    beanB.setOrderNum(1L);
                    saveTeamShift(beanB);
                    //C组上中班
                    CalTeamshift beanC = new CalTeamshift();
                    beanC.setPlanId(plandId.toString());
                    beanC.setCalendarType(plan.getCalendarType());
                    beanC.setShiftType(plan.getShiftType());
                    beanC.setTheDay(CalendarUtil.getDateStr(nowDate));
                    beanC.setTeamId(teams.get(2).getTeamId());
                    beanC.setTeamName(teams.get(2).getTeamName());
                    beanC.setShiftId(shifts.get(1).getShiftId());
                    beanC.setShiftName(shifts.get(1).getShiftName());
                    beanC.setOrderNum(2L);
                    saveTeamShift(beanC);
                }
            }
        }
    }

    private void saveTeamShift(CalTeamshift calTeamshift){
        CalTeamshift param = new CalTeamshift();
        param.setTheDay(calTeamshift.getTheDay());
        param.setTeamId(calTeamshift.getTeamId());
        List<CalTeamshift> teamshifts = calTeamshiftService.selectCalTeamshiftList(param);
//        if(CollUtil.isNotEmpty(teamshifts)){
        if(teamshifts.size()>0){
            calTeamshift.setRecordId(teamshifts.get(0).getRecordId());
            calTeamshiftService.updateCalTeamshift(calTeamshift);
        }else{
            calTeamshiftService.save(calTeamshift);
        }
    }

    @Transactional
    //    @PutMapping
    @RequestMapping(value = "/updateCalTeamShift",method = RequestMethod.PUT)
    public R updateCalTeamShift(@RequestParam(value = "RecordId") String RecordId,
                                @RequestParam(value = "Attr1") String Attr1)
    {
        //当日重新绑定新的出勤模板
        CalTeamshift calTeamshift = calTeamshiftService.getById(RecordId);
        calTeamshift.setAttr1(Attr1);
        calTeamshift.setAttr2("0");
        calTeamshiftService.updateCalTeamshift(calTeamshift);
//        CalTeamshift param = new CalTeamshift();
//        param.setTheDay(calTeamshift.getTheDay());
//        param.setTeamId(calTeamshift.getTeamId());
//        List<CalTeamshift> teamshifts = calTeamshiftService.selectCalTeamshiftList(param);
////        if(CollUtil.isNotEmpty(teamshifts)){
//        if(teamshifts.size()>0){
//            calTeamshift.setRecordId(teamshifts.get(0).getRecordId());
//            calTeamshiftService.updateCalTeamshift(calTeamshift);
//        }else{
//            calTeamshiftService.save(calTeamshift);
//        }
        return R.ok().put("instance","设置成功");
//        return toAjax(calPlanService.updateCalPlan(calPlan));
    }
}
