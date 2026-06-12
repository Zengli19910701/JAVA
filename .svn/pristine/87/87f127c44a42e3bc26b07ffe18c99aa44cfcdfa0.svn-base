package com.example.demo.equipmentmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.equipmentmanage.entity.zztb;
import com.example.demo.equipmentmanage.model.zztbModel;
import com.example.demo.equipmentmanage.service.zztbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/equipmentmanage/zztb")
public class zztbController extends BaseController {
    @Autowired
    private zztbService zztbSer;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "searchModel", defaultValue = "") String searchModel1) {
        zztbModel searchModel = JSONObject.parseObject(searchModel1,zztbModel.class);

        Page<zztbModel> page = new Page<>(current, size);
        IPage<zztbModel> pageList = zztbSer.queryZZTBList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        zztb getOne = zztbSer.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody zztb instance) {

        List<Object> bas = zztbSer.listObjs(new QueryWrapper<zztb>().eq("id", instance.getId()));
        if (bas.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (zztbSer.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody zztb instance)
    {
        if (zztbSer.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<zztb> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        zztbSer.remove(wrapper);
        if (zztbSer.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
