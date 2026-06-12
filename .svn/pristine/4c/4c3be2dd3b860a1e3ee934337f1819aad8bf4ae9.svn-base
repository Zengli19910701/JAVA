package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.afterservice.service.PlanService;
import com.example.demo.trainmanage.entity.Papers;
import com.example.demo.trainmanage.model.PapersModel;
import com.example.demo.trainmanage.service.ExamService;
import com.example.demo.trainmanage.service.PapersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

@RestController
@RequestMapping("/trainmanage/papers")
public class PapersController extends BaseController {
    //试卷
    @Autowired
    private PapersService papersService;

    @Autowired
    private PlanService planService;
    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        PapersModel searchModel = JSONObject.parseObject(search,PapersModel.class);

        Page<PapersModel> page = new Page<>(current, size);
        IPage<PapersModel> pageList = papersService.queryPapers(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        PapersModel searchModel = JSONObject.parseObject(search,PapersModel.class);

        List<PapersModel> pageList = papersService.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Papers getOne = papersService.getById(id);
        return R.ok().put("instance", getOne);
    }
    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Papers instance) {
        List<Object> basProject = papersService.listObjs(new QueryWrapper<Papers>().eq("pname", instance.getPname()));
        if (basProject.size() > 0){
            return R.error("试卷名称已存在 不可重复添加");
        }else{
            instance.setCreatetime(new Date());
            long createId = planService.getUserIdByStaffNo(securityUtils.getCurrentUser().getStaffNo());
            instance.setCreater(createId);
            String creater = planService.getUserNameByStaffNo(createId);
            instance.setCreat(creater);
            instance.setLx("自动");
            //新增考试人员范围
//            papersService.insertRanges(instance.getRanges(),instance.getPlimit());
//            //日期时间转换为东八区的时间戳
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            sdf.setTimeZone(TimeZone.getTimeZone("GMT+8"));
//            String effectTimeString = sdf.format(instance.getEffecttime());
//            String invalidTimeString = sdf.format(instance.getInvalidtime());
            //新增考试分数
            papersService.insertScore(instance.getPId(),instance.getEffecttime(),instance.getInvalidtime(),instance.getRanges(),instance.getPname());
            if (papersService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Papers instance) {
        //修改考试分数
        papersService.updateScore(instance.getPId(),instance.getEffecttime(),instance.getInvalidtime());
        if (papersService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Papers> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        //删除考试分数
        List<Papers> getOne = papersService.list(new QueryWrapper<Papers>().in("id", idList));
        for (int i = 0;i<getOne.size();i++){
            papersService.deleteScore(getOne.get(i).getPId());
        }
        if (papersService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}