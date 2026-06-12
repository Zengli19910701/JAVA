package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.model.BasProtechnologyModel;
import com.example.demo.basic.service.BasProtechnologyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.UnsupportedEncodingException;

@RestController
@RequestMapping("/basProtechnology")
public class BasProtechnologyController {
    @Autowired
    private BasProtechnologyService basProtechnologySvr;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<BasProtechnologyModel> page = new Page<>(current, size);
        IPage<BasProtechnologyModel> pageList =basProtechnologySvr.getProtechnologyList(page, ds);
        return R.ok().put("page", pageList);
    }
}
