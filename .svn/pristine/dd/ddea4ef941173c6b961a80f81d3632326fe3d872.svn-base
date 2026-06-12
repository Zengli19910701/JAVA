package com.example.demo.basic.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.interfaces.service.IUser;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasWcDevice;
import com.example.demo.basic.entity.BasWorkcenter;
import com.example.demo.basic.model.BasWorkcenterModel;
import com.example.demo.basic.service.BasWcDeviceService;
import com.example.demo.basic.service.BasWorkcenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/basWorkcenter")
public class BasWorkcenterController {
    //工作中心
    @Autowired
    private BasWorkcenterService basWorkcenterService;
    //工作中心与设备
    @Autowired
    private BasWcDeviceService basWcDeviceService;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private IUser iUser;

    //    @AceAuth("获取工作中心并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<BasWorkcenterModel> page = new Page<>(current, size);
        IPage<BasWorkcenterModel> pageList = basWorkcenterService.queryBasWorkcenterList(page, search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个工作中心信息")
    @RequestMapping(value = "/getById",  method = RequestMethod.GET)
    public R get(@RequestParam(value = "id") String id) {
        BasWorkcenter basWorkcenter = basWorkcenterService.getById(id);
        return R.ok().put("instance", basWorkcenter);
    }
    @RequestMapping(value = "/getone", method = RequestMethod.GET)
    public R getone(@RequestParam(value = "id") String id) {
        BasWorkcenter basWorkcenter = basWorkcenterService.getById(id);
        return R.ok().put("instance", basWorkcenter);
    }
    @RequestMapping(value = "queryCheckDevice", method = RequestMethod.GET)
    public R queryTeamStaffList(@RequestParam(name = "current", defaultValue = "1") Integer current,
                                @RequestParam(name = "size", defaultValue = "10") Integer size,
                                @RequestParam(name = "basdevnum") String basdevnum,
                                @RequestParam(name = "search") String search) {

        Page<BasWorkcenterModel> page = new Page<>(current, size);
        IPage<BasWorkcenterModel> pageList = basWorkcenterService.queryCheckDeviceList(page, basdevnum, search);
        return R.ok().put("page", pageList);
    }

//    @AceAuth("新增工作中心")
//    @RequestMapping(method = RequestMethod.POST)
//    public R save(@RequestBody BasWorkcenter instance) {
//
//        List<Object> basWorkcenter = basWorkcenterService.listObjs(new QueryWrapper<BasWorkcenter>().eq("wcno", instance.getWcno()));
//        if (basWorkcenter.size() > 0)
//        {
//            return R.error("工作中心编码已存在 不可重复使用");
//        }
//        else
//        {
//            instance.setCreateUserId(securityUtils.getCurrentUserId());
//            instance.setCreateTime(new Date());
//            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
//            if (basWorkcenterService.save(instance))
//            {
//                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//            }
//            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//        }
//    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasWorkcenter instance) {
        List<Object> BasDevice = basWorkcenterService.listObjs(new QueryWrapper<BasWorkcenter>().eq("wcno", instance.getWcno()));

        if (BasDevice.size() > 0)
        {
            return R.error("信息已存在 不可重复添加");
        }
        else
        {
            if (basWorkcenterService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    @AceAuth("修改工作中心")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasWorkcenter instance)
    {
        if (basWorkcenterService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除工作中心")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasWorkcenter> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basWorkcenterService.remove(wrapper);
        if (basWorkcenterService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //添加设备绑定的人员信息
    @RequestMapping(value = "/addDevice", method = RequestMethod.POST)
    public R addDev(@RequestBody JSONObject jsonObject) {
        String wcno = jsonObject.getString("wcno");
        System.out.println("wcno:"+wcno);
        JSONArray jsonArray = jsonObject.getJSONArray("devlist");
        System.out.println("devlist:"+jsonArray);

        List<BasWcDevice> addList = new ArrayList<>();

        for (int i=0;i< jsonArray.size();i++)
        
        {
            JSONObject d = jsonArray.getJSONObject(i);
            System.out.println("d:"+d);
            BasWcDevice basWcDevice = new BasWcDevice();
            basWcDevice.setWcno(wcno);
            String devid =d.getString("id") ;
            String name = d.getString("name") ;

            basWcDevice.setWcno(wcno);
              basWcDevice.setDevname(name);
              basWcDevice.setDevnum(devid);


     //查找数据库中同一工作中心编号下是否有同设备编号信息，没有则加入到待写库列表，有则自动过滤
            List<BasWcDevice> dn = basWcDeviceService.list(new QueryWrapper<BasWcDevice>()
                    .eq("wcno", basWcDevice.getWcno())
                    .eq("devnum", basWcDevice.getDevnum())
            );
            if (dn.size() < 1) {
                addList.add(basWcDevice);
            }
        }

            if (addList.size() > 0 && basWcDeviceService.saveBatch(addList)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            } else {
                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
            }
    }

    //移除设备绑定的人员信息
    @RequestMapping(value = "/deleteDev", method = RequestMethod.DELETE)
    public R deleteDev(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasWcDevice> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        if (basWcDeviceService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
