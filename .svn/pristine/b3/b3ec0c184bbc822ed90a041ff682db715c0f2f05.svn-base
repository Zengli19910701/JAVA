package com.example.demo.afterservice.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.afterservice.model.*;
import com.example.demo.afterservice.service.StaManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/afterservice/StaManage")
public class StaManageContler {
    @Autowired
    private StaManageService staManageService;

    //    @AceAuth("1.获取计划完成周期表并分页")
    @RequestMapping(value = "/Planfinish",method = RequestMethod.GET)
    public R Planfinish(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        PlanfinishModel searchModel = JSONObject.parseObject(search,PlanfinishModel.class);

        Page<PlanfinishModel> page = new Page<>(current, size);
        IPage<PlanfinishModel> pageList = staManageService.queryPlanfinish(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("1.批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getPlanfinishExcel", method = RequestMethod.GET)
    public R getPlanfinishExcel(@RequestParam(value = "search") String search) {
        PlanfinishModel searchModel = JSONObject.parseObject(search,PlanfinishModel.class);

        List<PlanfinishModel> pageList = staManageService.getPlanfinishExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("2.获取计划类型状态统计表")
    @RequestMapping(value = "/Plantype",method = RequestMethod.GET)
    public R Plantype(@RequestParam(value = "search") String search) {
        PlantypeModel searchModel = JSONObject.parseObject(search,PlantypeModel.class);

        List<PlantypeModel> pageList = staManageService.queryPlantype(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("3.获取管理员计划统计表并分页")
    @RequestMapping(value = "/Planadmin",method = RequestMethod.GET)
    public R Planadmin(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        PlanadminModel searchModel = JSONObject.parseObject(search,PlanadminModel.class);

        Page<PlanadminModel> page = new Page<>(current, size);
        IPage<PlanadminModel> pageList = staManageService.queryPlanadmin(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("3.批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getPlanadminExcel", method = RequestMethod.GET)
    public R getPlanadminExcel(@RequestParam(value = "search") String search) {
        PlanadminModel searchModel = JSONObject.parseObject(search,PlanadminModel.class);

        List<PlanadminModel> pageList = staManageService.getPlanadminExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("4.获取计划主表")
    @RequestMapping(value = "/Plan",method = RequestMethod.GET)
    public R Plan(@RequestParam(value = "search") String search) {
        PlanModel searchModel = JSONObject.parseObject(search,PlanModel.class);

        List<PlanModel> pageList = staManageService.queryPlan(searchModel);
        return R.ok().put("page", pageList);
    }
    @RequestMapping(value = "/PlanLog",method = RequestMethod.GET)
    public R PlanLog(@RequestParam(value = "search") String search) {
        PlanLogModel searchModel = JSONObject.parseObject(search,PlanLogModel.class);

        List<PlanLogModel> pageList = staManageService.queryPlanLog(searchModel);
        return R.ok().put("page", pageList);
    }
    @RequestMapping(value = "/Attendance",method = RequestMethod.GET)
    public R Attendance(@RequestParam(value = "search") String search) {
        AttendanceModel searchModel = JSONObject.parseObject(search,AttendanceModel.class);

        List<AttendanceModel> pageList = staManageService.queryAttendance(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("5.获取区域人员情况表")
    @RequestMapping(value = "/PersonOfAreaStatic",method = RequestMethod.GET)
    public R PersonOfAreaStatic(@RequestParam(value = "search") String search) {
        PersonOfAreaStaticModel searchModel = JSONObject.parseObject(search,PersonOfAreaStaticModel.class);
        List<List<PersonOfAreaStaticModel>> pageList =new ArrayList<>();

        //合计数据表
        List<PersonOfAreaStaticModel> zj = staManageService.queryPersonOfAreaStatic(searchModel);
        pageList.add(zj);

        PersonOfAreaStaticModel searchModel1 = searchModel;
        //中部数据表
        searchModel1.setRemark("中部");
        List<PersonOfAreaStaticModel> zb = staManageService.queryPersonOfAreaStatic(searchModel1);
        pageList.add(zb);
        //中部数据表
        searchModel1.setRemark("北部");
        List<PersonOfAreaStaticModel> bb = staManageService.queryPersonOfAreaStatic(searchModel1);
        pageList.add(bb);
        //中部数据表
        searchModel1.setRemark("南部");
        List<PersonOfAreaStaticModel> nb = staManageService.queryPersonOfAreaStatic(searchModel1);
        pageList.add(nb);

        return R.ok().put("page", pageList);
    }

    //    @AceAuth("6.获取部门人员出差统计表并分页")
    @RequestMapping(value = "/DeptAttendance",method = RequestMethod.GET)
    public R DeptAttendance(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        DeptAttendanceModel searchModel = JSONObject.parseObject(search,DeptAttendanceModel.class);

        Page<DeptAttendanceModel> page = new Page<>(current, size);
        IPage<DeptAttendanceModel> pageList = staManageService.queryDeptAttendance(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("6.批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getDeptAttendanceExcel", method = RequestMethod.GET)
    public R getDeptAttendanceExcel(@RequestParam(value = "search") String search) {
        DeptAttendanceModel searchModel = JSONObject.parseObject(search,DeptAttendanceModel.class);

        List<DeptAttendanceModel> pageList = staManageService.getDeptAttendanceExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("7.获取人员服务统计表并分页")
    @RequestMapping(value = "/UserAttendance",method = RequestMethod.GET)
    public R UserAttendance(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        UserAttendanceModel searchModel = JSONObject.parseObject(search,UserAttendanceModel.class);

        Page<UserAttendanceModel> page = new Page<>(current, size);
        IPage<UserAttendanceModel> pageList = staManageService.queryUserAttendance(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("7.批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getUserAttendanceExcel", method = RequestMethod.GET)
    public R getUserAttendanceExcel(@RequestParam(value = "search") String search) {
        UserAttendanceModel searchModel = JSONObject.parseObject(search,UserAttendanceModel.class);

        List<UserAttendanceModel> pageList = staManageService.getUserAttendanceExcel(searchModel);
        return R.ok().put("page", pageList);
    }
}
