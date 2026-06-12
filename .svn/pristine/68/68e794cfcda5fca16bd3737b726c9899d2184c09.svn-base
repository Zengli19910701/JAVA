package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.device.entity.CheckedInfo;
import com.example.demo.device.model.CheckedInfoModel;
import com.example.demo.device.service.CheckedInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/checkedInfo")
public class CheckedInfoController extends BaseController {
    @Autowired
    private CheckedInfoService checkedInfoService;
    @Autowired
    private SecurityUtils  securityUtils;

    /**
     * 设备信息列表
     * @param params
     * @return
     */
    @RequestMapping(value = "queryCheckedInfo" ,method = RequestMethod.GET)
    public R querySdocList(@RequestParam(value = "current",defaultValue = "1") Integer current,
                             @RequestParam(value = "size",defaultValue = "10") Integer size,
                             @RequestParam(value = "parentID") String parentID,
                             @RequestParam(value = "search") String search) {

        Page<CheckedInfoModel> page = new Page<>(current,size);
        IPage<CheckedInfoModel> pageList = checkedInfoService.queryCheckedInfo(page,parentID,search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        CheckedInfo device = checkedInfoService.getById(id);
        return R.ok().put("instance", device);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody CheckedInfo instance) {
        instance.setCjman(securityUtils.getCurrentUser().getRealName());
        instance.setCjdate(new Date());
        if (checkedInfoService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody CheckedInfo instance) {
        instance.setXgman(securityUtils.getCurrentUser().getRealName());
        instance.setXgdate(new Date());
        if (checkedInfoService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        if (checkedInfoService.removeByIds(idList)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}