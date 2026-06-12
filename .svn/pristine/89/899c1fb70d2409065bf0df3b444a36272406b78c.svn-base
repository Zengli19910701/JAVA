package com.example.demo.production.controller;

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
import com.example.demo.production.entity.Package;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.model.WorkOrderModel;
import com.example.demo.production.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/package")
public class PackageController extends BaseController {
    @Autowired
    private PackageService packageService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    protected SecurityUtils securityUtils;

//    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Package packageInfo = packageService.getPackageInfo(id);
        return R.ok().put("instance", packageInfo);
    }


    @RequestMapping(value = "queryPackageList",method = RequestMethod.GET)
    public R queryPackageList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                      @RequestParam(value = "size", defaultValue = "10") Integer size,
                                      @RequestParam(value = "firstDataId") String firstDataId,
                                      @RequestParam(value = "search") String search) {
        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        Page<Package> page = new Page<>(current, size);
        IPage<Package> pageList = packageService.queryPackageList(page, idList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryErpOrderList",method = RequestMethod.GET)
    public R queryErpOrderList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                      @RequestParam(value = "size", defaultValue = "10") Integer size,
                                      @RequestParam(value = "firstDataId") String firstDataId,
                                      @RequestParam(value = "search") String search) {

        Page<ErpOrderModel> page = new Page<>(current, size);
        IPage<ErpOrderModel> pageList = packageService.queryErpOrderList(page);
        return R.ok().put("page", pageList);
    }

    @Transactional
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public R save(@RequestBody Package instance) {
        instance.setJointId(instance.getJointId());
        instance.setFlowCode("packageApplication");
        instance.setCreateTime(new Date());
        instance.setCreateUserId(securityUtils.getCurrentUserId());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());

        QueryWrapper<Package> packageQueryWrapper = new QueryWrapper<Package>()
                .eq("joint_id", instance.getJointId());
        List<Package> packageList = packageService.list(packageQueryWrapper);
        if (packageList.size() > 0) {
            return R.error("打包申请已提交,请勿重复提交");
        } else {
            // 创建流程实例
            FlowInstance packageApplication = bpmManager.createFlowInstanceByCode("packageApplication", instance.getId());
            if (packageApplication.getId().length() > 0) {
                packageService.save(instance);
            }
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }

//    @AceAuth("修改学生对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Package instance) {
        if (packageService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


//    @AceAuth("删除学生对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (packageService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}