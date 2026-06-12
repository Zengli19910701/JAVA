package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.Repair;
import com.example.demo.device.model.RepairModel;
import com.example.demo.device.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/repair")
public class RepairController extends BaseController {
    @Autowired
    private RepairService repairService;

    /**
     * 维修记录列表
     * @param current
     * @param size
     * @param deviceId
     * @param search
     * @return
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "deviceId") String deviceId,
                  @RequestParam(value = "search") String search) {

        Page<RepairModel> page = new Page<>(current, size);
        IPage<RepairModel> pageList = repairService.queryRepairList(page, deviceId, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Repair repair = repairService.getById(id);
        return R.ok().put("instance", repair);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Repair instance) {
        if (repairService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Repair instance) {
        if (repairService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (repairService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}