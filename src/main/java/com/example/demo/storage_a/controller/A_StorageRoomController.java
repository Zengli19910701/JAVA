package com.example.demo.storage_a.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage_a.entity.A_StorageRoom;
import com.example.demo.storage_a.service.A_StorageRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/storageRoom_a")
public class A_StorageRoomController extends BaseController {
    @Autowired
    private A_StorageRoomService a_storageRoomService ;

//    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        A_StorageRoom a_storageRoom = a_storageRoomService.getById(id);
        return R.ok().put("instance", a_storageRoom);
    }


    @RequestMapping(value = "/action/roomList",method = RequestMethod.GET)
    public R roomList(@RequestParam Map<String, Object> params) {
        List<A_StorageRoom> list = a_storageRoomService.list(new QueryWrapper<A_StorageRoom>());
        return R.ok().put("page", list);
    }


//    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String search = params.get("search").toString();
        Page<A_StorageRoom> page = new Page<>(current, size);
        IPage list = a_storageRoomService.page(page, new QueryWrapper<A_StorageRoom>()
                .and(StringUtils.isNotBlank(search), i -> i.like("room_no", search).or()
                        .like("room_name", search)));
        return R.ok().put("page", list);
    }


//    @AceAuth("保存学生对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody A_StorageRoom instance) {
        if (a_storageRoomService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


//    @AceAuth("修改学生对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody A_StorageRoom instance) {
        if (a_storageRoomService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


//    @AceAuth("删除学生对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (a_storageRoomService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}