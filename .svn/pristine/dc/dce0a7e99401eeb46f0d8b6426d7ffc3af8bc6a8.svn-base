package com.example.demo.basic.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.model.BasProjectModel;
import com.example.demo.basic.service.BasProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/basProject")
public class BasProjectController {

    @Autowired
    private BasProjectService basProjectService;

    @Autowired
    private SecurityUtils securityUtils;


    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<BasProjectModel> page = new Page<>(current, size);
        IPage<BasProjectModel> pageList = basProjectService.queryBasProjectList(page, ds);
        return R.ok().put("page", pageList);
    }

    //获取非MES上线工号，用于生产订单新增
    @RequestMapping(value = "/getUnMESProjects", method = RequestMethod.GET)
    public R getUnMESProjects(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "10") Integer size,
                              @RequestParam(value = "search") String search) {
        Page<BasProjectModel> page = new Page<>(current, size);
        IPage<BasProjectModel> pageList = basProjectService.getUnMESProjectList(page,search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasProject basProject = basProjectService.getById(id);
        return R.ok().put("instance", basProject);
    }

    @RequestMapping(value = "/getNextProjectNo", method = RequestMethod.GET)
    public R getNextCode() {
        BasProject basProject = basProjectService.getOne(new QueryWrapper<BasProject>().orderByDesc("project_no"));
        if (basProject == null) {
            return R.ok().put("projectNo", "2101000933");
        } else {
            return R.ok().put("projectNo", (Integer.parseInt(basProject.getProjectNo()) + 1));
        }
    }

    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasProject instance) {
        List<Object> basProject = basProjectService.listObjs(new QueryWrapper<BasProject>().eq("project_no", instance.getProjectNo()));
        if (basProject.size() > 0) {
            return R.error("项目编码已存在 不可重复使用");
        } else {
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            instance.setCreateTime(new Date());
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            if (basProjectService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasProject instance)
    {
        QueryWrapper<BasProject> wrapper = new QueryWrapper<>();
        wrapper.in("project_no", instance.getProjectNo());
        if (basProjectService.update(instance,wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasProject> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList).eq("is_on_mes","false");
       // basProjectService.remove(wrapper);
        if (basProjectService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
