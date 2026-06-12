package com.example.demo.station.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.model.MaterialModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/operatorFinish")
public class OperatorFinishController extends BaseController {
    @Autowired
    private IOperatorFinishService iOperatorFinishService;
    @Autowired
    private IOperatorHandleService handleService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private IWipTaskEndUserService iWipTaskEndUserService;
    @Autowired
    private IOperatorReceiveService iOperatorReceiveService;

    @RequestMapping(method = RequestMethod.POST)
    public R list(@RequestBody Map<String, Object> params) {
        String userId = params.get("userId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = iOperatorFinishService.getFinishTasks(page, userId);
        return R.ok().put("page", pageList);
    }

//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        TaskModel instance = iOperatorFinishService.getDetail(id);
//        return R.ok().put("instance", instance);
//    }

    @RequestMapping(method = RequestMethod.GET)
    public R get(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject = new JSONObject();
        Page<MaterialModel> page = new Page<>(current, size);
        TaskModel taskModel = iOperatorFinishService.getDetail(taskId);
        IPage<MaterialModel> materialModelList = iOperatorReceiveService.getMaterialList(page, taskId);
        jsonObject.put("taskModel", taskModel);
        jsonObject.put("materialModelList", materialModelList);
        return R.ok().put("instance", jsonObject.toString());
    }

    @GetMapping(value = "/getEndUsers")
    public R getEndUsers(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
//        IPage<WipTaskEndUser> pageList = iWipTaskEndUserService
//                .page(new Page<>(current, size),new QueryWrapper<WipTaskEndUser>()
//                        .eq(StringUtils.isNotBlank(taskId),"task_id",taskId));
        IPage<WipTaskEndUser> pageList = iOperatorFinishService.getEndUsers(new Page<>(current, size), taskId);
        return R.ok().put("page", pageList);
    }

    @PostMapping("/allocateRatedHour")
    public R allocateRatedHour(@RequestBody List<WipTaskEndUser> userList) {
        if (iWipTaskEndUserService.updateBatchById(userList)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }
}
