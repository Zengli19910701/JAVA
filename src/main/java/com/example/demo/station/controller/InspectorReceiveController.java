package com.example.demo.station.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.basic.service.BasRouteService;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.model.MaterialModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.*;
import org.bouncycastle.cms.PasswordRecipientId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/inspectorReceive")
public class InspectorReceiveController extends BaseController {
    @Autowired
    private IInspectorReceiveService iInspectorReceiveService;
    @Autowired
    private IQmsInspectionSheetService iQmsInspectionSheetService;
    @Autowired
    private IQmsInspectionSheetItemService iQmsInspectionSheetItemService;
    @Autowired
    private IOperatorReceiveService iOperatorReceiveService;
    @Autowired
    private BasProcessService basProcessService;
    @Autowired
    private WipTaskService wipTaskService;

    @Autowired
    private BasRouteService basRouteService;

    @RequestMapping(method = RequestMethod.POST)
    public R list(@RequestBody Map<String, Object> params){
        String userId=params.get("userId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = iInspectorReceiveService.queryReceiveTask(page,userId);
        return R.ok().put("page", pageList);
    }

//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        TaskModel instance = iInspectorReceiveService.getReceiveItemDetail(id);
//        return R.ok().put("instance", instance);
//    }

    @RequestMapping(method = RequestMethod.GET)
    public R get(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject=new JSONObject();
        Page<MaterialModel> page=new Page<>(current,size);
        TaskModel taskModel = iInspectorReceiveService.getReceiveItemDetail(taskId);
        IPage<MaterialModel> materialModelList=iOperatorReceiveService.getMaterialList(page,taskId);
        jsonObject.put("taskModel",taskModel);
        jsonObject.put("materialModelList",materialModelList);
        return R.ok().put("instance", jsonObject.toString());
    }

    @GetMapping(value = "/{id}")
    public R get(@PathVariable("id")String id){
        QmsInspectionSheet qmsInspectionSheet=iQmsInspectionSheetService.getById(id);
        TaskModel taskModel;
        if(qmsInspectionSheet.getRepairId()==null){
            taskModel = iInspectorReceiveService.getReceiveItemDetail(qmsInspectionSheet.getTaskId());
        }else {
            taskModel = iInspectorReceiveService.getRepairTask(qmsInspectionSheet.getRepairId());
        }
        String processId=iInspectorReceiveService.getProcessId(taskModel.getRouteId());
        BasProcess process=basProcessService.getById(processId);
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("taskModel",taskModel);
        jsonObject.put("qmsInspectionSheet",qmsInspectionSheet);
        jsonObject.put("process",process);
        return R.ok().put("instance",jsonObject.toString());
    }

//    @PutMapping()
//    public R update(@RequestBody QmsInspectionSheet qmsInspectionSheet) {
//        if (iQmsInspectionSheetService.updateById(qmsInspectionSheet)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }

    @GetMapping(value = "/getInspectionItems")
    public R getInspectionItems(@RequestParam Map<String, Object> params){
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId=params.get("taskId").toString();
        QmsInspectionSheet qmsInspectionSheet=iQmsInspectionSheetService
                .getOne(new QueryWrapper<QmsInspectionSheet>()
                        .eq("TASK_ID",taskId)
                        .eq("CATEGORY",0));
        Page<QmsInspectionSheetItem> page=new Page<>(current,size);
        IPage<QmsInspectionSheetItem> pageList=iQmsInspectionSheetItemService
                .page(page,new QueryWrapper<QmsInspectionSheetItem>()
                        .eq("sheet_id",qmsInspectionSheet.getId()));

        return R.ok().put("page",pageList);
    }

    @PostMapping(value = "/inspect")
    public R inspect(@RequestBody QmsInspectionSheetItem qmsInspectionSheetItem) {
        if(iQmsInspectionSheetItemService.updateById(qmsInspectionSheetItem)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PostMapping(value = "/qualified")
    public R qualified(@RequestBody JSONObject params) {
        if(iInspectorReceiveService.qualified(params)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PutMapping(value = "/unqualified")
    public R unqualified(@RequestBody JSONObject params) {
        if (iInspectorReceiveService.unqualified(params)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PostMapping(value = "/repair")
    public R repair(@RequestBody JSONObject params) {
        if(iInspectorReceiveService.repair(params)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }
}
