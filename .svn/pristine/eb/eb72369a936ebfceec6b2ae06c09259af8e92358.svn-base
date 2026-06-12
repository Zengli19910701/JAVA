package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.production.entity.TempTask;
import com.example.demo.production.service.TempTaskService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tempTask")
public class TempTaskController extends BaseController {
    @Autowired
    private TempTaskService tempTaskService;
    @Autowired
    private SecurityUtils securityUtils;

//    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        TempTask tempTask = tempTaskService.getById(id);
        return R.ok().put("instance", tempTask);
    }


//    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<TempTask> page = new Page<>(current, size);
        IPage list = tempTaskService.page(page, new QueryWrapper<>());
        return R.ok().put("page", list);
    }


//    @AceAuth("保存学生对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody TempTask instance) {
        instance.setCreateUserId(securityUtils.getCurrentUserId());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        instance.setCreateTime(new Date());
        if (tempTaskService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


//    @AceAuth("修改学生对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody TempTask instance) {
        TempTask tempTask = tempTaskService.getById(instance.getId());
        if (tempTask.getActualStartTime() != null) {
            return R.error("修改失败 任务已经开始");
        }
        if (tempTaskService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "/accept/{id}", method = RequestMethod.POST)
    public R accept(@PathVariable("id") String id) {
        TempTask tempTask = tempTaskService.getById(id);
        tempTask.setActualStartTime(new Date());
        tempTaskService.updateById(tempTask);
        return R.ok();
    }

    @RequestMapping(value = "/finish/{id}", method = RequestMethod.POST)
    public R finish(@PathVariable("id") String id) {
        TempTask tempTask = tempTaskService.getById(id);
        tempTask.setActualEndTime(new Date());
        tempTaskService.updateById(tempTask);
        return R.ok();
    }

//    @AceAuth("删除学生对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        TempTask tempTask = tempTaskService.getById(idList.get(0));
        if (tempTask.getActualStartTime() != null) {
            return R.error("修改失败 任务已经开始");
        }
        if (tempTaskService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}