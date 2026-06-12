package com.example.demo.check.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.check.model.UnqualifiedModel;
import com.example.demo.check.service.UnqualifiedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/unqualified")
public class UnqualifiedController extends BaseController {
    @Autowired
    private UnqualifiedService unqualifiedService;

    @RequestMapping(value = "queryUnqualifiedList", method = RequestMethod.GET)
    public R queryUntreatedList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "10") Integer size,
                                @RequestParam(value = "stateFlag") Integer stateFlag,
                                @RequestParam(value = "search") String search) {
        Page<UnqualifiedModel> page = new Page<>(current, size);
        IPage<UnqualifiedModel> pageList = unqualifiedService.queryUnqualifiedList(page, stateFlag, search);
        return R.ok().put("page", pageList);
    }


}