package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasParts;
import com.example.demo.basic.model.BasPartsModel;
import com.example.demo.basic.service.BasPartsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/basParts")
public class BasPartsController {
    //零部件信息
    @Autowired
    private BasPartsService basPartsService;

    //    @AceAuth("获取零部件信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<BasPartsModel> page = new Page<>(current, size);
        IPage<BasPartsModel> pageList = basPartsService.queryBasPartsList(page, search);
        return R.ok().put("page", pageList);
    }
    //        @AceAuth("获取单个")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasParts getone = basPartsService.getOne(new QueryWrapper<BasParts>().eq("id", id));
        return R.ok().put("instance", getone);
    }
}
