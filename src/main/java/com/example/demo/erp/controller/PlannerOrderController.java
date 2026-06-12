package com.example.demo.erp.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.erp.model.PlannerOrderModel;
import com.example.demo.erp.service.PlannerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.UnsupportedEncodingException;

@RestController
@RequestMapping("/ERPplannerOrder")
public class PlannerOrderController {

    @Autowired
    private PlannerOrderService erpPOSvr;

    //获取所有计划订单信息
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<PlannerOrderModel> page = new Page<>(current, size);
        IPage<PlannerOrderModel> pageList = erpPOSvr.queryPlannerOrderList(page,ds);
        return R.ok().put("page", pageList);
    }
}
