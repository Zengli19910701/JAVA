package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.technology.entity.TecTempChanGxzb;
import com.example.demo.technology.entity.TecTempChanged;
import com.example.demo.technology.model.BomMiddleEntryModel;
import com.example.demo.technology.model.BomMiddleModel;
import com.example.demo.technology.model.BomMiddleTreeModel;
import com.example.demo.technology.model.TecTempChanGxzbModel;
import com.example.demo.technology.service.TecTempChanGxzbService;
import com.example.demo.technology.service.impl.BomMiddleServiceImpl;
import com.example.demo.technology.util.FindsBomMiddleChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/TecTempChanGxzb")
public class TecTempChanGxzbController extends BaseController {

    @Autowired
    private TecTempChanGxzbService tecTempChanGxzbService;

    //返回临时工艺变更子表结果
    @RequestMapping(value = "/getTempChangeGxzbList",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "parentid") String parentid) {

        Page<TecTempChanGxzbModel> page = new Page<>(current, size);
        IPage<TecTempChanGxzbModel> pageList = null;
        pageList = tecTempChanGxzbService.getTempChangeGxzbList(page,search,parentid);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}",method = RequestMethod.GET)
    public R get(@PathVariable("id")String id){
        TecTempChanGxzb instance = tecTempChanGxzbService.getById(id);
        return R.ok().put("instance",instance);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody TecTempChanGxzb tecTempChanGxzb){
        tecTempChanGxzb.setCurrentflag("05");
        tecTempChanGxzb.setEdittype("新增");
        if(tecTempChanGxzbService.save(tecTempChanGxzb)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody TecTempChanGxzb tecTempChanGxzb){
        if(tecTempChanGxzb.getEdittype().equals("未变更")){
            tecTempChanGxzb.setEdittype("修改");
        }
        if(tecTempChanGxzbService.updateById(tecTempChanGxzb)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids){
        if(tecTempChanGxzbService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}