package com.example.demo.logistics.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.model.TaskModel;
import com.example.demo.logistics.service.TaskService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/logistics/Task")
public class TaskController extends BaseController {
    @Autowired
    private TaskService taskService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        TaskModel searchModel = JSONObject.parseObject(search,TaskModel.class);

        Page<TaskModel> page = new Page<>(current, size);
        IPage<TaskModel> pageList = taskService.queryTaskList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search",required = false) String search) throws IOException {
        TaskModel searchModel = JSONObject.parseObject(search,TaskModel.class);

        List<TaskModel> pageList = taskService.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\zyTask";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "转运任务" + formatter.format(dt)+".xlsx";
        //创建文件夹
        File dir = new File(filePath);
        if (!dir.exists()) {
            dir.mkdir();
        }
        //创建文件
        File file = new File(filePath, filename);
        try {
            if (file.createNewFile()) {
                System.out.println("文件创建成功");
            } else {
                System.out.println("文件已存在");
            }
        } catch (IOException e) {
            System.out.println("文件创建失败：" + e.getMessage());
            return R.error("文件创建失败：" + e.getMessage());
        }
        // 创建工作簿
        Workbook workbook = new SXSSFWorkbook();
        // 创建工作表
        Sheet sheet = workbook.createSheet("Sheet1");
        // 创建表头行
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = createHeaderCellStyle(workbook);
        String[] headers = {
                "任务ID","任务编号", "任务类型", "任务状态",
                "任务当前流程", "发起人", "发起时间",  "发起部门",
                "项目组名", "项目号", "装运货物名称", "货物长度", "货物宽度",
                "货物高度" , "货物重量", "车型", "起运点", "卸货点",
                "备注", "部门审核人",  "审核通过时间", "审核不通过时间",
                "流程外原因", "流程外原因提交时间", "例外审核人", "例外审核人ID", "例外审核时间",
                "过桥费", "起重工", "司机（转运员）", "司机（转运员）ID", "司机接单时间",
                "司机到达起运点" , "发起人确认装货完成" , "司机到达卸货点", "发起人确认卸货完成", "响应评价",
                "任务评价" , "评价内容", "佳安总调接单" , "佳安总调接单人", "佳安总调接单人ID",
                "佳安总调指派", "任务车辆", "车辆型号", "跨区", "回退人ID",
                "回退原因" , "回退时间", "任务取消原因", "任务取消时间", "发起人电话",
                "预计起运时间"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (TaskModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            //任务ID
            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getTaskId());
            cell0.setCellStyle(dataStyle);
//            //发起人ID
//            Cell cell1 = dataRow.createCell(1);
//            cell1.setCellValue(data.getUserId());
//            cell1.setCellStyle(dataStyle);
            //任务编号
            Cell cell2 = dataRow.createCell(1);
            cell2.setCellValue(data.getTaskNumber());
            cell2.setCellStyle(dataStyle);
            //任务类型
            Cell cell3 = dataRow.createCell(2);
            cell3.setCellValue(getTaskType(data.getTaskType()));
            cell3.setCellStyle(dataStyle);
            //任务状态
            Cell cell4 = dataRow.createCell(3);
            cell4.setCellValue(getStatusText(data.getTaskStatus()));
            cell4.setCellStyle(dataStyle);
            //任务当前流程
            Cell cell5 = dataRow.createCell(4);
            cell5.setCellValue(data.getTaskDesc());
            cell5.setCellStyle(dataStyle);
            //发起人
            Cell cell6 = dataRow.createCell(5);
            cell6.setCellValue(data.getSponsor());
            cell6.setCellStyle(dataStyle);
            //发起时间
            Cell cell7 = dataRow.createCell(6);
            cell7.setCellValue(data.getCalltime());
            cell7.setCellStyle(dataStyle);
//            //发起部门ID
//            Cell cell8 = dataRow.createCell(8);
//            cell8.setCellValue(data.getDeptmentId());
//            cell8.setCellStyle(dataStyle);
            //发起部门
            Cell cell9 = dataRow.createCell(7);
            cell9.setCellValue(data.getDeptName());
            cell9.setCellStyle(dataStyle);
            //项目组名
            Cell cell10 = dataRow.createCell(8);
            cell10.setCellValue(data.getTeamstationName());
            cell10.setCellStyle(dataStyle);
            //项目号
            Cell cell11 = dataRow.createCell(9);
            cell11.setCellValue(data.getProjectNumber());
            cell11.setCellStyle(dataStyle);
            //装运货物名称
            Cell cell12 = dataRow.createCell(10);
            cell12.setCellValue(data.getProductName());
            cell12.setCellStyle(dataStyle);
            //货物长度
            Cell cell13 = dataRow.createCell(11);
            cell13.setCellValue(data.getProductLength());
            cell13.setCellStyle(dataStyle);
            //货物宽度
            Cell cell14 = dataRow.createCell(12);
            cell14.setCellValue(data.getProductWidth());
            cell14.setCellStyle(dataStyle);
            //货物高度
            Cell cell15 = dataRow.createCell(13);
            cell15.setCellValue(data.getProductHight());
            cell15.setCellStyle(dataStyle);
            //货物重量
            Cell cell16 = dataRow.createCell(14);
            cell16.setCellValue(data.getProductWeight());
            cell16.setCellStyle(dataStyle);
            //车型
            Cell cell17 = dataRow.createCell(15);
            cell17.setCellValue(data.getVehicleType());
            cell17.setCellStyle(dataStyle);
            //起运点
            Cell cell18 = dataRow.createCell(16);
            cell18.setCellValue(data.getStartPos());
            cell18.setCellStyle(dataStyle);
            //卸货点
            Cell cell19 = dataRow.createCell(17);
            cell19.setCellValue(data.getEndPos());
            cell19.setCellStyle(dataStyle);
            //备注
            Cell cell20 = dataRow.createCell(18);
            cell20.setCellValue(data.getDistance());
            cell20.setCellStyle(dataStyle);
            //部门审核人
            Cell cell21 = dataRow.createCell(19);
            cell21.setCellValue(data.getAuditor());
            cell21.setCellStyle(dataStyle);
//            //部门审核人ID
//            Cell cell22 = dataRow.createCell(22);
//            cell22.setCellValue(data.getAuditorId());
//            cell22.setCellStyle(dataStyle);
            //审核通过时间
            Cell cell23 = dataRow.createCell(20);
            cell23.setCellValue(data.getAuditTime());
            cell23.setCellStyle(dataStyle);
            //审核不通过时间
            Cell cell24 = dataRow.createCell(21);
            cell24.setCellValue(data.getUnauditTime());
            cell24.setCellStyle(dataStyle);
            //流程外原因
            Cell cell25 = dataRow.createCell(22);
            cell25.setCellValue(data.getReasonSub());
            cell25.setCellStyle(dataStyle);
            //流程外原因提交时间
            Cell cell26 = dataRow.createCell(23);
            cell26.setCellValue(data.getReasubTime());
            cell26.setCellStyle(dataStyle);
            //例外审核人
            Cell cell27 = dataRow.createCell(24);
            cell27.setCellValue(data.getApprover());
            cell27.setCellStyle(dataStyle);
            //例外审核人ID
            Cell cell28 = dataRow.createCell(25);
            cell28.setCellValue(data.getApproverId());
            cell28.setCellStyle(dataStyle);
            //例外审核时间
            Cell cell29 = dataRow.createCell(26);
            cell29.setCellValue(data.getApprovalTime());
            cell29.setCellStyle(dataStyle);
            //过桥费
            Cell cell30 = dataRow.createCell(27);
            cell30.setCellValue(data.getRoadroll());
            cell30.setCellStyle(dataStyle);
            //起重工
            Cell cell31 = dataRow.createCell(28);
            cell31.setCellValue(data.getCraneman());
            cell31.setCellStyle(dataStyle);
            //司机（转运员）
            Cell cell32 = dataRow.createCell(29);
            cell32.setCellValue(data.getDriver());
            cell32.setCellStyle(dataStyle);
            //司机（转运员）ID
            Cell cell33 = dataRow.createCell(30);
            cell33.setCellValue(data.getDriverId());
            cell33.setCellStyle(dataStyle);
            //司机接单时间
            Cell cell34 = dataRow.createCell(31);
            cell34.setCellValue(data.getDriverRecTime());
            cell34.setCellStyle(dataStyle);
            //司机到达起运点
            Cell cell35 = dataRow.createCell(32);
            cell35.setCellValue(data.getLoadBegTime());
            cell35.setCellStyle(dataStyle);
            //发起人确认装货完成
            Cell cell36 = dataRow.createCell(33);
            cell36.setCellValue(data.getLoadEndTime());
            cell36.setCellStyle(dataStyle);
            //司机到达卸货点
            Cell cell37 = dataRow.createCell(34);
            cell37.setCellValue(data.getUnloadBegTime());
            cell37.setCellStyle(dataStyle);
            //发起人确认卸货完成
            Cell cell38 = dataRow.createCell(35);
            cell38.setCellValue(data.getUnloadEndTime());
            cell38.setCellStyle(dataStyle);
            //响应评价
            Cell cell39 = dataRow.createCell(36);
            cell39.setCellValue(data.getLogisticsRating());
            cell39.setCellStyle(dataStyle);
            //任务评价
            Cell cell40 = dataRow.createCell(37);
            cell40.setCellValue(data.getTaskRating());
            cell40.setCellStyle(dataStyle);
            //评价内容
            Cell cell41 = dataRow.createCell(38);
            cell41.setCellValue(data.getRatingDescription());
            cell41.setCellStyle(dataStyle);
            //佳安总调接单
            Cell cell42 = dataRow.createCell(39);
            cell42.setCellValue(data.getReceiveTime());
            cell42.setCellStyle(dataStyle);
            //佳安总调接单人
            Cell cell43 = dataRow.createCell(40);
            cell43.setCellValue(data.getReceiver());
            cell43.setCellStyle(dataStyle);
            //佳安总调接单人ID
            Cell cell44 = dataRow.createCell(41);
            cell44.setCellValue(data.getReceiverId());
            cell44.setCellStyle(dataStyle);
            //佳安总调接单人ID
            Cell cell45 = dataRow.createCell(42);
            cell45.setCellValue(data.getSelectTime());
            cell45.setCellStyle(dataStyle);
            //佳安总调接单人ID
            Cell cell46 = dataRow.createCell(43);
            String strVehicleId = "";
            if (data.getVehicleId()==null){
                strVehicleId = "";
            }else {
                strVehicleId = String.valueOf(data.getVehicleId());
            }
            cell46.setCellValue(strVehicleId);
            cell46.setCellStyle(dataStyle);
            //车辆型号
            Cell cell47 = dataRow.createCell(44);
            cell47.setCellValue(data.getModel());
            cell47.setCellStyle(dataStyle);
            //跨区
            Cell cell48 = dataRow.createCell(45);
            String strRegionRegionId = "";
            if (data.getRegionRegionId()==null){
                strRegionRegionId = "";
            }else {
                strRegionRegionId = String.valueOf(data.getRegionRegionId());
            }
            cell48.setCellValue(strRegionRegionId);
            cell48.setCellStyle(dataStyle);
            //回退人ID
            Cell cell49 = dataRow.createCell(46);
            cell49.setCellValue(data.getBackoffId());
            cell49.setCellStyle(dataStyle);
            //回退原因
            Cell cell50 = dataRow.createCell(47);
            cell50.setCellValue(data.getBackoffRea());
            cell50.setCellStyle(dataStyle);
            //回退时间
            Cell cell51 = dataRow.createCell(48);
            cell51.setCellValue(data.getBackoffTime());
            cell51.setCellStyle(dataStyle);
            //任务取消原因
            Cell cell52 = dataRow.createCell(49);
            cell52.setCellValue(data.getCancelRea());
            cell52.setCellStyle(dataStyle);
            //任务取消时间
            Cell cell53 = dataRow.createCell(50);
            cell53.setCellValue(data.getCancelReaTime());
            cell53.setCellStyle(dataStyle);
            //发起人电话
            Cell cell54 = dataRow.createCell(51);
            cell54.setCellValue(data.getPhonenumber());
            cell54.setCellStyle(dataStyle);
            //预计起运时间
            Cell cell55 = dataRow.createCell(52);
            cell55.setCellValue(data.getStarttime());
            cell55.setCellStyle(dataStyle);
        }
        // 导出 Excel 文件
        FileOutputStream fileOut = null;
        try {
            fileOut = new FileOutputStream(filePath+"\\"+filename);
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (fileOut != null) {
                    fileOut.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            workbook.close();
        }
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/zyTask/"+filename);
//        return R.ok().put("page", pageList);
    }
    private static CellStyle createHeaderCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        return style;
    }
    private static CellStyle createDataCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        DataFormat format = workbook.createDataFormat();
        style.setDataFormat(format.getFormat("@")); // 文本格式
        return style;
    }
    //任务类型文字
    public String getTaskType(String status) {
        if (status == null) {
            return "任务类型为空";
        }
        switch (status) {
            case "1":
                return "平板车/吊车";
            case "2":
                return "值班车";
            case "3":
                return "叉车/电瓶车";
            case "4":
                return "厂外车";
            default:
                return status;
        }
    }
    //任务状态文字
    public String getStatusText(String status) {
        if (status == null) {
            return "任务状态为空";
        }
        switch (status) {
            case "LANUCHED":
                return "流程中";
            case "OVERTIME":
                return "流程中";
            case "ALLFINISHED":
                return "完结";
            case "CANCELED":
                return "取消";
            default:
                return status;
        }
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Task task = taskService.getById(id);
        return R.ok().put("instance", task);
    }

//    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Task instance) {

        List<Object> basProject = taskService.listObjs(new QueryWrapper<Task>().eq("task_number", instance.getTaskNumber()));
        if (basProject.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (taskService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


//    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Task instance)
    {
        if (taskService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


//    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Task> wrapper = new QueryWrapper<>();
        wrapper.in("task_id", idList);
        taskService.remove(wrapper);
        if (taskService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
