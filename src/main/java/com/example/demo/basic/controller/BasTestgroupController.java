package com.example.demo.basic.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.basic.entity.BasTestgrouper;
import com.example.demo.basic.entity.BasWorkcenter;
import com.example.demo.basic.model.BasTestgroupModel;
import com.example.demo.basic.model.BasTestgrouperModel;
import com.example.demo.basic.service.BasTestgroupService;
import com.example.demo.basic.service.BasTestgrouperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/basTestgroup")
public class BasTestgroupController {

    @Autowired
    private BasTestgroupService basTestgroupService;
    @Autowired
    private BasTestgrouperService basTGerSvr;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private IUser iUser;

    //    @AceAuth("获取检验组信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<BasTestgroupModel> page = new Page<>(current, size);
        IPage<BasTestgroupModel> pageList = basTestgroupService.queryBasTestgroupList(page, search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个检验组信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasTestgroup basTestgroup = basTestgroupService.getById(id);
        return R.ok().put("instance", basTestgroup);
    }

    @AceAuth("新增检验组")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasTestgroup instance) {

        List<Object> basTestgroup = basTestgroupService.listObjs(new QueryWrapper<BasTestgroup>().eq("TESTGROUPNO", instance.getTestgroupno()));
        if (basTestgroup.size() > 0)
        {
            return R.error("检验组编码已存在 不可重复使用");
        }
        else
        {
            instance.setCreateTime(new Date());
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            if (basTestgroupService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @AceAuth("修改检验组")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasTestgroup instance)
    {
        if (basTestgroupService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除检验组")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasTestgroup> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basTestgroupService.remove(wrapper);
        if (basTestgroupService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //根据检验组获取绑定的人员信息
    @RequestMapping(value = "/people", method = RequestMethod.GET)
    public R getper(@RequestParam(value = "current", defaultValue = "1") Integer current,
                    @RequestParam(value = "size", defaultValue = "10") Integer size,
                    @RequestParam(value = "tgid", required = false) String tgid)
    {
        Page<BasTestgrouperModel> page = new Page<>(current, size);
        IPage<BasTestgrouperModel> pageList = basTGerSvr.getPeopleByTGID(page,tgid);
        return R.ok().put("page", pageList);
    }

    //添加检验组绑定的人员信息
    @RequestMapping(value = "addPeople", method = RequestMethod.POST)
    public R addTGPeople(@RequestBody JSONObject jsonObject)
    {
        String tgid = jsonObject.getString("tgid");
        JSONArray jsonArray = JSONObject.parseArray(String.valueOf(jsonObject.getJSONObject("userList").getJSONArray("0")));

        List<BasTestgrouper> addList = new ArrayList<>();

        for (Object dou : jsonArray) {
            BasTestgrouper basTger = new BasTestgrouper();
            basTger.setTgid(tgid);
            String userId = String.valueOf(JSONObject.parseObject(dou.toString()).get("id"));
            SysUserDO userDO = iUser.getUserById(userId);
            basTger.setUsernum(userDO!=null?userDO.getUserName():"0");

            //查找数据库中同一检验组下是否有同ID的人员信息，没有则加入到待写库列表，有则自动过滤
            List<BasTestgrouper> ps = basTGerSvr.list(new QueryWrapper<BasTestgrouper>()
                    .eq("tgid", tgid)
                    .eq("usernum", userDO.getUserName())
            );
            if (ps.size() <1)
            {
                addList.add(basTger);
            }
        }

        if(addList.size()>0 && basTGerSvr.saveBatch(addList))
        {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //移除检验组绑定的人员信息
    @RequestMapping(value = "deletePeople", method = RequestMethod.DELETE)
    public R deletePeople(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasTestgrouper> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);

        if (basTGerSvr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
