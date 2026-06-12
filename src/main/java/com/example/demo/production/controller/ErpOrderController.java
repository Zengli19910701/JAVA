package com.example.demo.production.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.Offer;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.service.*;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/erpOrder")
public class ErpOrderController extends BaseController {
    @Autowired
    private ErpOrderService erpOrderService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    private BasInventoryService basInventoryService;
    @Autowired
    private BOMService bomService;
    @Autowired
    private WorkOrderService workOrderService;
    @Autowired
    private EncodingRuleService encodingRuleService;
    @Autowired
    private ScBOMService scBOMService;
    @Autowired
    private BpmManager bpmManager;
    @Autowired
    IFile iFile;
    @Autowired
    OfferService offerService;
    @Autowired
    NodeService nodeService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        QueryWrapper<BasInventoryCategory> queryWrapper = new QueryWrapper<BasInventoryCategory>()
                .eq("hide_flag", "0")
//                .likeRight("SORT_PATH", "A")
                .orderByAsc("sort_path", "category_name");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(queryWrapper);
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }


    //    @AceAuth("获取生产订单列表并分页")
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

        Page<ErpOrderModel> page = new Page<>(current, size);
        IPage<ErpOrderModel> pageList = erpOrderService.queryErpOrderList(page, idList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ErpOrder erpOrder = erpOrderService.getById(id);
        return R.ok().put("instance", erpOrder);
    }

    @RequestMapping(value = "findErpOrderInfo/{id}", method = RequestMethod.GET)
    public R findErpOrderInfo(@PathVariable("id") String id) {
        ErpOrderModel erpOrder = erpOrderService.findErpOrderInfo(id);
        List<Offer> list = offerService.list(new QueryWrapper<Offer>().eq("joint_id", id).orderByAsc("sequence"));
//        List<Node> ist = nodeService.list(new QueryWrapper<Node>()
//                .eq("joint_id", id)
//                .orderByAsc("sequence"));
//        List<NodeTreeModel> nodeList = FindsNodeChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("instance", erpOrder).put("list", list);
    }


    @RequestMapping(method = RequestMethod.POST)
    public R addErpOrder(@RequestBody JSONObject jsonObject) {

        if (erpOrderService.addErpOrder(jsonObject)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(value = "/updateOrderInfo", method = RequestMethod.PUT)
    public R updateOrderInfo(@RequestBody ErpOrder instance) {
        if (erpOrderService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    /**
     * 订单下发执行
     */
    @RequestMapping(value = "/carryOut/{id}", method = RequestMethod.POST)
    public R carryOut(@PathVariable("id") String id) {
        if (erpOrderService.orderCarryOut(id)) {
            return R.ok("下发成功!");
        }
        return R.error("操作失败!");
    }



}