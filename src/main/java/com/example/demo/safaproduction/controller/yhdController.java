package com.example.demo.safaproduction.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.safaproduction.entity.yhd;
import com.example.demo.safaproduction.model.yhdModel;
import com.example.demo.safaproduction.service.yhdService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/safeproduction/yhd")
public class yhdController extends BaseController {
    @Autowired
    private yhdService yhdSer;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        yhdModel searchModel = JSONObject.parseObject(search,yhdModel.class);

        Page<yhdModel> page = new Page<>(current, size);
        IPage<yhdModel> pageList = yhdSer.queryYhdList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search)  throws IOException {
        yhdModel searchModel = JSONObject.parseObject(search,yhdModel.class);

        List<yhdModel> pageList = yhdSer.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\yhd";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "月度隐患信息表" + formatter.format(dt)+".xlsx";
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
                "隐患ID", "隐患描述", "隐患类型", "发生部位", "隐患点照片1",
                "隐患点照片2" , "隐患点照片3" , "责任部门" , "发生时间", "整改措施",
                "整改照片1" , "整改照片2" , "整改照片3" , "要求整改完成时间" , "整改状态",
                "确认整改完成时间", "实际整改完成时间", "整改结果", "责任部门领导", "整改责任人",
                "发起人" , "隐患类型" , "不符合项"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (yhdModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getYhId());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = dataRow.createCell(1);
            cell1.setCellValue(data.getYhdms());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(2);
            cell2.setCellValue(data.getYhdlx());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(3);
            cell3.setCellValue(data.getFsbw());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(4);
            String strYhzp1="";
            if (data.getYhzp1().equals("")||data.getYhzp1()==null){
                strYhzp1="";
            }else {
                strYhzp1 = data.getYhzp1();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp1);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(4); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(4, 6000);
            // 设置行高
            dataRow.setHeightInPoints(100);
//            cell4.setCellValue(picture);
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(5);
            String strYhzp2="";
            if (data.getYhzp2().equals("")||data.getYhzp2()==null){
                strYhzp2="";
            }else {
                strYhzp2 = data.getYhzp2();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp2);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(5); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(5, 6000);
//            cell5.setCellValue(strYhzp2);
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(6);
            String strYhzp3="";
            if (data.getYhzp3().equals("")||data.getYhzp3()==null){
                strYhzp3="";
            }else {
                strYhzp3= data.getYhzp3();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp3);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(6); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(6, 6000);
//            cell6.setCellValue(strYhzp3);
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(7);
            cell7.setCellValue(data.getZrbm());
            cell7.setCellStyle(dataStyle);

            Cell cell8 = dataRow.createCell(8);
            String strFssj = "";
            if (data.getFssj()==null){
                strFssj = "";
            }else {
                strFssj = formatter1.format(data.getFssj());
            }
            cell8.setCellValue(strFssj);
            cell8.setCellStyle(dataStyle);

            Cell cell9 = dataRow.createCell(9);
            cell9.setCellValue(data.getZgcs());
            cell9.setCellStyle(dataStyle);

            Cell cell10 = dataRow.createCell(10);
            String strZgzp1="";
            if (data.getZgzp1().equals("")||data.getZgzp1()==null){
                strZgzp1="";
            }else {
                strZgzp1= data.getZgzp1();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp1);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(10); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(10, 6000);
//            cell10.setCellValue(strZgzp1);
            cell10.setCellStyle(dataStyle);

            Cell cell11 = dataRow.createCell(11);
            String strZgzp2="";
            if (data.getZgzp2().equals("")||data.getZgzp2()==null){
                strZgzp2="";
            }else {
                strZgzp2= data.getZgzp2();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp2);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(11); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(11, 6000);
//            cell11.setCellValue(strZgzp2);
            cell11.setCellStyle(dataStyle);

            Cell cell12 = dataRow.createCell(12);
            String strZgzp3="";
            if (data.getZgzp3().equals("")||data.getZgzp3()==null){
                strZgzp3="";
            }else {
                strZgzp3= data.getZgzp3();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp3);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(12); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
            }
            // 手动设置列宽
            sheet.setColumnWidth(12, 6000);
