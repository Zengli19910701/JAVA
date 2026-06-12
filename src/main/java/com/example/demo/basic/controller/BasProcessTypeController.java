package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasProcessType;
import com.example.demo.basic.model.BasProcessTypeModel;
import com.example.demo.basic.service.BasProcessTypeServeice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/basProcessType")
public class BasProcessTypeController extends BaseController {
    @Autowired
    private BasProcessTypeServeice basProTypesvr;

    //    @AceAuth("获取工序列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<BasProcessTypeModel> page = new Page<>(current, size);
        IPage<BasProcessTypeModel> pageList = basProTypesvr.queryBasProcessTypeList(page, search);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("保存工序对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasProcessType instance) {

        List<Object> basProType = basProTypesvr.listObjs(new QueryWrapper<BasProcessType>().eq("process_no", instance.getFnumber()));
        if (basProType.size() > 0) {
            return R.error("工序编码已存在 不可重复使用");
        } else {
            if (basProTypesvr.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasProcessType instance) {
        if (basProTypesvr.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasProcessType> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasProcessType basProType = new BasProcessType();
        basProType.setHideflag("1");
        if (basProTypesvr.update(basProType, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
