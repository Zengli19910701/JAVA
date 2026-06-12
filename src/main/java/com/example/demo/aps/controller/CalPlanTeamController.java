package com.example.demo.aps.controller;

//import com.ktg.common.annotation.Log;
//import com.ktg.common.constant.UserConstants;
//import com.ktg.common.core.controller.BaseController;
//import com.ktg.common.core.domain.AjaxResult;
//import com.ktg.common.core.page.TableDataInfo;
//import com.ktg.common.enums.BusinessType;
//import com.ktg.common.utils.poi.ExcelUtil;
//import com.ktg.mes.cal.domain.CalPlanTeam;
//import com.ktg.mes.cal.service.ICalPlanTeamService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.example.demo.aps.entity.CalPlanTeam;
import com.example.demo.aps.entity.CalTeam;
import com.example.demo.aps.service.ICalPlanTeamService;
import com.example.demo.aps.service.ICalTeamService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.csicit.ace.common.utils.server.R;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import com.csicit.ace.bpm.controller.BaseController;
/**
 * 计划班组Controller
 * 
 * @author yinjinlu
 * @date 2022-06-07
 */
@RestController
@RequestMapping("/mes/cal/planteam")
public class CalPlanTeamController extends BaseController
{
    @Autowired
    private ICalPlanTeamService calPlanTeamService;
    @Autowired
    private ICalTeamService calTeamService;
    /**
     * 查询计划班组列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:list')")
    @GetMapping("/list")
    public R list(CalPlanTeam calPlanTeam)
    {
//        startPage();
        List<CalPlanTeam> list = calPlanTeamService.selectCalPlanTeamList(calPlanTeam);
//        return getDataTable(list);
        return R.ok().put("list", list);
    }

    /**
     * 导出计划班组列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:export')")
//    @Log(title = "计划班组", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalPlanTeam calPlanTeam)
//    {
//        List<CalPlanTeam> list = calPlanTeamService.selectCalPlanTeamList(calPlanTeam);
//        ExcelUtil<CalPlanTeam> util = new ExcelUtil<CalPlanTeam>(CalPlanTeam.class);
//        util.exportExcel(response, list, "计划班组数据");
//    }

    /**
     * 获取计划班组详细信息
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:query')")
//    @GetMapping(value = "/{recordId}")
    @RequestMapping(value = "/{recordId}", method = RequestMethod.GET)
    public R getInfo(@PathVariable("recordId") Long recordId)
    {
        CalPlanTeam calPlanTeam= calPlanTeamService.selectCalPlanTeamByRecordId(recordId);
//        return R.success(calPlanTeamService.selectCalPlanTeamByRecordId(recordId));
        return R.ok().put("instance", calPlanTeam);
    }

    /**
     * 新增计划班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:add')")
//    @Log(title = "计划班组", businessType = BusinessType.INSERT)
//    @PostMapping
    @RequestMapping(method = RequestMethod.POST)
    public R add(@RequestParam(value = "teamIds") String teamIds,
                 @RequestParam(value = "planId") String planId,
                 @RequestParam(value = "calendarType") String calendarType)
    {
//        if (UserConstants.NOT_UNIQUE.equals(calPlanTeamService.checkPlanTeamUnique(calPlanTeam))) {
//            return AjaxResult.error("班组已添加，不能重复添加！");
//        }
          JSONArray teamIdlist=JSON.parseArray(teamIds);
          for (int i = 0; i <teamIdlist.size() ; i++) {
              CalTeam calTeam=calTeamService.getById(teamIdlist.get(i).toString());
              CalPlanTeam param = new CalPlanTeam();
              param.setPlanId(planId);
              param.setTeamId(calTeam.getTeamId());
              param.setTeamCode(calTeam.getTeamCode());
              param.setTeamName(calTeam.getTeamName());
              calPlanTeamService.insertCalPlanTeam(param);
          }
        return R.ok().put("instance","新增成功");
    }

    /**
     * 修改计划班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:edit')")
//    @Log(title = "计划班组", businessType = BusinessType.UPDATE)
//    @PutMapping
    @RequestMapping(method = RequestMethod.PUT)
    public R edit(@RequestBody CalPlanTeam calPlanTeam)
    {
        calPlanTeamService.updateCalPlanTeam(calPlanTeam);
        return R.ok().put("instance","更新成功");
    }

    /**
     * 删除计划班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:planteam:remove')")
//    @Log(title = "计划班组", businessType = BusinessType.DELETE)
//	@DeleteMapping("/{recordIds}")
    @RequestMapping(value = "/{recordIds}", method = RequestMethod.DELETE)
    public R remove(@PathVariable String recordIds)
    {
        calPlanTeamService.deleteCalPlanTeamByRecordId(recordIds);
        return R.ok().put("instance","删除成功");
    }
    /**
     * 修改"班" "假" 模式转换
     */

}
