package com.example.demo.aps.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.aps.entity.ApsBasShift;
import com.example.demo.aps.model.ApsBasShiftModel;
import com.example.demo.aps.service.ApsBasShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/apsBasShift")
public class ApsBasShiftController {

    @Autowired
    private ApsBasShiftService apsBasShiftService;

    @Autowired
    private SecurityUtils securityUtils;


    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<ApsBasShiftModel> page = new Page<>(current, size);
        IPage<ApsBasShiftModel> pageList = apsBasShiftService.queryApsBasShiftList(page, ds);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ApsBasShift apsBasShift = apsBasShiftService.getById(id);
        return R.ok().put("instance", apsBasShift);
    }

    @RequestMapping(value = "/getNextProjectNo", method = RequestMethod.GET)
    public R getNextCode() {
        ApsBasShift apsBasShift = apsBasShiftService.getOne(new QueryWrapper<ApsBasShift>().orderByDesc("shift_no"));
        if (apsBasShift == null) {
            return R.ok().put("shiftNo", "2101000933");
        } else {
            return R.ok().put("shiftNo", (Integer.parseInt(apsBasShift.getShiftNo()) + 1));
        }
    }

    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ApsBasShift instance) {
        List<Object> apsBasShift = apsBasShiftService.listObjs(new QueryWrapper<ApsBasShift>().eq("shift_no", instance.getShiftNo()));
        if (apsBasShift.size() > 0) {
            return R.error("项目编码已存在 不可重复使用");
        } else {
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            instance.setCreateTime(new Date());
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            if (apsBasShiftService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ApsBasShift instance)
    {
        QueryWrapper<ApsBasShift> wrapper = new QueryWrapper<>();
        wrapper.in("shift_no", instance.getShiftNo());
        if (apsBasShiftService.update(instance,wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<ApsBasShift> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
       // apsBasShiftService.remove(wrapper);
        if (apsBasShiftService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
