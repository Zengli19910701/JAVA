package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.model.BasSingleinfoModel;
import com.example.demo.basic.service.BasSingleinfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/basSingleinfo")
public class BasSingleinfoController {
    @Autowired
    private BasSingleinfoService basSingleinfoService;

    //    @AceAuth("获取单件信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<BasSingleinfoModel> page = new Page<>(current, size);
        IPage<BasSingleinfoModel> pageList = basSingleinfoService.querySingleinfoList(page, search);
        return R.ok().put("page", pageList);
    }

    //        @AceAuth("获取单个")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasSingleinfo basSingleinfo = basSingleinfoService.getById(id);
        return R.ok().put("instance", basSingleinfo);
    }


    //    @AceAuth("新增对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasSingleinfo instance) {

        List<Object> basSingle = basSingleinfoService.listObjs(new QueryWrapper<BasSingleinfo>().eq("single_no", instance.getSingleNo()));
        if (basSingle.size() > 0) {
            return R.error("单件编码已存在 不可重复使用");
        } else {
            if (basSingleinfoService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasSingleinfo instance) {
        if (basSingleinfoService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasSingleinfo> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basSingleinfoService.remove(wrapper);
        if (basSingleinfoService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
