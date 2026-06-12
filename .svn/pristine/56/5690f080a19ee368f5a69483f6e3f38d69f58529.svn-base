package com.example.demo.aps.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.aps.entity.ApsBasDevPeople;
import com.example.demo.aps.model.ApsBasDevPeopleModel;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.service.ApsBasDevPeopleService;
import com.example.demo.aps.service.ApsBasDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/apsBasDevice")
public class ApsBasDeviceController {
    @Autowired
    private ApsBasDeviceService apsBasDevSvr;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ApsBasDevPeopleService apsBasDevPeopleSvr;

    @Autowired
    private IUser iUser;

    //获取所有派工任务信息
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<ApsBasDeviceModel> page = new Page<>(current, size);
        IPage<ApsBasDeviceModel> pageList = apsBasDevSvr.queryDeviceList(page, ds);
        return R.ok().put("page", pageList);

    }

    //根据设备编号获取绑定的人员信息
    @RequestMapping(value = "/people", method = RequestMethod.GET)
    public R getper(@RequestParam(value = "current", defaultValue = "1") Integer current,
                    @RequestParam(value = "size", defaultValue = "10") Integer size,
                    @RequestParam(value = "basDevId", required = false) String basDevId)
    {
        Page<ApsBasDevPeopleModel> page = new Page<>(current, size);
        IPage<ApsBasDevPeopleModel> pageList = apsBasDevPeopleSvr.getPeopleByDevnum(page,basDevId);
        return R.ok().put("page", pageList);
    }

    //添加设备绑定的人员信息
    @RequestMapping(value = "addPeople", method = RequestMethod.POST)
    public R addTeamStaff(@RequestBody JSONObject jsonObject) {
        String basDevId = jsonObject.getString("basDevId");
        JSONArray jsonArray = JSONObject.parseArray(String.valueOf(jsonObject.getJSONObject("userList").getJSONArray("0")));

        List<ApsBasDevPeople> addList = new ArrayList<>();

        for (Object dou : jsonArray) {
            ApsBasDevPeople basDevPeople = new ApsBasDevPeople();
            basDevPeople.setDevnum(basDevId);
            basDevPeople.setCreatime(new Date());
            basDevPeople.setCreator(securityUtils.getCurrentUser().getUserName());
            String userId = String.valueOf(JSONObject.parseObject(dou.toString()).get("id"));
            SysUserDO userDO = iUser.getUserById(userId);
            basDevPeople.setPersonid(userDO!=null?userDO.getUserName():"0");

            //查找数据库中同一设备下是否有同ID的人员信息，没有则加入到待写库列表，有则自动过滤
            List<ApsBasDevPeople> ps = apsBasDevPeopleSvr.list(new QueryWrapper<ApsBasDevPeople>()
                    .eq("devnum", basDevPeople.getDevnum())
                    .eq("personid", basDevPeople.getPersonid())
            );
            if (ps.size() <1)
            {
                addList.add(basDevPeople);
            }
        }

        if(addList.size()>0 && apsBasDevPeopleSvr.saveBatch(addList))
        {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
       else
        {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //移除设备绑定的人员信息
    @RequestMapping(value = "deletePeople", method = RequestMethod.DELETE)
    public R deletePeople(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<ApsBasDevPeople> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        //BasDevPeople basDevPeople = new BasDevPeople();
        //basDevPeopleSvr.remove(wrapper);
        if (apsBasDevPeopleSvr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
