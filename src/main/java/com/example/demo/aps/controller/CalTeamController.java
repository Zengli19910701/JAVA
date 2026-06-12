package com.example.demo.aps.controller;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.aps.entity.ApsShiftTemplate;
import com.example.demo.aps.model.ApsShiftTemplateModel;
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
import com.example.demo.aps.entity.CalTeam;
import com.example.demo.aps.service.ICalTeamService;
import com.example.demo.aps.service.IApsShiftTemplateService;
//import com.ktg.common.annotation.Log;
//import com.ktg.common.core.controller.BaseController;
//import com.ktg.common.core.domain.AjaxResult;
//import com.ktg.common.core.page.TableDataInfo;
//import com.ktg.common.enums.BusinessType;
//import com.ktg.common.utils.poi.ExcelUtil;
//import com.ktg.mes.cal.domain.CalTeam;
//import com.ktg.mes.cal.service.ICalTeamMemberService;
//import com.ktg.mes.cal.service.ICalTeamService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.*;
//
//import javax.servlet.http.HttpServletResponse;
//import java.util.List;

/**
 * 班组Controller
 * 
 * @author yinjinlu
 * @date 2022-06-05
 */
@RestController
@RequestMapping("/mes/cal/team")
public class CalTeamController extends BaseController
{
    @Autowired
    private ICalTeamService calTeamService;
    @Autowired
    private IApsShiftTemplateService iApsShiftTemplateService;

//    @Autowired
//    private ICalTeamMemberService calTeamMemberService;

    /**
     * 查询班组列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:list')")
    @GetMapping("/list")
    public R list(CalTeam calTeam)
    {
//        startPage();
        List<CalTeam> list = calTeamService.selectCalTeamList(calTeam);
        return R.ok().put("list", list);
    }

    /**
     * 查询所有班组列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:list')")
    @GetMapping("/listAll")
    public R listAll(){
        CalTeam  calTeam= new CalTeam();
        List<CalTeam> list = calTeamService.selectCalTeamList(calTeam);
//        return AjaxResult.success(list);
        return  R.ok().put("list", list);
    }

    /**
     * 导出班组列表
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:export')")
//    @Log(title = "班组", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CalTeam calTeam)
//    {
//        List<CalTeam> list = calTeamService.selectCalTeamList(calTeam);
//        ExcelUtil<CalTeam> util = new ExcelUtil<CalTeam>(CalTeam.class);
//        util.exportExcel(response, list, "班组数据");
//    }

    /**
     * 获取班组详细信息
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:query')")
    @RequestMapping(value = "/{teamId}", method = RequestMethod.GET)
    public R getInfo(@PathVariable("teamId") Long teamId)
    {
        CalTeam calTeam= calTeamService.selectCalTeamByTeamId(teamId);
//        return R.success(calTeamService.selectCalTeamByTeamId(teamId));
        return R.ok().put("instance", calTeam);
    }

    /**
     * 新增班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:add')")
//    @Log(title = "班组", businessType = BusinessType.INSERT)
    @RequestMapping(method = RequestMethod.POST)
    public R add(@RequestBody CalTeam calTeam)
    {
        calTeamService.save(calTeam);
        return R.ok().put("instance","新增成功");
    }

    /**
     * 修改班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:edit')")
//    @Log(title = "班组", businessType = BusinessType.UPDATE)
    @RequestMapping(method = RequestMethod.PUT)
    public R edit(@RequestBody CalTeam calTeam)
    {

        calTeamService.updateCalTeam(calTeam);
        return R.ok().put("instance","更新成功");
    }

    /**
     * 删除班组
     */
//    @PreAuthorize("@ss.hasPermi('mes:cal:team:remove')")
//    @Log(title = "班组", businessType = BusinessType.DELETE)
//    @Transactional
//	@DeleteMapping("/{teamIds}")
    @RequestMapping(value = "/{teamIds}", method = RequestMethod.DELETE)
    public R remove(@PathVariable Long[] teamIds)
    {
//        for (Long teamId:teamIds
//             ) {
//            calTeamMemberService.deleteByTeamId(teamId);
//        }
        calTeamService.deleteCalTeamByTeamIds(teamIds);
        return R.ok().put("instance","删除成功");
    }

    @GetMapping("/apsShiftTemplist")
    public R listAllShiftTemp(){
        ApsShiftTemplate  apsShiftTemplate= new ApsShiftTemplate();
        List<ApsShiftTemplate> list = iApsShiftTemplateService.selectApsShiftTemplateList(apsShiftTemplate);
        return  R.ok().put("list", list);
    }

//    @GetMapping("/listAll")
//    public R listAll(){
//        CalTeam  calTeam= new CalTeam();
//        List<CalTeam> list = calTeamService.selectCalTeamList(calTeam);
////        return AjaxResult.success(list);
//        return  R.ok().put("list", list);
//    }
}
