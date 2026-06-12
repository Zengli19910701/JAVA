package com.example.demo.station.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.station.model.MaterialModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.IInspectorFinishService;
import com.example.demo.station.service.IOperatorReceiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/inspectorFinish")
public class InspectorFinishController extends BaseController {
    @Autowired
    private IInspectorFinishService iInspectorFinishService;

    @Autowired
    private IOperatorReceiveService iOperatorReceiveService;

    @RequestMapping(method = RequestMethod.POST)
    public R list(@RequestBody Map<String, Object> params){
        String userId=params.get("userId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = iInspectorFinishService.getFinishTasks(page,userId);
        return R.ok().put("page", pageList);
    }

//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        TaskModel instance = iInspectorFinishService.getDetail(id);
//        return R.ok().put("instance", instance);
//    }

    @RequestMapping(method = RequestMethod.GET)
    public R get(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject=new JSONObject();
        Page<MaterialModel> page=new Page<>(current,size);
        TaskModel taskModel = iInspectorFinishService.getDetail(taskId);
        IPage<MaterialModel> materialModelList=iOperatorReceiveService.getMaterialList(page,taskId);
        jsonObject.put("taskModel",taskModel);
        jsonObject.put("materialModelList",materialModelList);
        return R.ok().put("instance", jsonObject.toString());
    }
}
