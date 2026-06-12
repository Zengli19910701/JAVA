package com.example.demo.workerjob.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.workerjob.entity.qzTask;
import com.example.demo.workerjob.model.qzTaskModel;
import com.example.demo.workerjob.service.qzTaskService;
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
@RequestMapping("/workerjob/qzTask")
public class qzTaskController extends BaseController {
    @Autowired
    private qzTaskService qzTaskSer;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        qzTaskModel searchModel = JSONObject.parseObject(search,qzTaskModel.class);

        Page<qzTaskModel> page = new Page<>(current, size);
        IPage<qzTaskModel> pageList = qzTaskSer.queryQZTaskList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search",required = false) String search) throws IOException {
        qzTaskModel searchModel = JSONObject.parseObject(search,qzTaskModel.class);

        List<qzTaskModel> pageList = qzTaskSer.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\qzTask";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "起重完工任务" + formatter.format(dt)+".xlsx";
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
                "任务号", "发起人", "部门", "接收人", "班次",
                "协同人员" , "响应时长" , "起重时长" , "起重工接单时间", "起重工完工时间",
                "任务号" , "发起人完工时间" , "呼叫时间" , "任务评价" , "任务说明"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (qzTaskModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getTaskId());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = dataRow.createCell(1);
            cell1.setCellValue(data.getUser());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(2);
            cell2.setCellValue(data.getDept());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(3);
            cell3.setCellValue(data.getJsr());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(4);
            String strShiftId="";
            if (data.getShiftId()==null){
                strShiftId="";
            }else {
                strShiftId= String.valueOf(data.getShiftId());
            }
            cell4.setCellValue(strShiftId);
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(5);
            cell5.setCellValue(data.getTeamPerson());
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(6);
            cell6.setCellValue(data.getResponseDuration());
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(7);
            cell7.setCellValue(data.getCraneDuration());
            cell7.setCellStyle(dataStyle);

            Cell cell8 = dataRow.createCell(8);
            String strOrderTime = "";
            if (data.getOrderTime()==null){
                strOrderTime = "";
            }else {
                strOrderTime = formatter1.format(data.getOrderTime());
            }
            cell8.setCellValue(strOrderTime);
            cell8.setCellStyle(dataStyle);

            Cell cell9 = dataRow.createCell(9);
            String strCraneFinishedTime = "";
            if (data.getCraneFinishedTime()==null){
                strCraneFinishedTime = "";
            }else {
                strCraneFinishedTime = formatter1.format(data.getCraneFinishedTime());
            }
            cell9.setCellValue(strCraneFinishedTime);
            cell9.setCellStyle(dataStyle);

            Cell cell10 = dataRow.createCell(10);
            cell10.setCellValue(data.getTaskId());
            cell10.setCellStyle(dataStyle);

            Cell cell11 = dataRow.createCell(11);
            String strCallFinishedTime = "";
            if (data.getCallFinishedTime()==null){
                strCallFinishedTime = "";
            }else {
                strCallFinishedTime = formatter1.format(data.getCallFinishedTime());
            }
            cell11.setCellValue(strCallFinishedTime);
            cell11.setCellStyle(dataStyle);

            Cell cell12 = dataRow.createCell(12);
            String strCallTime = "";
            if (data.getCallTime()==null){
                strCallTime = "";
            }else {
                strCallTime = formatter1.format(data.getCallTime());
            }
            cell12.setCellValue(strCallTime);
            cell12.setCellStyle(dataStyle);

            Cell cell13 = dataRow.createCell(13);
            cell13.setCellValue(data.getTaskRating());
            cell13.setCellStyle(dataStyle);

            Cell cell14 = dataRow.createCell(14);
            cell14.setCellValue(data.getTaskDescription());
            cell14.setCellStyle(dataStyle);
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
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/qzTask/"+filename);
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

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        qzTask getOne = qzTaskSer.getById(id);
        return R.ok().put("instance", getOne);
    }

//    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody qzTask instance) {

        List<Object> bas = qzTaskSer.listObjs(new QueryWrapper<qzTask>().eq("task_id", instance.getTaskId()));
        if (bas.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (qzTaskSer.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


//    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody qzTask instance)
    {
        if (qzTaskSer.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


//    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<qzTask> wrapper = new QueryWrapper<>();
        wrapper.in("task_id", idList);
        qzTaskSer.remove(wrapper);
        if (qzTaskSer.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
