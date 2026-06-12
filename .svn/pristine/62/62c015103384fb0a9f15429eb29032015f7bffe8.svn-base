package com.example.demo.equipmentmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.equipmentmanage.entity.faultTask;
import com.example.demo.equipmentmanage.model.faultTaskModel;
import com.example.demo.equipmentmanage.service.faultTaskService;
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
@RequestMapping("/equipmentmanage/fault")
public class faultTaskController extends BaseController {
    @Autowired
    private faultTaskService faultTaskService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        faultTaskModel searchModel = JSONObject.parseObject(search,faultTaskModel.class);

        Page<faultTaskModel> page = new Page<>(current, size);
        IPage<faultTaskModel> pageList = faultTaskService.queryfaultTaskList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search",required = false) String search) throws IOException {
        faultTaskModel searchModel = JSONObject.parseObject(search,faultTaskModel.class);

        List<faultTaskModel> pageList = faultTaskService.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\sbgz";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "设备故障信息表" + formatter.format(dt)+".xlsx";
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
                "工作站编号",  "维修结束时间", "设备编号", "设备名称","故障描述" ,
                "故障ID" , "故障上报人" , "故障上报日期", "故障上报人工号","单据状态" ,
                "维修组组长姓名" , "维修组组长工号" , "维修组组长判断能否自主维修" , "评价","维修记录",
                "规划部判断能否自主维修", "故障是否消除", "故障紧急程度（AAA）", "任务暂停/进行中","维修是否结束" ,
                "设备别名" , "维修人员队列" , "设备类别", "临时标志","设备位置" ,
                "设备所属部门" , "报告者评级" , "设备型号" , "技术员","技术员行为" ,
                "故障消除时间", "关机状态" , "关机状态开始时间" , "关机状态持续时间" , "上报者所属部门"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (faultTaskModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            Cell cell0 = dataRow.createCell(0);
            String strWorkstationId = "";
            if (data.getWorkstationId()==null){
                strWorkstationId = "";
            }else {
                strWorkstationId = String.valueOf(data.getWorkstationId());
            }
            cell0.setCellValue(strWorkstationId);
            cell0.setCellStyle(dataStyle);

//            Cell cell1 = dataRow.createCell(1);
//            cell1.setCellValue(data.getWorkstationName());
//            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(1);
            cell2.setCellValue(data.getRepairendtime());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(2);
            cell3.setCellValue(data.getDeviceId());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(3);
            cell4.setCellValue(data.getDeviceName());
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(4);
            cell5.setCellValue(data.getFaultDescription());
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(5);
            cell6.setCellValue(data.getFaultId());
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(6);
            cell7.setCellValue(data.getName());
            cell7.setCellStyle(dataStyle);

            Cell cell8 = dataRow.createCell(7);
            String strReportDate = "";
            if (data.getReportDate()==null){
                strReportDate = "";
            }else {
                strReportDate = formatter1.format(data.getReportDate());
            }
            cell8.setCellValue(strReportDate);
            cell8.setCellStyle(dataStyle);

            Cell cell9 = dataRow.createCell(8);
            cell9.setCellValue(data.getCreatedById());
            cell9.setCellStyle(dataStyle);

            Cell cell10 = dataRow.createCell(9);
            cell10.setCellValue(data.getFormStatus());
            cell10.setCellStyle(dataStyle);

            Cell cell11 = dataRow.createCell(10);
            cell11.setCellValue(data.getMaintenanceTeamLeader());
            cell11.setCellStyle(dataStyle);

            Cell cell12 = dataRow.createCell(11);
            cell12.setCellValue(data.getMaintenanceTeamLeaderId());
            cell12.setCellStyle(dataStyle);

            Cell cell13 = dataRow.createCell(12);
            cell13.setCellValue(data.getSelfMaintenance());
            cell13.setCellStyle(dataStyle);

            Cell cell14 = dataRow.createCell(13);
            cell14.setCellValue(data.getComments());
            cell14.setCellStyle(dataStyle);

            Cell cell15 = dataRow.createCell(14);
            cell15.setCellValue(data.getMaintenanceRecord());
            cell15.setCellStyle(dataStyle);

            Cell cell16 = dataRow.createCell(15);
            cell16.setCellValue(data.getSelfMaintenance2());
            cell16.setCellStyle(dataStyle);

            Cell cell17 = dataRow.createCell(16);
            cell17.setCellValue(data.getFaultDisappearYesOrNo());
            cell17.setCellStyle(dataStyle);

            Cell cell18 = dataRow.createCell(17);
            cell18.setCellValue(data.getFaultUrgency());
            cell18.setCellStyle(dataStyle);

            Cell cell19 = dataRow.createCell(18);
            cell19.setCellValue(data.getTaskSuspendedOrOngoing());
            cell19.setCellStyle(dataStyle);

            Cell cell20 = dataRow.createCell(19);
            cell20.setCellValue(data.getMaintenanceTaskFinish());
            cell20.setCellStyle(dataStyle);

            Cell cell21 = dataRow.createCell(20);
            cell21.setCellValue(data.getDeviceOtherName());
            cell21.setCellStyle(dataStyle);

            Cell cell22 = dataRow.createCell(21);
            cell22.setCellValue(data.getRepairPeopleQueue());
            cell22.setCellStyle(dataStyle);

            Cell cell23 = dataRow.createCell(22);
            cell23.setCellValue(data.getDeviceCategory());
            cell23.setCellStyle(dataStyle);

            Cell cell24 = dataRow.createCell(23);
            cell24.setCellValue(data.getProvisionalFlag());
            cell24.setCellStyle(dataStyle);

            Cell cell25 = dataRow.createCell(24);
            cell25.setCellValue(data.getDeviceLocation());
            cell25.setCellStyle(dataStyle);

            Cell cell26 = dataRow.createCell(25);
            cell26.setCellValue(data.getDeviceDepartment());
            cell26.setCellStyle(dataStyle);

            Cell cell27 = dataRow.createCell(26);
            cell27.setCellValue(data.getReporterRate());
            cell27.setCellStyle(dataStyle);

            Cell cell28 = dataRow.createCell(27);
            cell28.setCellValue(data.getDeviceModelNumber());
            cell28.setCellStyle(dataStyle);

            Cell cell29 = dataRow.createCell(28);
            cell29.setCellValue(data.getTechnician());
            cell29.setCellStyle(dataStyle);

            Cell cell30 = dataRow.createCell(29);
            cell30.setCellValue(data.getTechnicianAction());
            cell30.setCellStyle(dataStyle);

            Cell cell35 = dataRow.createCell(30);
            cell35.setCellValue(data.getFaultDisappearDatetime());
            cell35.setCellStyle(dataStyle);

            Cell cell31 = dataRow.createCell(31);
            cell31.setCellValue(data.getShutdownStatus());
            cell31.setCellStyle(dataStyle);

            Cell cell32 = dataRow.createCell(32);
            cell32.setCellValue(data.getShutdownStatusDatetime());
            cell32.setCellStyle(dataStyle);

            Cell cell33 = dataRow.createCell(33);
            cell33.setCellValue(data.getShutdownStatusDuration());
            cell33.setCellStyle(dataStyle);

            Cell cell34 = dataRow.createCell(34);
            cell34.setCellValue(data.getReporterDepartment());
            cell34.setCellStyle(dataStyle);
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
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/sbgz/"+filename);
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
        faultTask getOne = faultTaskService.getById(id);
        return R.ok().put("instance", getOne);
    }

//    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody faultTask instance) {

        List<Object> bas = faultTaskService.listObjs(new QueryWrapper<faultTask>().eq("fault_id", instance.getFaultId()));
        if (bas.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (faultTaskService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


//    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody faultTask instance)
    {
        if (faultTaskService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


//    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<faultTask> wrapper = new QueryWrapper<>();
        wrapper.in("fault_id", idList);
        faultTaskService.remove(wrapper);
        if (faultTaskService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
