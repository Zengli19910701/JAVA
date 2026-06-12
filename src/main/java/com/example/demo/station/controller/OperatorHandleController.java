package com.example.demo.station.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IOrg;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.model.InspectionRecordModel;
import com.example.demo.station.model.MaterialModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/operatorHandle")
public class OperatorHandleController extends BaseController {
    @Autowired
    private IOperatorHandleService iOperatorHandleService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private IWipTaskReceiveMaterialService iWipTaskReceiveMaterialService;
    @Autowired
    private IOperatorReceiveService iOperatorReceiveService;
    @Autowired
    private IQmsInspectionSheetService iQmsInspectionSheetService;
    @Autowired
    private IQmsInspectionSheetItemService iQmsInspectionSheetItemService;
    @Autowired
    private ErpOrderService erpOrderService;
    @Autowired
    private ISecurity iSecurity;
    @Autowired
    private IUser iUser;
    @Autowired
    private IOrg iOrg;

    @RequestMapping(method = RequestMethod.POST)
    public R list(@RequestBody Map<String, Object> params){
        String userId=params.get("userId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = iOperatorHandleService.getHandleTasks(page,userId);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        TaskModel instance = iOperatorHandleService.getDetail(id);
        return R.ok().put("instance", instance);
    }

    @RequestMapping(method = RequestMethod.GET)
    public R get(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject=new JSONObject();
        Page<MaterialModel> page=new Page<>(current,size);
        TaskModel taskModel = iOperatorHandleService.getDetail(taskId);
        IPage<MaterialModel> materialModelList=iOperatorReceiveService.getMaterialList(page,taskId);
        jsonObject.put("taskModel",taskModel);
        jsonObject.put("materialModelList",materialModelList);
        return R.ok().put("instance", jsonObject.toString());
    }

    @GetMapping(value = "/getInspectionItems")
    public R getInspectionItems(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
        QmsInspectionSheet qmsInspectionSheet=iQmsInspectionSheetService
                .getOne(new QueryWrapper<QmsInspectionSheet>()
                        .eq("TASK_ID",taskId)
                        .eq("CATEGORY",1));
        Page<QmsInspectionSheetItem> page=new Page<>(current,size);
        IPage<QmsInspectionSheetItem> pageList=iQmsInspectionSheetItemService
                .page(page,new QueryWrapper<QmsInspectionSheetItem>()
                        .eq("sheet_id",qmsInspectionSheet.getId()));
        return R.ok().put("page", pageList);
    }

    @PostMapping(value = "/inspect")
    public R inspect(@RequestBody QmsInspectionSheetItem qmsInspectionSheetItem) {
        if(iQmsInspectionSheetItemService.updateById(qmsInspectionSheetItem)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PostMapping(value = "/qualified")
    public R qualified(@RequestBody QmsInspectionSheet qmsInspectionSheet) {
        if(iQmsInspectionSheetService.updateById(qmsInspectionSheet)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PutMapping(value = "/finish")
    public R finishTask(@RequestBody JSONObject params){
        if (iOperatorHandleService.finish(params)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PostMapping(value="/getInspectionRecords")
    public R getInspectionRecords(@RequestBody Map<String, Object> params){
        String taskId=params.get("taskId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<InspectionRecordModel> page = new Page<>(current, size);
        IPage<InspectionRecordModel> pageList = iOperatorHandleService.getInspectionRecords(page,taskId);
        return R.ok().put("page", pageList);
    }

    @GetMapping(value = "/getOperatorList")
    public R getOperatorList(@RequestParam Map<String, Object> params) {
        String userId = params.get("userId").toString();
        String depId= iSecurity.getMainDeptByUserId(userId).getId();
        List<SysUserDO> userList= iUser.getUsersByDepId(depId);
        return R.ok().put("instance", userList);
    }
}
