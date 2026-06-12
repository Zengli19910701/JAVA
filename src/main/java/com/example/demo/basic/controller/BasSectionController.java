package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasSection;
import com.example.demo.basic.model.BasSectionModel;
import com.example.demo.basic.model.SectionIdNameModel;
import com.example.demo.basic.service.BasSectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/basSection")
public class BasSectionController extends BaseController {
    @Autowired
    private BasSectionService basSectionService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasSection basSection = basSectionService.getById(id);
        return R.ok().put("instance", basSection);
    }


    @RequestMapping(value = "querySectionList",method = RequestMethod.GET)
    public R querySectionList(@RequestParam(value = "current",defaultValue = "1") Integer current,
                              @RequestParam(value = "size",defaultValue = "10") Integer size,
                              @RequestParam(value = "search") String search) {

        Page<BasSectionModel> page = new Page<>(current,size);
        IPage<BasSectionModel> pageList = basSectionService.querySectionList(page,search);
        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "querySectionIdAndName",method = RequestMethod.GET)
    public R querySectionIdAndName() {
        List<SectionIdNameModel> list = basSectionService.querySectionIdAndName();
        return R.ok().put("list", list);
    }


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasSection instance) {
        if (basSectionService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasSection instance) {
        if (basSectionService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasSection> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasSection basSection = new BasSection();
        basSection.setHideFlag(1);
        if (basSectionService.update(basSection, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}