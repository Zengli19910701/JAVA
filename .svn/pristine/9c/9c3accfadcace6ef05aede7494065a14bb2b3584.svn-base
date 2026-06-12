package com.example.demo.aps.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import com.csicit.ace.common.utils.server.R;
//import cn.hutool.core.collection.CollUtil;
import com.csicit.ace.bpm.controller.BaseController;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.aps.entity.CalHoliday;
import com.example.demo.aps.service.ICalHolidayService;

/**
 * 节假日设置Controller
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
@RestController
@RequestMapping("/mes/cal/calholiday")
public class CalHolidayController extends BaseController {
    @Autowired
    private ICalHolidayService calHolidayService;

    /**
     * 查询节假日设置列表
     */
    @GetMapping("/list")
    public R list(CalHoliday calHoliday)
    {
        List<CalHoliday> list = calHolidayService.selectCalHolidayList(calHoliday);
        return  R.ok().put("list", list);
    }

//    /**
//     * 导出节假日设置列表
//     */
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalHoliday calHoliday)
//    {
//        List<CalHoliday> list = calHolidayService.selectCalHolidayList(calHoliday);
//        ExcelUtil<CalHoliday> util = new ExcelUtil<CalHoliday>(CalHoliday.class);
//        util.exportExcel(response, list, "节假日设置数据");
//    }

    /**
     * 获取节假日设置详细信息
     */
//    @GetMapping(value = "/{holidayId}")
//    public AjaxResult getInfo(@PathVariable("holidayId") Long holidayId)
//    {
//        return AjaxResult.success(calHolidayService.selectCalHolidayByHolidayId(holidayId));
//    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R getInfo(@PathVariable("id") Long holidayId) {
        CalHoliday calHoliday = calHolidayService.selectCalHolidayByHolidayId(holidayId);
        return R.ok().put("instance", calHoliday);
    }

//    /**
//     * 新增节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calholiday:add')")
////    @Log(title = "节假日设置", businessType = BusinessType.INSERT)
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody CalHoliday calHoliday) {
//    public AjaxResult add(@RequestBody CalHoliday calHoliday)
//    {
        CalHoliday param = new CalHoliday();
        param.setTheDay(calHoliday.getTheDay());
        List<CalHoliday> days = calHolidayService.selectCalHolidayList(param);
        if(days.size()>0){
            calHoliday.setHolidayId(days.get(0).getHolidayId());
            calHolidayService.updateCalHoliday(calHoliday);
            return R.ok().put("instance","设置成功");
        }else{
            calHolidayService.save(calHoliday);
            return  R.ok().put("instance","设置成功");
        }
    }
//
//    /**
//     * 修改节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calholiday:edit')")
////    @Log(title = "节假日设置", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public AjaxResult edit(@RequestBody CalHoliday calHoliday)
//    {
//        return AjaxResult.success(calHolidayService.updateCalHoliday(calHoliday));
//    }
//
//    /**
//     * 删除节假日设置
//     */
////    @PreAuthorize("@ss.hasPermi('mes:cal:calholiday:remove')")
////    @Log(title = "节假日设置", businessType = BusinessType.DELETE)
//	@DeleteMapping("/{holidayIds}")
//    public AjaxResult remove(@PathVariable Long[] holidayIds)
//    {
//        return AjaxResult.success(calHolidayService.deleteCalHolidayByHolidayIds(holidayIds));
//    }
}
