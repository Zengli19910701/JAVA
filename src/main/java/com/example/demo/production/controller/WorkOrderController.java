package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.production.entity.WorkOrder;
import com.example.demo.production.model.WorkOrderModel;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.production.service.WorkOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workOrder")
public class WorkOrderController extends BaseController {
    @Autowired
    private WorkOrderService workOrderService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;

    /**
     * workOrder列表
     * @param current
     * @param size
     * @param firstDataId
     * @param search
     * @return
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "search") String search) {
        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        Page<WorkOrderModel> page = new Page<>(current, size);
        IPage<WorkOrderModel> pageList = workOrderService.queryWorkOrderList(page, idList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryWorkOrderFinishList",method = RequestMethod.GET)
    public R queryWorkOrderFinishList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "search") String search) {
        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        Page<WorkOrderModel> page = new Page<>(current, size);
        IPage<WorkOrderModel> pageList = workOrderService.queryWorkOrderFinishList(page, idList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        WorkOrder workOrder = workOrderService.getById(id);
        return R.ok().put("instance", workOrder);
    }

    @RequestMapping(value = "/carryOut/{id}",method = RequestMethod.POST)
    public R carryOut(@PathVariable("id") String id) {
        try {
            if (workOrderService.workOrderCarryOut(id)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            } else {
                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
            }
        } catch (Exception e) {
            return R.error(e.getMessage());
        }

    }

    @RequestMapping(value = "/stop/{id}",method = RequestMethod.POST)
    public R stop(@PathVariable("id") String id) {
        if (workOrderService.workOrderStop(id)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(value = "/keepOn/{id}",method = RequestMethod.POST)
    public R keepOn(@PathVariable("id") String id) {
        if (workOrderService.workOrderKeepOn(id)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(value = "/cancel/{id}",method = RequestMethod.POST)
    public R cancel(@PathVariable("id") String id) {
        if (workOrderService.workOrderCancel(id)) {
            return R.ok("取消成功，订单已取消拆解");
        }
        return R.error("已下发订单不可取消!");
    }



    //    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (workOrderService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }

}