package com.example.demo.logistics.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.logistics.entity.Project;
import com.example.demo.logistics.mapper.ProjectMapper;
import com.example.demo.logistics.model.ProjectModel;
import com.example.demo.logistics.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/logistics/Project")
public class ProjectController extends BaseController {
    @Autowired
    private ProjectService projectService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<ProjectModel> page = new Page<>(current, size);
        IPage<ProjectModel> pageList = projectService.queryProjectList(page, search);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导入，新增项目信息")
    @RequestMapping(value = "/Allupdate", method = RequestMethod.POST)
    public R save(@RequestBody Project [] data) {
        //清空工号库
        QueryWrapper<Project> wrapper = new QueryWrapper<>();
        wrapper.isNotNull("project_name");
        projectService.remove(wrapper);
        //批量导入数据
        int i=0;
        for (i=0;i<data.length;i++){
            Project instance = data[i];
            instance.setProjectId(i+1);
            projectService.save(instance);
        }
        if (i == data.length){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }else {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search", defaultValue = "") String search) {
        List<ProjectModel> pageList = projectService.getAlltoExcel(search);
        return R.ok().put("page", pageList);
    }



    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Project getOne = projectService.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Project instance) {

        List<Object> basProject = projectService.listObjs(new QueryWrapper<Project>().eq("project_name", instance.getProjectName()));
        if (basProject.size() > 0)
        {
            return R.error("项目名称已存在 不可重复使用");
        }
        else
        {
            Project project = projectService.getOne(new QueryWrapper<Project>().orderByDesc("project_id"));
            instance.setProjectId(project.getProjectId()+1);
            if (projectService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Project instance)
    {
        if (projectService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Project> wrapper = new QueryWrapper<>();
        wrapper.in("project_id", idList);
        projectService.remove(wrapper);
        if (projectService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
