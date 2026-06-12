package com.example.demo.abnormal.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.abnormal.entity.AbnPersonlist;
import com.example.demo.abnormal.model.AbnPersonlistModel;
import com.example.demo.abnormal.service.AbnPersonlistService;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/abnPersonlist")

public class AbnPersonlistController {

    @Autowired
    private AbnPersonlistService abnPersonlistService;

    @Autowired
    private SecurityUtils securityUtils;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search)

    {
        AbnPersonlistModel searchModel = JSONObject.parseObject(search, AbnPersonlistModel.class);
        System.out.println(searchModel);
        System.out.println("________________");


        Page<AbnPersonlistModel> page = new Page<>(current, size);
        IPage<AbnPersonlistModel> pageList = abnPersonlistService.queryAbnPersonlistList(page, searchModel);
        System.out.println(pageList);
        System.out.println("_____________");
        return R.ok().put("page", pageList);
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        AbnPersonlist abnPersonlist = abnPersonlistService.getById(id);
        return R.ok().put("instance", abnPersonlist);
    }

    @AceAuth("新增")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody AbnPersonlist instance)
    {
        instance.setCreateTime(new Date());
        instance.setCreateUser(securityUtils.getCurrentUser().getRealName());
        abnPersonlistService.save(instance);
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }
    @AceAuth("修改")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody AbnPersonlist instance)
    {
        instance.setCloseTime(new Date());
        if (abnPersonlistService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<AbnPersonlist> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        abnPersonlistService.remove(wrapper);
        if (abnPersonlistService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
    @RequestMapping(value = "/abnPersonlist/updateExceById",method = RequestMethod.POST)
    public R updateExceById(@RequestParam Map<String,String> param) {
        Map<String,String>  map = new HashMap<String,String>();
        if(param.containsKey("id")){
            if(param.get("id").length()>0){
                map.put("id",param.get("id"));
                abnPersonlistService.updateExceById(map);
                return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}
