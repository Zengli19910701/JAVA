package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.production.entity.ScBOM;
import com.example.demo.production.entity.ScSection;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.entity.WorkOrder;
import com.example.demo.production.model.ScBOMModel;
import com.example.demo.production.model.ScBOMTreeModel;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WorkOrderModel;
import com.example.demo.production.service.*;
import com.example.demo.production.util.FindsScBOMChildrenUtil;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/planEdit")
public class PlanEditController extends BaseController {
    @Autowired
    private WorkOrderService workOrderService;
    @Autowired
    private ScBOMService scBOMService;
    @Autowired
    private ScRouteService scRouteService;
    @Autowired
    private ScSectionService scSectionService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private BOMService bomService;
    @Autowired
    private BasInventoryService basInventoryService;
    @Autowired
    private ErpOrderService erpOrderService;
    /**
     * erp订单的 子订单 work_order列表
     *
     * @param params
     * @return
     */
    @RequestMapping(value = "erpOrderDetail", method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {

        String erpOrderId = params.get("erpOrderId").toString();
        Map<String, Object> map = new HashMap<>();
        map.put("erpOrderId", erpOrderId);
        List<WorkOrderModel> records = workOrderService.findWorkOrderListByErpOrderId(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        return R.ok().put("page", pageMap);
    }


    /**
     * 返回BOM树 （只有自制件）
     *
     * @param params
     * @return
     */
    @RequestMapping(value = "/queryBOMSelfMadeTreeByWorkOrderId", method = RequestMethod.GET)
    public R queryBOMSelfMadeTreeByWorkOrderId(@RequestParam Map<String, Object> params) {
        String workOrderId = params.get("workOrderId").toString();
        List<ScBOMModel> ist = workOrderService.queryBOMSelfMadeTreeByWorkOrderId(workOrderId);
        List<ScBOMTreeModel> list = FindsScBOMChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }

    /**
     * 生产订单工艺路线
     *
     * @param params
     * @return
     */
    @RequestMapping(value = "/queryProductProcessList", method = RequestMethod.GET)
    public R queryProductProcessList(@RequestParam Map<String, Object> params) {
        List<ScRouteModel> list = wipTaskService.queryProductProcessList(params);
        return R.ok().put("list", list);
    }

    /**
     * 生产订单bom 节点对应的工序信息
     *
     * @param params
     * @return
     */
    @RequestMapping(value = "/queryBomNodeProcessList", method = RequestMethod.GET)
    public R queryBomNodeProcessList(@RequestParam Map<String, Object> params) {
        List<ScRouteModel> list = workOrderService.queryBomNodeProcessList(params);
        return R.ok().put("list", list);
    }

    /**
     * 工艺路线查询
     *
     * @return
     */
    @RequestMapping(value = "queryRouteList", method = RequestMethod.GET)
    public R queryRouteList(@RequestParam("erpOrderId") String erpOrderId) {
        List<ScRouteModel> list = wipTaskService.queryRouteList(erpOrderId);
        return R.ok().put("list", list);
    }


    @Transactional
    @RequestMapping(value = "planEditEnd", method = RequestMethod.PUT)
    public R planEditEnd(@RequestBody Map<String, Object> params) {

        Integer okFlag = 1;

        String workOrderId = params.get("workOrderId").toString();
        QueryWrapper<ScBOM> queryWrapper = new QueryWrapper<ScBOM>()
                .eq("work_order_id", workOrderId)
                .and(i -> i.isNull("plan_end_time").or().isNull("plan_start_time"));
        List<ScBOM> scBOMList = scBOMService.list(queryWrapper);
        QueryWrapper<WipTask> wrapper = new QueryWrapper<WipTask>()
                .eq("work_order_id", workOrderId)
                .and(i -> i.isNull("plan_end_time").or().isNull("plan_start_time"));
        List<WipTask> wipTaskList = wipTaskService.list(wrapper);

        if (wipTaskList.size() > 0) {
            okFlag = 0;
        } else if (scBOMList.size() > 0) {
            for (ScBOM dou : scBOMList) {
//                if (basInventoryService.getById(bomService.getById(dou.getTecBomId()).getInventoryId()).getIsSelfMade() == 1) {
//                    okFlag = 0;
//                    break;
//                }
            }
        }

        if (okFlag == 0) {
            return R.error("提交失败,尚有工艺工序未排程");
        } else {
            WorkOrder workOrder = new WorkOrder();
            workOrder.setId(workOrderId);
            workOrder.setOrderState("派工");
            workOrderService.updateById(workOrder);
            WipTask wipTask = new WipTask();
            wipTask.setState("派工");
            QueryWrapper<WipTask> eq = new QueryWrapper<WipTask>().eq("work_order_id", workOrderId);
            wipTaskService.update(wipTask,eq);
            return R.ok("计划排程成功");
        }
    }


//    /**
//     * 生产订单bom 节点对应的工序信息
//     * @param params
//     * @return
//     */
//    @RequestMapping(value ="/queryWipRouteDetailList", method = RequestMethod.GET)
//    public R queryBomNodeProcessList(@RequestParam Map<String, Object> params) {
//        String workOrderId = params.get("workOrderId").toString();
//        List<WipTaskModel> list = wipTaskService.queryWorkOrderProcessList(workOrderId);
//        return R.ok().put("list", list);
//    }

    /**
     * 修改工段的信息（时间）
     *
     * @param instance
     * @return
     */
    @RequestMapping(value = "action/updateSectionInfo", method = RequestMethod.PUT)
    public R updateSectionInfo(@RequestBody ScSection instance) {

        System.out.println(instance);
        if (scSectionService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    /**
     * 修改生产BOM节点的信息（时间）
     *
     * @param instance
     * @return
     */
    @RequestMapping(value = "action/updateBomNodeInfo", method = RequestMethod.PUT)
    public R updateBomNodeInfo(@RequestBody ScBOM instance) {
        if (scBOMService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    /**
     * 修改生产ROUTE节点的信息（时间）
     *
     * @param instance
     * @return
     */
    @RequestMapping(value = "action/updateScRouteInfo", method = RequestMethod.PUT)
    public R updateScRouteInfo(@RequestBody WipTask instance) {
        if (wipTaskService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


}