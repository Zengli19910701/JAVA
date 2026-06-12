package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.trainmanage.entity.Exam;
import com.example.demo.trainmanage.model.ExamModel;
import com.example.demo.trainmanage.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/trainmanage/exam")
public class ExamController extends BaseController {
    //试题
    @Autowired
    private ExamService examService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        ExamModel searchModel = JSONObject.parseObject(search,ExamModel.class);

        Page<ExamModel> page = new Page<>(current, size);
        IPage<ExamModel> pageList = examService.queryExam(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导入，新增项目信息")
    @RequestMapping(value = "/Allupdate", method = RequestMethod.POST)
    public R save(@RequestBody Exam [] data) {
        //批量导入数据
        int i=0;
        for (i=0;i<data.length;i++){
            Exam instance = data[i];
            examService.save(instance);
            Exam e = examService.getOne(new QueryWrapper<Exam>().eq("content", instance.getContent()).eq("topic",instance.getTopic()).orderByDesc("id"));
            e.setTopicId(e.getId());
//            删除字符串中所有空白字符（不仅仅是前后的空格），你可以使用正则表达式来替换掉所有空格：
//            String str = " hello  world ";
//            String noSpaceStr = str.replaceAll("\\s+", "");
//            System.out.println(noSpaceStr); // 输出 "helloworld"
            String noSpaceStr = e.getType().replaceAll("\\s+", "");
            e.setType(noSpaceStr);
            examService.updateById(e);
        }
        if (i == data.length){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }else {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        ExamModel searchModel = JSONObject.parseObject(search,ExamModel.class);

        List<ExamModel> pageList = examService.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("获取题目主题列表")
    @RequestMapping(value = "/getTopicList", method = RequestMethod.GET)
    public R queryserviceTypeList() {
        List<ExamModel> pageList = examService.getTopicList();
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Exam getOne = examService.getById(id);
        return R.ok().put("instance", getOne);
    }
    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Exam instance) {
        List<Object> basProject = examService.listObjs(new QueryWrapper<Exam>().eq("topic_id", instance.getTopicId()));
        if (basProject.size() > 0)
        {
            return R.error("试题已存在 不可重复添加");
        }
        else
        {
            if (examService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Exam instance) {
        if (examService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Exam> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        examService.remove(wrapper);
        if (examService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
