package com.example.demo.storage.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.model.MaterialQCodeModel;
import com.example.demo.storage.service.MaterialQCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/MaterialQCode")
public class MaterialQCodeController extends BaseController {
    @Autowired
    private MaterialQCodeService materialQCodeService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "search", required = false) String search) {
        Page<MaterialQCodeModel> page = new Page<>(current, size);
        IPage<MaterialQCodeModel> pageList = materialQCodeService.queryMaterialList(page ,firstDataId, search);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("id", id));
        return R.ok().put("instance", materialQCode);
    }

}
