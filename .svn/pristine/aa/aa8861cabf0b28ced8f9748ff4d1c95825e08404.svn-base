package com.example.demo.afterservice.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.afterservice.entity.AreaCity;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.entity.PlanStatus;
import com.example.demo.afterservice.entity.ServiceType;
import com.example.demo.afterservice.mapper.PlanMapper;
import com.example.demo.afterservice.model.AttendanceModel;
import com.example.demo.afterservice.model.PlanModel;
import com.example.demo.afterservice.service.PlanService;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.model.TaskModel;
import com.example.demo.logistics.service.TaskService;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/afterservice/Plan")
public class PlanController extends BaseController {
    @Autowired
    private PlanService planService;

    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        PlanModel searchModel = JSONObject.parseObject(search,PlanModel.class);
        Page<PlanModel> page = new Page<>(current, size);
        IPage<PlanModel> pageList = planService.queryTaskList(page, searchModel);
        List<PlanModel> list = pageList.getRecords();
        for (int i = 0; i < list.size(); i++) {
//            Long areacityId = list.get(i).getAreacityId();
//            if(areacityId!=null) {
//                AreaCity areacity =
//                areaCityid=areacity.getCityId().toString();
//                areaCityname =areacity.getRemark();
//            }
            String planStatusname = list.get(i).getPlanStatus().getName();
            list.get(i).setPlanStatusName(planStatusname);
        }
        pageList.setRecords(list);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        PlanModel searchModel = JSONObject.parseObject(search,PlanModel.class);

        Page<PlanModel> page = new Page<>(1, 10);
        IPage<PlanModel> pageList = planService.queryTaskList(page, searchModel);

