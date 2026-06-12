package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.MapWrapper;
import com.example.demo.technology.entity.ComponentSample;
import com.example.demo.technology.service.ComponentSampleService;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/componentSample")
public class ComponentSampleController {
    @Autowired
    private ComponentSampleService componentSampleService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String,Object> params){
        int current=Integer.parseInt((String)params.get("current"));
        int size=Integer.parseInt((String)params.get("size"));
        Page<ComponentSample> page=new Page<>(current,size);
        IPage list=componentSampleService.page(page, MapWrapper.getEqualInstance(params));
        return R.ok().put("page",list);
    }

    @RequestMapping(value = "/list/paramJson",method = RequestMethod.POST)
    public R listByParamJson(@RequestBody Map<String,Object> params){
        int current=(Integer)params.get("current");
        int size=(Integer)params.get("size");
        Page<ComponentSample> page=new Page<>(current,size);
        IPage list=componentSampleService.page(page,MapWrapper.getInstanceByParamJson(params));
        return R.ok().put("page",list);
    }

    @RequestMapping(value = "/{id}",method = RequestMethod.GET)
    public R get(@PathVariable("id")String id){
        ComponentSample instance=componentSampleService.getById(id);
        return R.ok().put("instance",instance);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ComponentSample componentSample){
        if(componentSampleService.save(componentSample)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ComponentSample componentSample){
        if(componentSampleService.updateById(componentSample)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids){
        if(componentSampleService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "/add/componentSample",method = RequestMethod.POST)
    public R addComponentSample(@RequestBody ComponentSample componentSample){
        if(componentSampleService.addComponentSample(componentSample)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }
}
