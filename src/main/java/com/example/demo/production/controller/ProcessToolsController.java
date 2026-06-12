package com.example.demo.production.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.production.entity.ProcessTools;
import com.example.demo.production.model.ProcessToolsModel;
import com.example.demo.production.service.ProcessToolsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/processTools")
@Slf4j
public class ProcessToolsController {
    @Autowired
    private ProcessToolsService ptSvr;

    @Autowired
    private ISecurity iSecurity;

    //分页查询任务刀工具配送信息
    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                            @RequestParam(value = "size", defaultValue = "10") Integer size,
                            @RequestParam(value = "smid", defaultValue = "") String smid)
    {
        Page<ProcessToolsModel> page = new Page<>(current, size);
        IPage<ProcessToolsModel> pageList = ptSvr.getToolsListBySmId(page,smid);
        return R.ok().put("page", pageList);
    }

    //新增记录
    @RequestMapping(value = "addList", method = RequestMethod.GET)
    public R save(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                  @RequestParam(value = "smid") String smid) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        for (Map<String, Object> map : parse)
        {
            String str_qty=map.get("qtyps").toString();
            int qtyps = Integer.parseInt(str_qty.isEmpty()?"1":str_qty);
            String toolId =map.get("id").toString();
            ProcessTools pt=new ProcessTools();
            pt.setSmid(smid);
            pt.setToolid(toolId);
            pt.setQty(qtyps);
            pt.setStatus("2");
            pt.setType("1");
            pt.setCreater(iSecurity.getCurrentUser().getUserName());
            pt.setCreatetime(new Date());
            if (!ptSvr.save(pt)) {
                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }
}
