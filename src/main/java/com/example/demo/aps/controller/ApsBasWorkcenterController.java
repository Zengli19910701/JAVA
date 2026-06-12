package com.example.demo.aps.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.aps.model.ApsBasWorkcenterModel;
import com.example.demo.aps.service.ApsBasWorkcenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/apsBasWorkcenter")
public class ApsBasWorkcenterController {

    @Autowired
    private ApsBasWorkcenterService apsBasWorkcenterService;

    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取工作中心并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<ApsBasWorkcenterModel> page = new Page<>(current, size);
        IPage<ApsBasWorkcenterModel> pageList = apsBasWorkcenterService.queryBasWorkcenterList(page, search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个工作中心信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ApsBasWorkcenter apsBasWorkcenter = apsBasWorkcenterService.getById(id);
        return R.ok().put("instance", apsBasWorkcenter);
    }
    @RequestMapping(value = "/getone", method = RequestMethod.GET)
    public R getone(@RequestParam(value = "id") String id) {
        ApsBasWorkcenter apsBasWorkcenter = apsBasWorkcenterService.getById(id);
        return R.ok().put("instance", apsBasWorkcenter);
    }
    @AceAuth("新增工作中心")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ApsBasWorkcenter instance) {

        List<Object> basWorkcenter = apsBasWorkcenterService.listObjs(new QueryWrapper<ApsBasWorkcenter>().eq("wcno", instance.getWcno()));
        if (basWorkcenter.size() > 0)
        {
            return R.error("工作中心编码已存在 不可重复使用");
        }
        else
        {
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            instance.setCreateTime(new Date());
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            if (apsBasWorkcenterService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @AceAuth("修改工作中心")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ApsBasWorkcenter instance)
    {
        if (apsBasWorkcenterService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    @AceAuth("删除工作中心")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<ApsBasWorkcenter> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        apsBasWorkcenterService.remove(wrapper);
        if (apsBasWorkcenterService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
