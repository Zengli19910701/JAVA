package com.example.demo.aps.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.aps.entity.ApsBasWcDevice;
import com.example.demo.aps.entity.ApsBasDevice;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.model.ApsBasWcDeviceModel;
import com.example.demo.aps.service.ApsBasDeviceService;
import com.example.demo.aps.service.ApsBasWorkcenterService;
import com.example.demo.aps.service.ApsBasWcDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/apsBasWcDevice")
public class ApsBasWcDeviceController {

    @Autowired
    private ApsBasWcDeviceService apsBasWcDeviceService;
    @Autowired
    private ApsBasDeviceService apsBasDeviceService;
    @Autowired
    private ApsBasWorkcenterService apsBasWorkcentereService;
    @Autowired
    private SecurityUtils securityUtils;


    //    @AceAuth("获取工作中心与设备并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<ApsBasWcDeviceModel> page = new Page<>(current, size);
        IPage<ApsBasWcDeviceModel> pageList = apsBasWcDeviceService.queryBasWorkcendevList(page, search);
        return R.ok().put("page", pageList);
    }

//    //@AceAuth("获取单个工作中心与设备信息")
//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//
//        List<ApsBasWcDeviceModel> cdFmModel = apsBasWcDeviceService.queryBasWorkcendevByid(id);
//        return R.ok().put("instance", cdFmModel);
//
//    }
    @RequestMapping(value = "/queryDeviceStaff", method = RequestMethod.GET)
    public R queryDeviceStaffList( @RequestParam(name = "current", defaultValue = "1") Integer current,
                                   @RequestParam(name = "size", defaultValue = "10") Integer size,
                                   @RequestParam(name = "basTeamId") String basTeamId,
                                   @RequestParam(name = "search") String search) {
        Page<ApsBasDeviceModel> page = new Page<>(current, size);
        IPage<ApsBasDeviceModel> pageList = apsBasWcDeviceService.queryBasWorkcendevStaffList(page, basTeamId, search);
        return R.ok().put("page", pageList);
//        List<ApsBasDeviceModel> cdFmModel = apsBasWcDeviceService.queryBasWorkcendevByid(id);
//        return R.ok().put("instance", cdFmModel);

    }




    @AceAuth("新增工作中心")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ApsBasWcDevice instance)
    {
        List<ApsBasWcDevice> cdFmModel = apsBasWcDeviceService.queryCDFM(instance.getId());


        if (cdFmModel.size() > 0)
        {
            return R.error("已存在 不可重复使用");
        }
        else
        {
//            apsBasWcDeviceService.insertCDFM(instance.getClCodice(),instance.getMaCodice());
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }




    @AceAuth("修改工作中心")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ApsBasWcDevice instance)

    {
        List<ApsBasWcDevice> cdFmModel = apsBasWcDeviceService.queryCDFM(instance.getId());

        if (apsBasWcDeviceService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    @AceAuth("新增工作中心与设备关系")
    @RequestMapping(value = "/staffAdd",method = RequestMethod.POST)
    public R staffAdd(@RequestParam(name = "deviceid") String deviceid,
                      @RequestParam(name = "baswcId") String baswcId){
        ApsBasDevice apsBasDevice=apsBasDeviceService.list(new QueryWrapper<ApsBasDevice>().eq("deviceid",deviceid)).get(0);
        ApsBasWorkcenter apsBasWorkcenter= apsBasWorkcentereService.getById(baswcId);
        ApsBasWcDevice apsBasWcDevice=new ApsBasWcDevice();
        apsBasWcDevice.setWcno(apsBasWorkcenter.getWcno().toString());
        apsBasWcDevice.setWcname(apsBasWorkcenter.getWcname().toString());
        apsBasWcDevice.setDevname(apsBasDevice.getFname());
        apsBasWcDevice.setDevnum(apsBasDevice.getDeviceid().toString());
        if(apsBasWcDeviceService.save(apsBasWcDevice))
        {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    @AceAuth("删除工作中心与设备关系")
    @RequestMapping(value = "/staffDelete", method = RequestMethod.POST)
    public R staffDelete(@RequestParam(name = "deviceids") String deviceids,
                          @RequestParam(name = "wcid") String wcid) {
        List<ApsBasDevice> apsBasDeviceList=apsBasDeviceService.list(new QueryWrapper<ApsBasDevice>().in("id", JSON.parseArray(deviceids)));
        List<String> apsBasDeviceNumList=apsBasDeviceList.stream().map(ApsBasDevice::getDeviceid).collect(Collectors.toList());
        List<ApsBasWorkcenter> apsBasWorkcenterList=apsBasWorkcentereService.list(new QueryWrapper<ApsBasWorkcenter>().in("id",wcid));
        List<String> apsBasWorkcenterNumList=apsBasWorkcenterList.stream().map(ApsBasWorkcenter::getWcno).collect(Collectors.toList());

//        List<String> idList = Arrays.asList(ids);
        QueryWrapper<ApsBasWcDevice> wrapper = new QueryWrapper<>();
        wrapper.eq("wcno",apsBasWorkcenterNumList.get(0)).in("devnum", apsBasDeviceNumList);
        List<ApsBasWcDevice> apsBasWcDevice=apsBasWcDeviceService.list(wrapper);
        ApsBasWcDevice deviceStaff = new ApsBasWcDevice();
        if (apsBasWcDeviceService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @AceAuth("删除工作中心")
    @RequestMapping(method = RequestMethod.DELETE)
//    方法
    public R delete(@RequestBody String[] ids) {
//        公共 类型 命名（参数（数组））
        List<String> idList = Arrays.asList(ids);
//        类型转换？
        QueryWrapper<ApsBasWcDevice> wrapper = new QueryWrapper<>();
//        创建对象
        wrapper.in("id", idList);
//        调用方法
        apsBasWcDeviceService.remove(wrapper);
//       接口
        if (apsBasWcDeviceService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}

