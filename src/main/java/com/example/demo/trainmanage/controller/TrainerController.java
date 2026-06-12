package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.trainmanage.entity.Trainer;
import com.example.demo.trainmanage.model.TrainerModel;
import com.example.demo.trainmanage.service.TrainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/trainmanage/trainer")
public class TrainerController {
    //    培训人员
    @Autowired
    private TrainerService trainerService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        TrainerModel searchModel = JSONObject.parseObject(search,TrainerModel.class);

        Page<TrainerModel> page = new Page<>(current, size);
        IPage<TrainerModel> pageList = trainerService.queryTrainerList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        TrainerModel searchModel = JSONObject.parseObject(search,TrainerModel.class);

        List<TrainerModel> pageList = trainerService.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Trainer getOne = trainerService.getById(id);
        return R.ok().put("instance", getOne);
    }
    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Trainer instance) {
        List<Object> basProject = trainerService.listObjs(new QueryWrapper<Trainer>().eq("course_id", instance.getCourseId()).eq("trainuser_id", instance.getTrainuserId()));
        if (basProject.size() > 0){
            return R.error("课程里面已存在添加了人员，不可重复添加");
        }else{
            instance.setExtraStudent(true);
            if (trainerService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Trainer instance) {
        if (trainerService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Trainer> wrapper = new QueryWrapper<>();
        wrapper.in("trainer_id", idList);
        trainerService.remove(wrapper);
        if (trainerService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
