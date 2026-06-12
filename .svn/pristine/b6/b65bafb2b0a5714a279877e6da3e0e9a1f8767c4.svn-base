package com.example.demo.aps.controller;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
//import com.ktg.common.annotation.Log;
//import com.ktg.common.constant.UserConstants;
//import com.ktg.common.core.controller.BaseController;
//import com.ktg.common.core.domain.AjaxResult;
//import com.ktg.common.core.page.TableDataInfo;
//import com.ktg.common.enums.BusinessType;
//import com.ktg.common.utils.poi.ExcelUtil;
import com.example.demo.aps.entity.CalPlan;
import com.example.demo.aps.entity.CalShift;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aps.entity.CalTeamshift;
import com.example.demo.aps.entity.ClockingBlock;
import com.example.demo.aps.service.ICalPlanService;
import com.example.demo.aps.service.ICalShiftService;
import com.example.demo.aps.service.ICalTeamshiftService;
import com.example.demo.aps.service.IClockingBlockService;
import com.example.demo.aps.util.UserConstants;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 计划班次Controller
 * 
 * @author yinjinlu
 * @date 2022-06-06
 */
@RestController
@RequestMapping("/mes/cal/shift")
public class CalShiftController extends BaseController
{
    @Autowired
    private ICalShiftService calShiftService;

    @Autowired
    private ICalPlanService calPlanService;
    @Autowired
    private IClockingBlockService iClockingBlockService;
    @Autowired
    private ICalTeamshiftService iCalTeamshiftService;

    /**
     * 查询计划班次列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:list')")
    @GetMapping("/list")
    public R list(CalShift calShift)
    {
//        startPage();
        List<CalShift> list = calShiftService.selectCalShiftList(calShift);
//        return getDataTable(list);
        return R.ok().put("list", list);
    }

    /**
     * 导出计划班次列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:export')")
//    @Log(title = "计划班次", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalShift calShift)
//    {
//        List<CalShift> list = calShiftService.selectCalShiftList(calShift);
//        ExcelUtil<CalShift> util = new ExcelUtil<CalShift>(CalShift.class);
//        util.exportExcel(response, list, "计划班次数据");
//    }

    /**
     * 获取计划班次详细信息
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:query')")
    @GetMapping(value = "/{shiftId}")
    public R getInfo(@PathVariable("shiftId") String shiftId)
    {
        CalShift calShift=calShiftService.selectCalShiftByShiftId(shiftId);
        return  R.ok().put("instance", calShift);
    }

    /**
     * 新增计划班次
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:add')")
//    @Log(title = "计划班次", businessType = BusinessType.INSERT)
    @PostMapping
    public R add(@RequestBody CalShift calShift)
    {
        int count = calShiftService.checkShiftCount(calShift.getPlanId());
        CalPlan plan = calPlanService.selectCalPlanByPlanId(calShift.getPlanId());
        if(UserConstants.CAL_SHIFT_TYPE_SINGLE.equals(plan.getShiftType())&&count>0){
            return R.error("轮班方式为 白班 时只能有一个班次！");
        }
        if(UserConstants.CAL_SHIFT_TYPE_TWO.equals(plan.getShiftType())&&count>1){
            return R.error("轮班方式为 两班倒 时只能有两个班次！");
        }
        if(UserConstants.CAL_SHIFT_TYPE_THREE.equals(plan.getShiftType())&&count>2){
            return R.error("轮班方式为 三班倒 时只能有三个班次！");
        }
        calShiftService.insertCalShift(calShift);
        return R.ok().put("instance","新增成功");
    }

    /**
     * 修改计划班次
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:edit')")
//    @Log(title = "计划班次", businessType = BusinessType.UPDATE)
    @PutMapping
    public R edit(@RequestBody CalShift calShift)
    {
        calShiftService.updateCalShift(calShift);
        return R.ok().put("instance","更新成功");
//        return toAjax(calShiftService.updateCalShift(calShift));
    }

    /**
     * 删除计划班次
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:shift:remove')")
//    @Log(title = "计划班次", businessType = BusinessType.DELETE)
	@DeleteMapping("/{shiftIds}")
    public R remove(@PathVariable Long[] shiftIds)
    {
        calShiftService.deleteCalShiftByShiftIds(shiftIds);
        return R.ok().put("instance","删除成功");
    }

    @GetMapping("/listClockBlock")
    public R listClockBlock(CalTeamshift CalTeamshift)
    {
//        startPage();
//        iClockingBlockService.queryClockingBlockByTemId()
//        List<CalTeamshift> list =iCalTeamshiftService.selectCalTeamshiftList(CalTeamshift);
        CalTeamshift calTeamshiftquery=iCalTeamshiftService.getById(CalTeamshift.getRecordId());
        List<ClockingBlock> list = iClockingBlockService.list(new QueryWrapper<ClockingBlock>().eq("shift_template_id", calTeamshiftquery.getAttr1()).eq("row_index",calTeamshiftquery.getAttr2()).orderByAsc("id"));

        return R.ok().put("list", list);
    }
}