//            cell12.setCellValue(strZgzp3);
            cell12.setCellStyle(dataStyle);

            Cell cell13 = dataRow.createCell(13);
            String strZgwcsj = "";
            if (data.getZgwcsj()==null){
                strZgwcsj = "";
            }else {
                strZgwcsj = formatter1.format(data.getZgwcsj());
            }
            cell13.setCellValue(strZgwcsj);
            cell13.setCellStyle(dataStyle);

            Cell cell14 = dataRow.createCell(14);
            cell14.setCellValue(data.getStatus());
            cell14.setCellStyle(dataStyle);

            Cell cell15 = dataRow.createCell(15);
            String strQrsj = "";
            if (data.getQrsj()==null){
                strQrsj = "";
            }else {
                strQrsj = formatter1.format(data.getQrsj());
            }
            cell15.setCellValue(strQrsj);
            cell15.setCellStyle(dataStyle);

            Cell cell16 = dataRow.createCell(16);
            String strSjwcsj = "";
            if (data.getSjwcsj()==null){
                strSjwcsj = "";
            }else {
                strSjwcsj = formatter1.format(data.getSjwcsj());
            }
            cell16.setCellValue(strSjwcsj);
            cell16.setCellStyle(dataStyle);

            Cell cell17 = dataRow.createCell(17);
            cell17.setCellValue(data.getZgjg());
            cell17.setCellStyle(dataStyle);

            Cell cell18 = dataRow.createCell(18);
            cell18.setCellValue(data.getZrld());
            cell18.setCellStyle(dataStyle);

            Cell cell19 = dataRow.createCell(19);
            cell19.setCellValue(data.getZrr());
            cell19.setCellStyle(dataStyle);

            Cell cell20 = dataRow.createCell(20);
            cell20.setCellValue(data.getFqr());
            cell20.setCellStyle(dataStyle);

            Cell cell21 = dataRow.createCell(21);
            cell21.setCellValue(data.getYhfl());
            cell21.setCellStyle(dataStyle);

            Cell cell22 = dataRow.createCell(22);
            cell22.setCellValue(data.getBfhx());
            cell22.setCellStyle(dataStyle);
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
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/yhd/"+filename);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有无照片数据")
    @RequestMapping(value = "/getWZPtoExcel", method = RequestMethod.GET)
    public R getWZPtoExcel(@RequestParam(value = "search") String search)  throws IOException {
        yhdModel searchModel = JSONObject.parseObject(search,yhdModel.class);

        List<yhdModel> pageList = yhdSer.getWZPtoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\yhd";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "月度隐患信息表" + formatter.format(dt)+".xlsx";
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
                "隐患ID", "隐患描述", "隐患类型", "发生部位", "隐患点照片1",
                "隐患点照片2" , "隐患点照片3" , "责任部门" , "发生时间", "整改措施",
                "整改照片1" , "整改照片2" , "整改照片3" , "要求整改完成时间" , "整改状态",
                "确认整改完成时间", "实际整改完成时间", "整改结果", "责任部门领导", "整改责任人",
                "发起人" , "隐患类型" , "不符合项"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (yhdModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getYhId());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = dataRow.createCell(1);
            cell1.setCellValue(data.getYhdms());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(2);
            cell2.setCellValue(data.getYhdlx());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(3);
            cell3.setCellValue(data.getFsbw());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(4);
            String strYhzp1="";
            if (data.getYhzp1().equals("")||data.getYhzp1()==null){
                strYhzp1="";
                cell4.setCellValue(strYhzp1);
            }else {
                strYhzp1 = data.getYhzp1();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp1);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(4); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(4, 6000);
                // 设置行高
                dataRow.setHeightInPoints(100);
            }
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(5);
            String strYhzp2="";
            if (data.getYhzp2().equals("")||data.getYhzp2()==null){
                strYhzp2="";
                cell5.setCellValue(strYhzp2);
            }else {
                strYhzp2 = data.getYhzp2();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp2);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(5); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(5, 6000);
            }
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(6);
            String strYhzp3="";
            if (data.getYhzp3().equals("")||data.getYhzp3()==null){
                strYhzp3="";
                cell6.setCellValue(strYhzp3);
            }else {
                strYhzp3= data.getYhzp3();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strYhzp3);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(6); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(6, 6000);
            }
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(7);
            cell7.setCellValue(data.getZrbm());
            cell7.setCellStyle(dataStyle);

            Cell cell8 = dataRow.createCell(8);
            String strFssj = "";
            if (data.getFssj()==null){
                strFssj = "";
            }else {
                strFssj = formatter1.format(data.getFssj());
            }
            cell8.setCellValue(strFssj);
            cell8.setCellStyle(dataStyle);

            Cell cell9 = dataRow.createCell(9);
            cell9.setCellValue(data.getZgcs());
            cell9.setCellStyle(dataStyle);

            Cell cell10 = dataRow.createCell(10);
            String strZgzp1="";
            if (data.getZgzp1().equals("")||data.getZgzp1()==null){
                strZgzp1="";
                cell10.setCellValue(strZgzp1);
            }else {
                strZgzp1= data.getZgzp1();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp1);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(10); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(10, 6000);
            }
            cell10.setCellStyle(dataStyle);

            Cell cell11 = dataRow.createCell(11);
            String strZgzp2="";
            if (data.getZgzp2().equals("")||data.getZgzp2()==null){
                strZgzp2="";
                cell11.setCellValue(strZgzp2);
            }else {
                strZgzp2= data.getZgzp2();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp2);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(11); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(11, 6000);
            }
            cell11.setCellStyle(dataStyle);

            Cell cell12 = dataRow.createCell(12);
            String strZgzp3="";
            if (data.getZgzp3().equals("")||data.getZgzp3()==null){
                strZgzp3="";
                cell12.setCellValue(strZgzp3);
            }else {
                strZgzp3= data.getZgzp3();
                // 创建绘图对象
                Drawing<?> drawing = sheet.createDrawingPatriarch();
                // 将Base64编码的字符串转换为字节数组
                byte[] imageBytes = Base64.getDecoder().decode(strZgzp3);
                // 将字节数组转换为图片对象
                int pictureIndex = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
                CreationHelper helper = workbook.getCreationHelper();
                ClientAnchor anchor = helper.createClientAnchor();
                anchor.setCol1(12); // 图片所在列（从0开始）
//                anchor.setRow1(dataRow.getRowNum()); // 图片所在行
                anchor.setRow1(rowCount-1); // 图片所在行
                Picture picture = drawing.createPicture(anchor, pictureIndex);
                picture.resize(1,1); // 调整图片大小
                // 手动设置列宽
                sheet.setColumnWidth(12, 6000);
            }
            cell12.setCellStyle(dataStyle);

            Cell cell13 = dataRow.createCell(13);
            String strZgwcsj = "";
            if (data.getZgwcsj()==null){
                strZgwcsj = "";
            }else {
                strZgwcsj = formatter1.format(data.getZgwcsj());
            }
            cell13.setCellValue(strZgwcsj);
            cell13.setCellStyle(dataStyle);

            Cell cell14 = dataRow.createCell(14);
            cell14.setCellValue(data.getStatus());
            cell14.setCellStyle(dataStyle);

            Cell cell15 = dataRow.createCell(15);
            String strQrsj = "";
            if (data.getQrsj()==null){
                strQrsj = "";
            }else {
                strQrsj = formatter1.format(data.getQrsj());
            }
            cell15.setCellValue(strQrsj);
            cell15.setCellStyle(dataStyle);

            Cell cell16 = dataRow.createCell(16);
            String strSjwcsj = "";
            if (data.getSjwcsj()==null){
                strSjwcsj = "";
            }else {
                strSjwcsj = formatter1.format(data.getSjwcsj());
            }
            cell16.setCellValue(strSjwcsj);
            cell16.setCellStyle(dataStyle);

            Cell cell17 = dataRow.createCell(17);
            cell17.setCellValue(data.getZgjg());
            cell17.setCellStyle(dataStyle);

            Cell cell18 = dataRow.createCell(18);
            cell18.setCellValue(data.getZrld());
            cell18.setCellStyle(dataStyle);

            Cell cell19 = dataRow.createCell(19);
            cell19.setCellValue(data.getZrr());
            cell19.setCellStyle(dataStyle);

            Cell cell20 = dataRow.createCell(20);
            cell20.setCellValue(data.getFqr());
            cell20.setCellStyle(dataStyle);

            Cell cell21 = dataRow.createCell(21);
            cell21.setCellValue(data.getYhfl());
            cell21.setCellStyle(dataStyle);

            Cell cell22 = dataRow.createCell(22);
            cell22.setCellValue(data.getBfhx());
            cell22.setCellStyle(dataStyle);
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
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/yhd/"+filename);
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
        yhd getOne = yhdSer.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody yhd instance) {

        List<Object> bas = yhdSer.listObjs(new QueryWrapper<yhd>().eq("yh_id", instance.getYhId()));
        if (bas.size() > 0)
        {
            return R.error("隐患点id已存在 不可重复使用");
        }
        else
        {
            if (yhdSer.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody yhd instance)
    {
        if (yhdSer.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<yhd> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        yhdSer.remove(wrapper);
        if (yhdSer.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