        Page<PlanModel> page1 = new Page<>(1, pageList.getTotal());
        IPage<PlanModel> pageList1 = planService.queryTaskList(page1, searchModel);
        List<PlanModel> list = pageList1.getRecords();
        for (int i = 0; i < list.size(); i++) {
//            Long areacityId = list.get(i).getAreacityId();
//            if(areacityId!=null) {
//                AreaCity areacity =
//                areaCityid=areacity.getCityId().toString();
//                areaCityname =areacity.getRemark();
//            }
            String planStatusname = list.get(i).getPlanStatus().getName();
            list.get(i).setPlanStatusName(planStatusname);
        }
        return R.ok().put("page", list);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/queryprovincelist", method = RequestMethod.GET)
    public R queryprovincelist() {
        List<AreaCity> pageList = planService.getprovincelist();
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/queryserviceTypeList", method = RequestMethod.GET)
    public R queryserviceTypeList() {
        List<AreaCity> pageList = planService.getprovincelist();
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/queryareacList", method = RequestMethod.GET)
    public R queryareacList(@RequestParam(value = "areapro", defaultValue = "") String areapro) {
        List<AreaCity> pageList = planService.getcity(areapro);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getareaCity", method = RequestMethod.GET)
    public R getareaCity(@RequestParam(value = "areapro", defaultValue = "") String areapro,
                         @RequestParam(value = "areac", defaultValue = "") String areac) {

        AreaCity areacity = planService.getAreabypc(areapro,areac);
        JSONObject rbObject = new JSONObject();
        if(areacity!=null) {
            Long city_id=areacity.getCityId();
            String remark=areacity.getRemark();
            rbObject.put("city_id", city_id);
            rbObject.put("remark", remark);
        }
        return R.ok().put("page", rbObject);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getserviceTypeList", method = RequestMethod.GET)
    public R getserviceTypeList() {

        JSONArray tbArray = new JSONArray();
        JSONObject proObj1 = new JSONObject();
        proObj1.put("value","0");		//区域编号
        proObj1.put("text", " ");	//区域名称
        tbArray.add(proObj1);

        List<ServiceType> stp = null;
        stp = planService.getAllServiceType();

        if(stp!=null&&stp.size()>0)
        {

//            for(ServiceType st:stp)
//            {
//                JSONObject rbObject = new JSONObject();		//存放服务类型的json对象
//                String serviceTypeNum = st.getServiceTypeNum();
//                Long serviceTypeId = st.getServiceTypeId();
//                String serviceTypeName=st.getServiceTypeName();
//                rbObject.put("value", serviceTypeId);
////					rbObject.put("serviceTypeNum", serviceTypeNum);
//                rbObject.put("text", serviceTypeName);
//
//                tbArray.add(rbObject);
//            }
            return R.ok().put("page", stp);

        }else {
            return R.error("服务类型数据库为空");
        }
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/selectserviceType", method = RequestMethod.GET)
    public R selectserviceType(@RequestParam(value = "servicetypeId", defaultValue = "") String servicetypeId,
                               @RequestParam(value = "servicetype", defaultValue = "") String servicetype) {

        String serviceTypeName = servicetype;

        String num = planService.getplannum(servicetypeId);
        String year=num.substring(0, 4);
        String bh=num.substring(4, 8);
        String plannum=year+'-'+serviceTypeName+'-'+bh;

        return R.ok().put("page", plannum);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getuserList", method = RequestMethod.GET)
    public R getuserList() {
        List<PlanModel> pageList = planService.getshadmin();
        return R.ok().put("page", pageList);
    }


    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Plan task = planService.getById(id);

        PlanModel instance = new PlanModel();
        try {
            BeanUtils.copyProperties(instance, task);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // 处理异常
            System.out.println(e);
        }
        String username= planService.getUserNameByStaffNo(task.getUserId());
        instance.setUserName(username);
        String planStatusname = task.getPlanStatus().getName();
        instance.setPlanStatusName(planStatusname);
        String areaName= planService.getAreaNameByid(task.getAreacityId());
        instance.setAreaName(areaName);
        return R.ok().put("instance", instance);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody PlanModel instance) {

        instance.setPlanStatus(PlanStatus.fromName(instance.getPlanStatusName()));
        instance.setCreateTime(new Date());
        long createId = planService.getUserIdByStaffNo(securityUtils.getCurrentUser().getStaffNo());
        instance.setCreateId(createId);

        Plan plan = new Plan();
        try {
            BeanUtils.copyProperties(plan, instance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // 处理异常
            System.out.println(e);
        }
        plan.setPlanStatus(PlanStatus.fromName(instance.getPlanStatusName()));
        plan.setServicetypeId(instance.getServicetypeId());


        List<Object> basProject = planService.listObjs(new QueryWrapper<Plan>().eq("plan_num", instance.getPlanNum()));
        if (basProject.size() > 0)
        {
            return R.error("服务计划编号已存在 不可重复使用");
        }
        else
        {
            if (planService.save(plan))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody PlanModel instance)
    {
        long createId = planService.getUserIdByStaffNo(securityUtils.getCurrentUser().getStaffNo());
        if (createId != instance.getCreateId()){
            return R.error("只能修改本人创建的计划");
        }
        instance.setPlanStatus(PlanStatus.fromName(instance.getPlanStatusName()));
        long updateId = planService.getUserIdByStaffNo(securityUtils.getCurrentUser().getStaffNo());
        instance.setUpdateId(updateId);

        Plan plan = new Plan();
        try {
            BeanUtils.copyProperties(plan, instance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // 处理异常
            System.out.println(e);
        }
        plan.setPlanStatus(PlanStatus.fromName(instance.getPlanStatusName()));
        plan.setServicetypeId(instance.getServicetypeId());
        if (planService.updateById(plan)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        for (int i = 0 ; i<idList.size();i++){
            Plan plan = planService.getById(idList.get(i));
            long createId = planService.getUserIdByStaffNo(securityUtils.getCurrentUser().getStaffNo());
            if (createId != plan.getCreateId()){
                return R.error("只能删除本人创建的计划");
            }
        }

        QueryWrapper<Plan> wrapper = new QueryWrapper<>();
        wrapper.in("plan_id", idList);
        planService.remove(wrapper);
        if (planService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
