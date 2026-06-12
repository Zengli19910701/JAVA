package com.example.demo.storage.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.entity.LocationFile;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.LocationFileModel;
import com.example.demo.storage.service.LocationFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/locationFile")
public class LocationFileController extends BaseController {
    @Autowired
    private LocationFileService locationFileService;

    @RequestMapping(value = "/{id}",method = RequestMethod.GET)
    public R get(@PathVariable("id") String id){
        LocationFile locationFile = locationFileService.getById(id);
        return R.ok().put("instance",locationFile);
    }

    @RequestMapping (value="locationList",method = RequestMethod.GET)
    public R locationList(String stStorageId) {
        List<LocationFile> map = locationFileService.queryLocation(stStorageId);
        return R.ok().put("list", map);
    }

    @RequestMapping (value="roomShelves",method = RequestMethod.GET)
    public R roomShelves() {
        List<StorageRoom> map = locationFileService.roomShelves();
        return R.ok().put("list", map);
    }

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String,Object> params){
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        List<LocationFileModel> records = locationFileService.queryLocationFile(map);
        Integer total = locationFileService.totalLocationFile(map);
        Map<String,Object> pageMap = new HashMap<>();
        pageMap.put("records",records);
        pageMap.put("total",total);

        return R.ok().put("page",pageMap);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody LocationFile instance){
        System.out.println(instance);
        if(locationFileService.save(instance)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody LocationFile instance){
        if(locationFileService.updateById(instance)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_ERROR"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids){
        if(locationFileService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_ERROR"));
    }
}
