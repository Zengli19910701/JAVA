package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.Device;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.model.DeviceModel;
import com.example.demo.device.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/device")
public class DeviceController extends BaseController {
    @Autowired
    private DeviceService deviceService;


    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<DeviceCategoryTreeModel> list = deviceService.queryTree();
        return R.ok().put("list", list);
    }

    /**
     * 查询种类下的  设备型号列表
     * @param params
     * @return
     */
    @RequestMapping(value = "queryDeviceTypeList", method = RequestMethod.GET)
    public R queryDeviceTypeList(@RequestParam Map<String, Object> params) {
        List<DeviceType> list = deviceService.queryDeviceTypeList(params);
        return R.ok().put("list", list);
    }

    /**
     * 设备信息列表
     * @param params
     * @return
     */
    @RequestMapping(value = "queryDeviceList" ,method = RequestMethod.GET)
    public R queryDeviceList(@RequestParam(value = "current",defaultValue = "1") Integer current,
                             @RequestParam(value = "size",defaultValue = "10") Integer size,
                             @RequestParam(value = "categoryId") String categoryId,
                             @RequestParam(value = "typeId") String typeId,
                             @RequestParam(value = "search") String search) {

        Page<DeviceModel> page = new Page<>(current,size);
        IPage<DeviceModel> pageList = deviceService.queryDeviceList(page,categoryId,typeId,search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Device device = deviceService.getById(id);
        return R.ok().put("instance", device);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Device instance) {
        if (deviceService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    //    @AceAuth("修改学生对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Device instance) {
        if (deviceService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Device> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        Device device = new Device();
        device.setHideFlag(1);
        if (deviceService.update(device, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}