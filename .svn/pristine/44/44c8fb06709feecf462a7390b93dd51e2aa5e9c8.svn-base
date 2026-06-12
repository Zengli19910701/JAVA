package com.example.demo.station.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.FileInfoDO;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.TeamStaff;
import com.example.demo.basic.service.TeamStaffService;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.entity.WipTaskStart;
import com.example.demo.station.model.*;
import com.example.demo.station.service.IOperatorReceiveService;
import com.example.demo.station.service.IQmsInspectionSheetItemService;
import com.example.demo.station.service.IQmsInspectionSheetService;
import com.example.demo.station.service.IWipTaskReceiveMaterialService;
import com.example.demo.station.util.FindProductChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/operatorReceive")
public class OperatorReceiveController extends BaseController {
    @Autowired
    private IOperatorReceiveService operatorReceiveService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private IWipTaskReceiveMaterialService iWipTaskReceiveMaterialService;
    @Autowired
    private IQmsInspectionSheetService iQmsInspectionSheetService;
    @Autowired
    private IQmsInspectionSheetItemService iQmsInspectionSheetItemService;
    @Autowired
    private IFile iFile;

    @RequestMapping(method = RequestMethod.POST)
    public R list(@RequestBody Map<String, Object> params){
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String userId=params.get("userId").toString();
        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = operatorReceiveService.getUnReceiveTasks(page,userId);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(method = RequestMethod.GET)
    public R get(@RequestParam Map<String, Object> params) {
        int size = Integer.parseInt(params.get("size").toString());
        int current = Integer.parseInt(params.get("current").toString());
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject=new JSONObject();
        Page<MaterialModel> page=new Page<>(current,size);
        TaskModel taskModel = operatorReceiveService.getDetail(taskId);
        IPage<MaterialModel> materialModelList=operatorReceiveService.getMaterialList(page,taskId);
        jsonObject.put("taskModel",taskModel);
        jsonObject.put("materialModelList",materialModelList);
        return R.ok().put("instance", jsonObject.toString());
    }

    @GetMapping(value = "/getIntegrityCheckDataList")
    public R getIntegrityCheckDataList(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Page<WipTaskReceiveMaterial> page = new Page<>(current, size);
        String taskId = params.get("taskId").toString();
        IPage<WipTaskReceiveMaterial> pageList=operatorReceiveService.getIntegrityCheckDataList(page,taskId);
        return R.ok().put("page", pageList);
    }

    @PutMapping(value = "/integrityCheck")
    public R integrityCheck(@RequestBody JSONObject params){
        String taskId=params.getString("taskId");
        String integrityCheckDataListStr=params.getString("integrityCheckDataList");
        List<WipTaskReceiveMaterial> materialList= JSON.parseArray(integrityCheckDataListStr,WipTaskReceiveMaterial.class);

        if (wipTaskService.update(new WipTask(),new UpdateWrapper<WipTask>().eq("id",taskId).set("isreceive","1"))
                && iWipTaskReceiveMaterialService.updateBatchById(materialList)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @PutMapping(value = "/scanCheck")
    public R scanCheck(@RequestBody WipTaskReceiveMaterial wipTaskReceiveMaterial){
        if (iWipTaskReceiveMaterialService.updateById(wipTaskReceiveMaterial)) {
            if(iWipTaskReceiveMaterialService.list(new QueryWrapper<WipTaskReceiveMaterial>()
                    .eq("TASK_ID",wipTaskReceiveMaterial.getTaskId())
                    .eq("IS_RECEIVE",0)).size()==0){
                wipTaskService.update(new WipTask(),new UpdateWrapper<WipTask>()
                        .eq("id",wipTaskReceiveMaterial.getTaskId())
                        .set("isreceive","1"));
            }
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

//    @PutMapping(value = "/start")
//    public R startTask(@RequestBody TaskModel taskModel){
//        UUID uuid = UUID.randomUUID();
//        Date actualDate=taskModel.getActualStartTime();
//
//        WipTaskStart wipTaskStart =new WipTaskStart();
//        wipTaskStart.setID(uuid.toString());
//        wipTaskStart.setTASK_ID(taskModel.getId());
//        wipTaskStart.setSTART_TIME(actualDate);
//        wipTaskStart.setSTART_USER_ID(taskModel.getStartPerson());
//
//        if(iQmsInspectionSheetService.list(new QueryWrapper<QmsInspectionSheet>()
//                .eq("TASK_ID",taskModel.getId())
//                .eq("CATEGORY",1)).size()==0){
//            operatorReceiveService.inspectionPreparation(taskModel.getId());
//        }
////生产
//        if (operatorReceiveService.startTask(wipTaskStart)
//                && operatorReceiveService.updateTask(taskModel.getId(),"生产",actualDate)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }

    @PutMapping(value = "/start")
    public R start(@RequestBody TaskModel taskModel){
        if (operatorReceiveService.start(taskModel)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @GetMapping(value = "/queryProductList")
    public R queryProductList(@RequestParam Map<String, Object> params){
        String orderNo=params.get("orderNo").toString();
        List<ProductModel> list=operatorReceiveService.getProductList(orderNo);
        List<ProductTreeModel> productTree= FindProductChildrenUtil.wrapTreeDataToTreeList(list);
        return R.ok().put("instance",productTree);
    }

    /**
     * 工艺指导书上传下载
     * @return
     */
    @RequestMapping(value = "getFileListByFromId",method = RequestMethod.GET)
    public R getFileListByFromId(@RequestParam Map<String,Object> params) {
        if (StringUtils.isBlank(params.get("formId").toString())) {
            return R.error("form_id 为空！");
        } else {
            List<FileInfoDO> list = iFile.listFileByFormId("productDrawing", params.get("formId").toString());
            return R.ok().put("list", list);
        }
    }

    /**
     * 工艺指导书上传下载
     * @return
     */
    @RequestMapping(value = "download",method = RequestMethod.GET)
    public R download(@RequestParam Map<String,Object> params) throws IOException {
        String configurationKey=params.get("configurationKey").toString();
        String fileToken=params.get("fileToken").toString();
        if (StringUtils.isBlank(params.get("fileToken").toString())) {
            return R.error("fileToken 为空！");
        } else {
            InputStream down=iFile.download(configurationKey,fileToken);
            return R.ok();
        }
    }
}
