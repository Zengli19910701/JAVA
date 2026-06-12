package com.example.demo.check.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.FlowInstance;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.check.entity.Military;
import com.example.demo.check.service.MilitaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/military")
public class MilitaryController extends BaseController {
    @Autowired
    private MilitaryService militaryService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    protected SecurityUtils securityUtils;

    @RequestMapping(value = "queryMilitaryList",method = RequestMethod.GET)
    public R queryMilitaryList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "10") Integer size,
                              @RequestParam(value = "firstDataId") String firstDataId,
                              @RequestParam(value = "search") String search) {
        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        Page<Military> page = new Page<>(current, size);
        IPage<Military> pageList = militaryService.queryMilitaryList(page, idList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Military militaryInfo = militaryService.getMilitaryInfo(id);
        return R.ok().put("instance", militaryInfo);
    }



    @Transactional
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public R add(@RequestBody Military instance) {
        instance.setFlowCode("flowMilitary");
        instance.setCreateTime(new Date());
        instance.setCreateUserId(securityUtils.getCurrentUserId());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        List<Military> list = militaryService.list(new QueryWrapper<Military>()
                .eq("joint_id", instance.getJointId()));
        if (list.size() > 0) {
            return R.error("军检已提交,请勿重复提交");
        } else {
            // 创建流程实例
            FlowInstance flowInstance = bpmManager.createFlowInstanceByCode("flowMilitary", instance.getId());
            if (flowInstance.getId().length() > 0) {
                militaryService.save(instance);
            }
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }



//    @AceAuth("修改学生对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Military instance) {
        if (militaryService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }



}