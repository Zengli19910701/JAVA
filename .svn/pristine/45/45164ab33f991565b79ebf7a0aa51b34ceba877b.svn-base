package com.example.demo.production.controller;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.service.BaseDeptService;
import com.example.demo.production.model.PlanOrderModel;
import com.example.demo.production.service.PlanOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/planOrder")
public class PlanOrderController {

    @Autowired
    private PlanOrderService planOrderSvr;

    @Autowired
    private BaseDeptService basDeptsvr;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        JSONObject searchObject = JSONObject.parseObject(search);
        //获取当前查询的部门信息
        String deptName = searchObject.getString("dept");
        //
        String deptCode="";
        if(deptName!=null&&!deptName.isEmpty())
        {
            BasDepartment basdept =  basDeptsvr.getDeptInfoByDtName(deptName);
            if(basdept!=null)
            {
                deptCode = basdept.getCode().concat("00");
            }
            else
            {
                deptCode="+";
            }
        }
        Page<PlanOrderModel> page = new Page<PlanOrderModel>(current, size);
        IPage<PlanOrderModel> pageList = planOrderSvr.getPlanOrderList(page,searchObject,deptCode);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        PlanOrderModel proOrder = planOrderSvr.getPlanOrderByID(id);
        return R.ok().put("instance", proOrder);
    }
}
