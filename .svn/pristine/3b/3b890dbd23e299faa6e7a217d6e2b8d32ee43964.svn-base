package com.example.demo.inspectorjob.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;

import com.example.demo.inspectorjob.entity.bjTask;
import com.example.demo.inspectorjob.model.bjTaskModel;
import com.example.demo.inspectorjob.service.bjTaskService;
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
@RequestMapping("/inspectorjob/bjTask")
public class bjTaskController extends BaseController {
    @Autowired
    private bjTaskService bjTaskSer;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        bjTaskModel searchModel = JSONObject.parseObject(search,bjTaskModel.class);

        Page<bjTaskModel> page = new Page<>(current, size);
        IPage<bjTaskModel> pageList = bjTaskSer.queryBJTaskList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search",required = false) String search)  throws IOException {
        bjTaskModel searchModel = JSONObject.parseObject(search,bjTaskModel.class);

        List<bjTaskModel> pageList = bjTaskSer.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\bjTask";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "报检任务" + formatter.format(dt)+".xlsx";
        if(searchModel.getIsTreate().equals("fyc")){
            filename = "报检完工任务" + formatter.format(dt)+".xlsx";
        }else if (searchModel.getIsTreate().equals("yc")){
            filename = "报检异常任务" + formatter.format(dt)+".xlsx";
        }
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
                "发起部门", "发起人", "报检地点", "接单人", "检验组",
                "发单时间" , "零件数量" , "接单时间" , "响应时间", "暂停时间",
                "总检验时间(含暂停)" , "检验时间" , "完成时间" , "任务状态" , "工程编号" ,
                "零件名称" , "工序" , "异常原因" , "异常处理时间" , "备注"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (bjTaskModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getDept());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = dataRow.createCell(1);
            cell1.setCellValue(data.getUser());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(2);
            cell2.setCellValue(data.getRegionName());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(3);
            cell3.setCellValue(data.getJsr());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(4);
            cell4.setCellValue(data.getCheckGroupName());
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(5);
            String strCallTime = "";
            if (data.getCallTime()==null){
                strCallTime = "";
            }else {
                strCallTime = formatter1.format(data.getCallTime());
            }
            cell5.setCellValue(strCallTime);
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(6);
            cell6.setCellValue(data.getPartAmount());
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(7);
            String strOrderTime = "";
            if (data.getOrderTime()==null){
                strOrderTime = "";
            }else {
                strOrderTime = formatter1.format(data.getOrderTime());
            }
            cell7.setCellValue(strOrderTime);
            cell7.setCellStyle(dataStyle);

            Cell cell8 = dataRow.createCell(8);
            cell8.setCellValue(data.getXysj());
            cell8.setCellStyle(dataStyle);

            Cell cell9 = dataRow.createCell(9);
            cell9.setCellValue(data.getZtsj());
            cell9.setCellStyle(dataStyle);

            Cell cell10 = dataRow.createCell(10);
            cell10.setCellValue(data.getZjysj());
            cell10.setCellStyle(dataStyle);

            Cell cell11 = dataRow.createCell(11);
            cell11.setCellValue(data.getJysj());
            cell11.setCellStyle(dataStyle);

            Cell cell12 = dataRow.createCell(12);
            String strCraneFinishedTime = "";
            if (data.getCraneFinishedTime()==null){
                strCraneFinishedTime = "";
            }else {
                strCraneFinishedTime = formatter1.format(data.getCraneFinishedTime());
            }
            cell12.setCellValue(strCraneFinishedTime);
            cell12.setCellStyle(dataStyle);

            Cell cell13 = dataRow.createCell(13);
            cell13.setCellValue(getStatusText(data.getReceiveStatus()));
            cell13.setCellStyle(dataStyle);

            Cell cell14 = dataRow.createCell(14);
            cell14.setCellValue(data.getProjectName());
            cell14.setCellStyle(dataStyle);

            Cell cell15 = dataRow.createCell(15);
            cell15.setCellValue(data.getPartName());
            cell15.setCellStyle(dataStyle);

            Cell cell16 = dataRow.createCell(16);
            cell16.setCellValue(data.getOperation());
            cell16.setCellStyle(dataStyle);

            Cell cell17 = dataRow.createCell(17);
            cell17.setCellValue(data.getTreatReason());
            cell17.setCellStyle(dataStyle);

            Cell cell18 = dataRow.createCell(18);
            String strTreateTime = "";
            if (data.getTreateTime()==null){
                strTreateTime = "";
            }else {
                strTreateTime = formatter1.format(data.getTreateTime());
            }
            cell18.setCellValue(strTreateTime);
            cell18.setCellStyle(dataStyle);


            Cell cell19 = dataRow.createCell(19);
            cell19.setCellValue(data.getTaskDescription());
            cell19.setCellStyle(dataStyle);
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
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/bjTask/"+filename);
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
    //任务状态文字
    public String getStatusText(String status) {
        if (status == null) {
            return "任务状态为空";
        }
        switch (status) {
            case "RECEIVED":
                return "待接收(接单)";
            case "ORDERED":
                return "已接单(接单)";
            case "CANCELED":
                return "已取消";
            case "UNORDERED":
                return "未接单";
            case "CRANEFINISHED":
                return "已完工";
            case "CLOSED":
                return "已关闭";
            case "ABNORMALCLOSED":
                return "异常关闭";
            case "SUSPENDED":
                return "暂停(接单)";
            case "RETURN":
                return "返回";
            default:
                return status;
        }
//        switch (status) {
//            case "LANUCHFINISHED":
//                return "起重已完工";
//            case "CRANEFINISHED":
//                return "发起已完工";
//            case "ALLFINISHED":
//                return "全部完工";
//            default:
//                return status;
//        }
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        bjTask getOne = bjTaskSer.getById(id);
        return R.ok().put("instance", getOne);
    }

//    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody bjTask instance) {

        List<Object> bas = bjTaskSer.listObjs(new QueryWrapper<bjTask>().eq("task_id", instance.getTaskId()));
        if (bas.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (bjTaskSer.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


//    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody bjTask instance)
    {
        if (bjTaskSer.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


//    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<bjTask> wrapper = new QueryWrapper<>();
        wrapper.in("task_id", idList);
        bjTaskSer.remove(wrapper);
        if (bjTaskSer.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
