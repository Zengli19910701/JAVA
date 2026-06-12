package com.example.demo.record.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.documents4j.api.DocumentType;
import com.documents4j.api.IConverter;
import com.documents4j.job.LocalConverter;
import com.example.demo.record.entity.RecordMain;
import com.example.demo.record.entity.RecordTable;
import com.example.demo.record.model.RecordMainModel;
import com.example.demo.record.model.RecordTableModel;
import com.example.demo.record.service.RecordMainService;
import com.example.demo.record.service.RecordTableService;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xwpf.usermodel.*;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.io.*;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/RecordMain")
public class RecordMainController extends BaseController {
    @Autowired
    private RecordMainService recordMainService;
    @Autowired
    private RecordTableService recordTableService;
    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取记录表信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        RecordMainModel searchModel = JSONObject.parseObject(search,RecordMainModel.class);

        Page<RecordMainModel> page = new Page<>(current, size);
        IPage<RecordMainModel> pageList = recordMainService.queryRecordMainList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("获取信息模板")
    @RequestMapping(value = "/selectModel",method = RequestMethod.GET)
    public R selectModel(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        RecordMainModel searchModel = JSONObject.parseObject(search,RecordMainModel.class);

        Page<RecordMainModel> page = new Page<>(current, size);
        IPage<RecordMainModel> pageList = recordMainService.queryRecordList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("获取记录主子表信息，导出")
    @RequestMapping(value = "/printEvent", method = RequestMethod.GET)
    public R printEvent(@RequestParam(value = "id") String id) {
        RecordMain recordMain = recordMainService.getOne(new QueryWrapper<RecordMain>().eq("id", id));
        List<RecordTable> tableList = recordTableService.list(new QueryWrapper<RecordTable>().eq("billnum", recordMain.getBillnum()).orderByAsc("JLBMCID"));
        String jlbmc= recordMain.getJlbmc();//检验记录表名称
        String zlbh= recordMain.getZlbh();//资料编号
        String ljbh= recordMain.getLjbh();//零件编号
        String gcbh= recordMain.getGcbh();// 工程编号
        String ljth= recordMain.getLjth();//零件图号
        String clph= recordMain.getClph();//材料牌号
        String ljmc= recordMain.getLjmc();//零件名称
        String lph= recordMain.getLph();//炉批号
        String gxh= recordMain.getGxh();//工序号/工序名称
        String bbh= recordMain.getBbh();//版本号
        String zjxh= recordMain.getZjxh();//质检序号
        String zjmc= recordMain.getZjmc();//质检名称
        String zjbh= recordMain.getZjbh();//质检编号
        String zjyxq= recordMain.getZjyxq();//质检有效期
        String zxh= recordMain.getZxh();//专检序号
        String zmc= recordMain.getZmc();//专检名称
        String zbh= recordMain.getZbh();//专检编号
        String zyxq= recordMain.getZyxq();//专检有效期
        String ftmc= recordMain.getFtmc();//附图名称

        String djbh= recordMain.getBillnum();//单据编号
        // 模板文件路径
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\Record\\model.docx";
        // 输出文件路径
        String fileOut = "D:\\nginx-1.22.1\\html\\uploadFiles\\Record\\";
//        Date dt = new Date();
//        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String docxName = jlbmc + djbh +".docx";
        String pdfName = jlbmc + djbh +".pdf";
        try {
            // 读取docx文件
            InputStream fis = new FileInputStream(filePath);
            XWPFDocument document = new XWPFDocument(fis);
            List<XWPFHeader> headerList = document.getHeaderList();
            List<XWPFFooter> footerList = document.getFooterList();
            //新增判断页眉数组大小
            if(headerList.size()>0){
                for (XWPFHeader xwpfHeader: headerList){
                    // 获取页眉中的段落列表
                    List<XWPFParagraph> paragraphList = xwpfHeader.getParagraphs();
                    // 遍历段落列表
                    XWPFParagraph paragraph = paragraphList.get(0);
                    //设置新的文本内容，保留原有的字体和样式
                    paragraph.getRuns().get(0).setText(jlbmc,0);
                    paragraph.removeRun(1);
                    // 获取页眉中的表格
                    List<XWPFTable> tables = xwpfHeader.getTables();
                    if(tables.size()>0){
                        XWPFTable xwpfTable = tables.get(0);
                        xwpfTable.getRow(0).getCell(1).setText(zlbh);
                        xwpfTable.getRow(1).getCell(1).setText(ljbh);
                        xwpfTable.getRow(1).getCell(3).setText(gcbh);
                        xwpfTable.getRow(2).getCell(1).setText(ljth);
                        xwpfTable.getRow(2).getCell(3).setText(clph);
                        xwpfTable.getRow(3).getCell(1).setText(ljmc);
                        xwpfTable.getRow(3).getCell(3).setText(lph);
                        xwpfTable.getRow(4).getCell(1).setText(gxh);
                        xwpfTable.getRow(4).getCell(3).setText(bbh);
                    }
                }
            }
            // 获取文档中第一个表格
            XWPFTable table = document.getTables().get(0); // 假设第一个表格是你要操作的表格
            // 第一个表格表头设置
            table.getRow(2).getCell(0).setText(zjxh);
            table.getRow(2).getCell(1).setText(zjmc);
            table.getRow(2).getCell(2).setText(zjbh);
            table.getRow(2).getCell(3).setText(zjyxq);
            table.getRow(2).getCell(4).setText(zxh);
            table.getRow(2).getCell(5).setText(zmc);
            table.getRow(2).getCell(6).setText(zbh);
            table.getRow(2).getCell(7).setText(zyxq);
            table.getRow(table.getNumberOfRows()-1).getCell(0).setText(ftmc);

            // 第一个表格内容设置
            List<RecordTable> sizeList = recordTableService.list(new QueryWrapper<RecordTable>()
                    .eq("billnum", recordMain.getBillnum())
                    .orderByDesc("JLBMCID"));
            int size = Integer.parseInt(sizeList.get(0).getJlbmcid().substring(0, 3));
            int a = 1;//序号
            String h1 = "000",xh="";
            for (int i = 0; i < size; i++) {
                //主节点id
                xh=h1.substring(0,h1.length()-Integer.toString(i+1).length()) + Integer.toString(i+1);
                //主节点
                RecordTable node = recordTableService.getOne(new QueryWrapper<RecordTable>()
                        .eq("billnum", recordMain.getBillnum())
                        .eq("JLBMCID",xh)
                        .orderByAsc("JLBMCID"));
                //添加主节点
                //复制行的样式
                CTRow ctrow = CTRow.Factory.parse(table.getRow(5).getCtRow().newInputStream());//重点行
                XWPFTableRow newRow = new XWPFTableRow(ctrow, table);
                //设置行的值
                newRow.getCell(0).setText(String.valueOf(a));
//                newRow.getCell(1).setText(node.getName());
                // 设置单元格字体加粗
                XWPFRun run = newRow.getCell(1).getParagraphs().get(0).createRun(); // 创建单元格中的新文本段落
                run.setText(node.getName()); // 设置文本内容
                run.setBold(true); // 设置文本加粗
                newRow.getCell(2).setText(node.getZjrecord());
                newRow.getCell(3).setText(node.getRkljxh());
                newRow.getCell(4).setText(node.getRkrecord());
                newRow.getCell(5).setText(node.getZljxh());
                newRow.getCell(6).setText(node.getZrecord());
                newRow.getCell(7).setText(node.getZconclusion());
                newRow.getCell(8).setText(node.getZqz());
                newRow.getCell(9).setText(node.getBz());
                table.addRow(newRow, table.getNumberOfRows()-3);
                a++;
                //--------------第一层-头
                List<RecordTable> childrenL1 = recordTableService.list(new QueryWrapper<RecordTable>()
                        .eq("billnum", recordMain.getBillnum())
                        .eq("PARENT_ID",xh)
                        .orderByAsc("JLBMCID"));
                for (int L1=0;L1<childrenL1.size();L1++){
                    List<RecordTable> childrenL2 = recordTableService.list(new QueryWrapper<RecordTable>()
                            .eq("billnum", recordMain.getBillnum())
                            .eq("PARENT_ID",childrenL1.get(L1).getJlbmcid())
                            .orderByAsc("JLBMCID"));
                    if (childrenL2.size()>0){
                //--------------第二层-头
                        for (int L2=0;L2<childrenL2.size();L2++) {
                            List<RecordTable> childrenL3 = recordTableService.list(new QueryWrapper<RecordTable>()
                                    .eq("billnum", recordMain.getBillnum())
                                    .eq("PARENT_ID", childrenL2.get(L2).getJlbmcid())
                                    .orderByAsc("JLBMCID"));
                            if (childrenL3.size() > 0) {
                //--------------第三层-头
                                for (int L3=0;L3<childrenL3.size();L3++) {
                                    //复制行的样式
                                    CTRow ctrowL3 = CTRow.Factory.parse(table.getRow(7).getCtRow().newInputStream());//重点行
                                    XWPFTableRow newRowL3 = new XWPFTableRow(ctrowL3, table);
                                    //设置行的值
                                    newRowL3.getCell(0).setText(String.valueOf(a));
                                    newRowL3.getCell(1).setText(childrenL1.get(L1).getName());
                                    newRowL3.getCell(2).setText(childrenL2.get(L2).getName());
                                    newRowL3.getCell(3).setText(childrenL3.get(L3).getName());
                                    newRowL3.getCell(4).setText(childrenL3.get(L3).getZjrecord());
                                    newRowL3.getCell(5).setText(childrenL3.get(L3).getRkljxh());
                                    newRowL3.getCell(6).setText(childrenL3.get(L3).getRkrecord());
                                    newRowL3.getCell(7).setText(childrenL3.get(L3).getZljxh());
                                    newRowL3.getCell(8).setText(childrenL3.get(L3).getZrecord());
                                    newRowL3.getCell(9).setText(childrenL3.get(L3).getZconclusion());
                                    newRowL3.getCell(10).setText(childrenL3.get(L3).getZqz());
                                    newRowL3.getCell(11).setText(childrenL3.get(L3).getBz());
                                    table.addRow(newRowL3, table.getNumberOfRows() - 3);
                                    a++;
                                    //第二层节点合并
                                    if ((L2+1)==childrenL2.size()&&L2!=0){
                                        //计算第三层所有子节点数量
                                        List<RecordTable> L3list = recordTableService.list(new QueryWrapper<RecordTable>()
                                                .eq("billnum", recordMain.getBillnum())
                                                .likeRight("PARENT_ID",childrenL1.get(L1).getJlbmcid())
                                                .and(l -> l.eq("length(PARENT_ID)", 9))
                                        );
                                        mergeRowCell(table,table.getNumberOfRows() -4-(L3list.size()-1),table.getNumberOfRows() - 4,1);
                                    }
                                    //第三层节点合并
                                    if ((L3+1)==childrenL3.size()&&L3!=0){
                                        mergeRowCell(table,table.getNumberOfRows() -4-L3,table.getNumberOfRows() - 4,2);
                                    }
                                }
                //--------------第三层-尾
                            } else {
                                //复制行的样式
                                CTRow ctrowL2 = CTRow.Factory.parse(table.getRow(6).getCtRow().newInputStream());//重点行
                                XWPFTableRow newRowL2 = new XWPFTableRow(ctrowL2, table);
                                //设置行的值
                                newRowL2.getCell(0).setText(String.valueOf(a));
                                newRowL2.getCell(1).setText(childrenL1.get(L1).getName());
                                newRowL2.getCell(2).setText(childrenL2.get(L2).getName());
                                newRowL2.getCell(3).setText(childrenL2.get(L2).getZjrecord());
                                newRowL2.getCell(4).setText(childrenL2.get(L2).getRkljxh());
                                newRowL2.getCell(5).setText(childrenL2.get(L2).getRkrecord());
                                newRowL2.getCell(6).setText(childrenL2.get(L2).getZljxh());
                                newRowL2.getCell(7).setText(childrenL2.get(L2).getZrecord());
                                newRowL2.getCell(8).setText(childrenL2.get(L2).getZconclusion());
                                newRowL2.getCell(9).setText(childrenL2.get(L2).getZqz());
                                newRowL2.getCell(10).setText(childrenL2.get(L2).getBz());
                                table.addRow(newRowL2, table.getNumberOfRows()-3);
                                a++;
                                //第二层节点合并
                                if ((L2+1)==childrenL2.size()&&L2!=0){
                                    mergeRowCell(table,table.getNumberOfRows() -4-L2,table.getNumberOfRows() - 4,1);
                                }
                            }
                        }
                //--------------第二层-尾
                    }else {
                        //复制行的样式
                        CTRow ctrowL1 = CTRow.Factory.parse(table.getRow(5).getCtRow().newInputStream());//重点行
                        XWPFTableRow newRowL1 = new XWPFTableRow(ctrowL1, table);
                        //设置行的值
                        newRowL1.getCell(0).setText(String.valueOf(a));
                        newRowL1.getCell(1).setText(childrenL1.get(L1).getName());
                        newRowL1.getCell(2).setText(childrenL1.get(L1).getZjrecord());
                        newRowL1.getCell(3).setText(childrenL1.get(L1).getRkljxh());
                        newRowL1.getCell(4).setText(childrenL1.get(L1).getRkrecord());
                        newRowL1.getCell(5).setText(childrenL1.get(L1).getZljxh());
                        newRowL1.getCell(6).setText(childrenL1.get(L1).getZrecord());
                        newRowL1.getCell(7).setText(childrenL1.get(L1).getZconclusion());
                        newRowL1.getCell(8).setText(childrenL1.get(L1).getZqz());
                        newRowL1.getCell(9).setText(childrenL1.get(L1).getBz());
                        table.addRow(newRowL1, table.getNumberOfRows()-3);
                        a++;
                    }
                }
                //--------------第一层-尾
            }
            table.removeRow(5);
            table.removeRow(5);
            table.removeRow(5);
//            mergeRowCell(table,10,11,1);
            //解决addRow新增的行无法进行合并
            commitTableRows(table);

            // 关闭文件流
            fis.close();

            //2.-------------保存修改后的文档
            FileOutputStream fos = new FileOutputStream(fileOut+docxName);
            document.write(fos);
            fos.close();

            //3.-------------实现word文件转成pdf文件方法
            // 输入docx文件路径
            String inputWord = fileOut+docxName;
            System.out.println(inputWord+"文档处理完成并保存成功！");
            InputStream docxInputStream = new FileInputStream(inputWord);
            // 输出pdf文件路径
            String outputFile = fileOut+pdfName;
            OutputStream outputStream = new FileOutputStream(outputFile);
            IConverter converter = LocalConverter.builder().build();
            if (inputWord.split("\\.")[1].equals("doc")) {
                converter.convert(docxInputStream).as(DocumentType.DOC).to(outputStream).as(DocumentType.PDF).execute();
            } else {
                converter.convert(docxInputStream).as(DocumentType.DOCX).to(outputStream).as(DocumentType.PDF).execute();
            }
            System.out.println(outputFile+"文档处理完成并保存成功！");
            outputStream.close();
            docxInputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }catch (XmlException e) {
            e.printStackTrace();
        }
        return R.ok().put("resultMap", "http://47.98.242.158/uploadFiles/Record/"+pdfName);
//        return R.ok().put("resultMap", "D://nginx-1.22.1//html//uploadFiles//Record//"+pdfName);
    }
    /**
     * 合并单元格,行合并
     *
     * @param table         表格对象
     * @param beginRowIndex 开始行索引
     * @param endRowIndex   结束行索引
     * @param colIndex      合并列索引
     */
    public static void mergeRowCell(XWPFTable table, int beginRowIndex, int endRowIndex, int colIndex) {
        if (beginRowIndex == endRowIndex || beginRowIndex > endRowIndex) {
            return;
        }
        //合并行单元格的第一个单元格
        CTVMerge startMerge = CTVMerge.Factory.newInstance();
        startMerge.setVal(STMerge.RESTART);
        //合并行单元格的第一个单元格之后的单元格
        CTVMerge endMerge = CTVMerge.Factory.newInstance();
        endMerge.setVal(STMerge.CONTINUE);
        table.getRow(beginRowIndex).getCell(colIndex).getCTTc().getTcPr().setVMerge(startMerge);
        for (int i = beginRowIndex + 1; i <= endRowIndex; i++) {
            table.getRow(i).getCell(colIndex).getCTTc().getTcPr().setVMerge(endMerge);
        }
    }
    //解决addRow新增的行是无法进行合并的，即使合并的单元格中包含也会被忽略掉。
    static void commitTableRows(XWPFTable table) {
        int rowNr = 0;
        for (XWPFTableRow tableRow : table.getRows()) {
            table.getCTTbl().setTrArray(rowNr++, tableRow.getCtRow());
        }
    }

    //    @AceAuth("获取记录主子表信息列表并分页")
    @RequestMapping(value = "/getRecord", method = RequestMethod.GET)
    public R getRecord(@RequestParam(value = "id") String id) {
        RecordMain recordMain = recordMainService.getOne(new QueryWrapper<RecordMain>().eq("id", id));
        List<RecordTable> tableList = recordTableService.list(new QueryWrapper<RecordTable>().eq("billnum", recordMain.getBillnum()).orderByAsc("JLBMCID"));
        // 创建一个Map对象，存放recordMain和tableList
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("recordMain", recordMain);
        resultMap.put("tableList", tableList);
        return R.ok().put("resultMap", resultMap);
    }

    //    @AceAuth("新增主表信息")
    @RequestMapping(value = "/setMain", method = RequestMethod.POST)
    public R setMain(@RequestBody RecordMain instance) {
        List<Object> listObjs = recordMainService.listObjs(new QueryWrapper<RecordMain>().eq("BILLNUM", instance.getBillnum()));
        if (listObjs.size() > 0) {
            return R.error("单据编号已存在 不可重复使用");
        } else {
            //主表
            RecordMain main = new RecordMain();
            main.setBillnum(instance.getBillnum());
            main.setCreatetime(new Date());
            main.setCreateid(securityUtils.getCurrentUser().getUserName());
            main.setCreateor(securityUtils.getCurrentUser().getRealName());
            main.setJlbmc(instance.getJlbmc());
            main.setZlbh(instance.getZlbh());
            main.setLjbh(instance.getLjbh());
            main.setGcbh(instance.getGcbh());
            main.setLjth(instance.getLjth());
            main.setClph(instance.getClph());
            main.setLjmc(instance.getLjmc());
            main.setLph(instance.getLph());
            main.setGxh(instance.getGxh());
            main.setBbh(instance.getBbh());
            main.setZjxh(instance.getZjxh());
            main.setZjmc(instance.getZjmc());
            main.setZjbh(instance.getZjbh());
            main.setZjyxq(instance.getZjyxq());
            main.setZxh(instance.getZxh());
            main.setZmc(instance.getZmc());
            main.setZbh(instance.getZbh());
            main.setZyxq(instance.getZyxq());
            main.setFtmc(instance.getFtmc());
            if (recordMainService.save(main)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("新增表格信息")
    @RequestMapping(value = "/setTable", method = RequestMethod.POST)
    public R setTable(@RequestBody JSONObject jsonObject) {
        String billnum = jsonObject.getString("billnum");
        JSONArray jsonArray = jsonObject.getJSONArray("tableList");
        for (int i = 0; i < jsonArray.size(); i++){
            JSONObject dou = jsonArray.getJSONObject(i);
            RecordTable instance = new RecordTable();
            instance.setBillnum(billnum);
            instance.setParentId(dou.getString("parentId"));
            instance.setJlbmcid(dou.getString("jlbmcid"));
            instance.setName(dou.getString("name"));
            instance.setZjrecord(dou.getString("zjrecord"));
            instance.setRkljxh(dou.getString("rkljxh"));
            instance.setRkrecord(dou.getString("rkrecord"));
            instance.setZljxh(dou.getString("zljxh"));
            instance.setZrecord(dou.getString("zrecord"));
            instance.setZconclusion(dou.getString("zconclusion"));
            instance.setZqz(dou.getString("zqz"));
            instance.setBz(dou.getString("bz"));
            List<Object> listObjs = recordTableService.listObjs(new QueryWrapper<RecordTable>().eq("JLBMCID", instance.getJlbmcid()).eq("BILLNUM", instance.getBillnum()));
            if (listObjs.size() > 0) {
                return R.error("id已存在 不可重复使用");
            } else {
                //子表 表格
                RecordTable table = new RecordTable();
//            table.setId(instance.getId());
                table.setBillnum(instance.getBillnum());
                table.setParentId(instance.getParentId());
                table.setJlbmcid(instance.getJlbmcid());
                table.setName(instance.getName());
                table.setZjrecord(instance.getZjrecord());
                table.setRkljxh(instance.getRkljxh());
                table.setRkrecord(instance.getRkrecord());
                table.setZljxh(instance.getZljxh());
                table.setZrecord(instance.getZrecord());
                table.setZconclusion(instance.getZconclusion());
                table.setZqz(instance.getZqz());
                table.setBz(instance.getBz());
                if (!recordTableService.save(table)) {
                    return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                }
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }

    //    @AceAuth("修改主表信息")
    @RequestMapping(value = "/updateMain", method = RequestMethod.PUT)
    public R updateMain(@RequestBody RecordMainModel instance) {
        List<Object> listObjs = recordMainService.listObjs(new QueryWrapper<RecordMain>().eq("id", instance.getId()));
        if (listObjs.size() > 0) {
            //主表
            RecordMain main = new RecordMain();
            main.setId(instance.getId());
            main.setBillnum(instance.getBillnum());
            main.setCreatetime(new Date());
            main.setCreateid(securityUtils.getCurrentUser().getUserName());
            main.setCreateor(securityUtils.getCurrentUser().getRealName());
            main.setJlbmc(instance.getJlbmc());
            main.setZlbh(instance.getZlbh());
            main.setLjbh(instance.getLjbh());
            main.setGcbh(instance.getGcbh());
            main.setLjth(instance.getLjth());
            main.setClph(instance.getClph());
            main.setLjmc(instance.getLjmc());
            main.setLph(instance.getLph());
            main.setGxh(instance.getGxh());
            main.setBbh(instance.getBbh());
            main.setZjxh(instance.getZjxh());
            main.setZjmc(instance.getZjmc());
            main.setZjbh(instance.getZjbh());
            main.setZjyxq(instance.getZjyxq());
            main.setZxh(instance.getZxh());
            main.setZmc(instance.getZmc());
            main.setZbh(instance.getZbh());
            main.setZyxq(instance.getZyxq());
            main.setFtmc(instance.getFtmc());
            if (recordMainService.updateById(main)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        } else {
            return R.error("id不存在 数据异常");
        }
    }
    //    @AceAuth("修改表格信息")
    @RequestMapping(value = "/updateTable", method = RequestMethod.PUT)
    public R updateMain(@RequestBody JSONObject jsonObject) {
        String billnum = jsonObject.getString("billnum");
        JSONArray jsonArray = jsonObject.getJSONArray("tableList");
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject dou = jsonArray.getJSONObject(i);
            RecordTable instance = new RecordTable();
            instance.setId(dou.getString("id"));
            instance.setBillnum(billnum);
            instance.setParentId(dou.getString("parentId"));
            instance.setJlbmcid(dou.getString("jlbmcid"));
            instance.setName(dou.getString("name"));
            instance.setZjrecord(dou.getString("zjrecord"));
            instance.setRkljxh(dou.getString("rkljxh"));
            instance.setRkrecord(dou.getString("rkrecord"));
            instance.setZljxh(dou.getString("zljxh"));
            instance.setZrecord(dou.getString("zrecord"));
            instance.setZconclusion(dou.getString("zconclusion"));
            instance.setZqz(dou.getString("zqz"));
            instance.setBz(dou.getString("bz"));
            List<Object> listObjs = recordTableService.listObjs(new QueryWrapper<RecordTable>().eq("JLBMCID", instance.getJlbmcid()).eq("BILLNUM", instance.getBillnum()));
            if (listObjs.size() > 0) {
                //子表 表格
                RecordTable table = new RecordTable();
                table.setId(instance.getId());
                table.setBillnum(instance.getBillnum());
                table.setParentId(instance.getParentId());
                table.setJlbmcid(instance.getJlbmcid());
                table.setName(instance.getName());
                table.setZjrecord(instance.getZjrecord());
                table.setRkljxh(instance.getRkljxh());
                table.setRkrecord(instance.getRkrecord());
                table.setZljxh(instance.getZljxh());
                table.setZrecord(instance.getZrecord());
                table.setZconclusion(instance.getZconclusion());
                table.setZqz(instance.getZqz());
                table.setBz(instance.getBz());
                if (!recordTableService.updateById(table)) {
                    return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                }
            } else {
                return R.error("id不存在 数据异常");
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }

    //@AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<RecordMain> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        List<RecordMain> listObjs = recordMainService.list(new QueryWrapper<RecordMain>().in("id", idList));
        for (int i=0; i<listObjs.size();i++){
            String billnum=listObjs.get(i).getBillnum();
            QueryWrapper<RecordTable> wrapperTable = new QueryWrapper<>();
            wrapperTable.eq("BILLNUM", billnum);
            recordTableService.remove(wrapperTable);
        }
        recordMainService.remove(wrapper);
        if (recordMainService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}
