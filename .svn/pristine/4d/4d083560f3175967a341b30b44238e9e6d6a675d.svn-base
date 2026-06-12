package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.entity.Workshop;
import com.example.demo.basic.model.WorkshopNoAndNameModel;
import com.example.demo.basic.service.WorkshopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/workshop")
public class WorkshopController extends BaseController {
    @Autowired
    private WorkshopService workShopService;


    /**
     * 车间信息列表
     * @param current
     * @param size
     * @param search
     * @return
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(name="current", defaultValue="1") Integer current,
                  @RequestParam(name="size", defaultValue="10") Integer size,
                  @RequestParam(name="search") String search) {
        Page<Workshop> page = new Page<>(current, size);
        IPage<Workshop> pageList = workShopService.queryWorkshopList(page,search);
        return R.ok().put("page", pageList);
    }


    /**
     * 查询车间编码 名称 编码名称
     * @return
     */
    @RequestMapping(value = "/queryWorkshopIdAndName",method = RequestMethod.GET)
    public R queryWorkshopIdAndName() {
        List<WorkshopNoAndNameModel> workshopNoAndNameList= workShopService.queryWorkshopIdAndName();
        return R.ok().put("list", workshopNoAndNameList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Workshop workshop = workShopService.getById(id);
        return R.ok().put("instance", workshop);
    }


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Workshop instance) {
        if (workShopService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Workshop instance) {
        if (workShopService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //    @AceAuth("删除学生对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Workshop> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        Workshop workshop = new Workshop();
        workshop.setHideFlag(1);
        if (workShopService.update(workshop, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}