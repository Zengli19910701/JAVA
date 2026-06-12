package com.example.demo.djgl.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.djgl.entity.Publicity;
import com.example.demo.djgl.model.PublicityModel;
import com.example.demo.djgl.service.PublicityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/Publicity")
public class PublicityController extends BaseController {
    @Autowired
    private PublicityService publicityService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "searchModel") String search) {
        PublicityModel searchModel = JSONObject.parseObject(search,PublicityModel.class);
        Page<PublicityModel> page = new Page<>(current, size);
        IPage<PublicityModel> pageList = publicityService.queryFileList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导入，新增项目信息")
    @RequestMapping(value = "/Allupdate", method = RequestMethod.POST)
    public R save(@RequestBody Publicity[] data) {
        //校验时间是否已经存在
        Publicity getone = data[0];
        List<Object> bas = publicityService.listObjs(new QueryWrapper<Publicity>().eq("period_num", getone.getPeriodNum()));
        if (bas.size()>0){
            return R.error("时间已经存在，请勿重复导入");
        }
        //批量导入数据
        int i=0;
        for (i=0;i<data.length;i++){
            Publicity instance = data[i];
            List<Object> basProject = publicityService.listObjs(new QueryWrapper<Publicity>().eq("dept_name", instance.getDeptName()).eq("period_num", instance.getPeriodNum()));
            if (basProject.size()>0){
                System.out.println("部门："+instance.getDeptName()+"，日期："+instance.getPeriodNum()+"数据已存在");
            }else {
                publicityService.save(instance);
            }
        }
        if (i == data.length){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }else {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Publicity getOne = publicityService.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Publicity instance) {

        List<Object> basProject = publicityService.listObjs(new QueryWrapper<Publicity>().eq("dept_name", instance.getDeptName()));
        if (basProject.size() > 0)
        {
            return R.error("项目名称已存在 不可重复使用");
        }
        else
        {
            Publicity project = publicityService.getOne(new QueryWrapper<Publicity>().orderByDesc("publicity_id"));
            instance.setPublicityId(project.getPublicityId()+1);
            if (publicityService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Publicity instance)
    {
        if (publicityService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Publicity> wrapper = new QueryWrapper<>();
        wrapper.in("publicity_id", idList);
        publicityService.remove(wrapper);
        if (publicityService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
