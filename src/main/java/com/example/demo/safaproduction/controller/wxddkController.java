package com.example.demo.safaproduction.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.safaproduction.entity.wxddk;
import com.example.demo.safaproduction.model.wxddkModel;
import com.example.demo.safaproduction.service.wxddkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/safeproduction/wxddk")
public class wxddkController extends BaseController {
    @Autowired
    private wxddkService wxddkSer;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        wxddkModel searchModel = JSONObject.parseObject(search,wxddkModel.class);

        Page<wxddkModel> page = new Page<>(current, size);
        IPage<wxddkModel> pageList = wxddkSer.queryWxddkList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        wxddkModel searchModel = JSONObject.parseObject(search,wxddkModel.class);

        List<wxddkModel> pageList = wxddkSer.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        wxddk getOne = wxddkSer.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody wxddk instance) {

        List<Object> bas = wxddkSer.listObjs(new QueryWrapper<wxddk>().eq("wxd_id", instance.getWxdId()));
        if (bas.size() > 0)
        {
            return R.error("危险点id已存在 不可重复使用");
        }
        else
        {
            if (wxddkSer.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody wxddk instance)
    {
        if (wxddkSer.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<wxddk> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        wxddkSer.remove(wrapper);
        if (wxddkSer.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
