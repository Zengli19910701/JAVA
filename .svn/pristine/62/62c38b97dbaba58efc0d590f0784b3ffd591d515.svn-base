package com.example.demo.djgl.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.djgl.entity.Assessment;
import com.example.demo.djgl.model.AssessmentModel;
import com.example.demo.djgl.service.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/Assessment")
public class AssessmentController extends BaseController {
    @Autowired
    private AssessmentService assessmentService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "searchModel") String search) {
        AssessmentModel searchModel = JSONObject.parseObject(search,AssessmentModel.class);
        Page<AssessmentModel> page = new Page<>(current, size);
        IPage<AssessmentModel> pageList = assessmentService.queryFileList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导入，新增项目信息")
    @RequestMapping(value = "/Allupdate", method = RequestMethod.POST)
    public R save(@RequestBody Assessment[] data) {
        //校验时间是否已经存在
        Assessment getone = data[0];
        if (getone.getPeriodNum()!=null){
            List<Object> bas = assessmentService.listObjs(new QueryWrapper<Assessment>().eq("period_num", getone.getPeriodNum()));
            if (bas.size()>0){
                return R.error("时间已经存在，请勿重复导入");
            }
        }if (getone.getQuarterNum()!=null){
            List<Object> bas = assessmentService.listObjs(new QueryWrapper<Assessment>().eq("quarter_num", getone.getQuarterNum()));
            if (bas.size()>0){
                return R.error("时间已经存在，请勿重复导入");
            }
        }
        //批量导入数据
        int i=0;
        for (i=0;i<data.length;i++){
            Assessment instance = data[i];
            instance.setOrganizationId(assessmentService.getOrgId(instance.getAssessName(),instance.getAssessContent()));
            instance.setAssessContent(null);
            assessmentService.save(instance);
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
        Assessment getOne = assessmentService.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Assessment instance) {

        List<Object> basProject = assessmentService.listObjs(new QueryWrapper<Assessment>().eq("organization_id", instance.getOrganizationId()));
        if (basProject.size() > 0)
        {
            return R.error("部门信息已存在 不可重复添加");
        }
        else
        {
            Assessment project = assessmentService.getOne(new QueryWrapper<Assessment>().orderByDesc("assessment_id"));
            instance.setAssessmentId(project.getAssessmentId()+1);
            if (assessmentService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Assessment instance)
    {
        if (assessmentService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Assessment> wrapper = new QueryWrapper<>();
        wrapper.in("assessment_id", idList);
        assessmentService.remove(wrapper);
        if (assessmentService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
