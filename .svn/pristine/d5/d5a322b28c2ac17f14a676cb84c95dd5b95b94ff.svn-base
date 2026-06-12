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
import com.example.demo.abnormal.entity.AbnReceive;
import com.example.demo.abnormal.model.AbnReceiveModel;
import com.example.demo.abnormal.service.AbnReceiveService;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("/abnReceive")

public class AbnReceiveController {

    @Autowired
    private AbnReceiveService abnReceiveService;

    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search)
    {
        AbnReceiveModel searchModel = JSONObject.parseObject(search, AbnReceiveModel.class);
        System.out.println(searchModel);
        System.out.println("________________");


        Page<AbnReceiveModel> page = new Page<>(current, size);
        IPage<AbnReceiveModel> pageList = abnReceiveService.queryAbnReceiveList(page, searchModel);
        System.out.println(pageList);
        System.out.println("_____________");
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        AbnReceive abnReceive = abnReceiveService.getById(id);
        return R.ok().put("instance", abnReceive);
    }

    @AceAuth("新增工作中心")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody AbnReceive instance)
    {
        instance.setCreateTime(new Date());
        instance.setCreateUser(securityUtils.getCurrentUser().getRealName());
        abnReceiveService.save(instance);
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }


    @AceAuth("修改")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody AbnReceive instance)
    {
        instance.setAcceptTime(new Date());
        instance.setAcceptUser(securityUtils.getCurrentUser().getRealName());
        if (abnReceiveService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<AbnReceive> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        abnReceiveService.remove(wrapper);
        if (abnReceiveService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "/abnReceive/updateExceById",method = RequestMethod.POST)
    public R updateExceById(@RequestParam Map<String,String> param) {

        Map<String,String>  map = new HashMap<String,String>();
        if(param.containsKey("id")){
            if(param.get("id").length()>0){
                map.put("id",param.get("id"));
                abnReceiveService.updateExceById(map);
                return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }


}

