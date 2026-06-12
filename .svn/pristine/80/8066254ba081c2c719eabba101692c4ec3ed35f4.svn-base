package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.FlowInstance;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.technology.entity.*;
import com.example.demo.technology.mapper.TecVersionMapper;
import com.example.demo.technology.model.BOMModel;
import com.example.demo.technology.model.CopyBOMModel;
import com.example.demo.technology.model.CopyTecRouteModel;
import com.example.demo.technology.model.ImpBomModel;
import com.example.demo.technology.service.*;
import io.swagger.models.auth.In;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.formula.functions.T;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TecVersionServiceImpl extends BaseServiceImpl<TecVersionMapper, TecVersion> implements TecVersionService {

    //工艺复制用
    public static List<CopyBOMModel> copyBOMlList = new ArrayList<>();
    public static List<CopyTecRouteModel> copyRouteList = new ArrayList<>();
    public static List<BOM> newBomList = new ArrayList<>();
    public static List<TecRoute> newRouteList = new ArrayList<>();
    public static List<TecMaterialBind> tecMaterialBindList = new ArrayList<>();
    public static List<TecInspectionBind> tecInspectionBindList = new ArrayList<>();

    //工艺导入用
    public static String productId;
    public static List<BOM> impBomList = new ArrayList<>();
    public static List<BasInventory> addInventoryList = new ArrayList<>();


    @Autowired
    TecVersionService tecVersionService;
    @Autowired
    TechnologyService technologyService;
    @Autowired
    BOMService bomService;
    @Autowired
    TecMaterialBindService tecMaterialBindService;
    @Autowired
    TecInspectionBindService tecInspectionBindService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    IFile iFile;
    @Autowired
    BasInventoryService basInventoryService;
    @Autowired
    BasInventoryCategoryService basInventoryCategoryService;

    public boolean versionCopy(String versionId, String newVersionId, String newVersionNo) {

        copyBOMlList.clear();
        copyRouteList.clear();
        newBomList.clear();
        newRouteList.clear();
        tecMaterialBindList.clear();
        tecInspectionBindList.clear();

        TecVersion tecVersion = tecVersionService.getById(versionId);
        String selfMadeId = tecVersion.getInventoryId();

        //添加新的工艺版本
        TecVersion newTecVersion = new TecVersion();
        newTecVersion.setId(newVersionId);
        newTecVersion.setVersionNo(newVersionNo);
        newTecVersion.setInventoryId(selfMadeId);
        newTecVersion.setFlowCode(tecVersion.getFlowCode());
        newTecVersion.setCreateTime(new Date());
        newTecVersion.setCreateUserId(securityUtils.getCurrentUserId());
        newTecVersion.setCreateUserName(securityUtils.getCurrentUser().getRealName());


        List<BOMModel> bomList = bomService.queryBOMTreeList(versionId);
        for (int i = 0; i < bomList.size(); i++) {
            CopyBOMModel copyBOMModel = new CopyBOMModel();
            copyBOMModel.setId(bomList.get(i).getId());
            copyBOMModel.setInventoryId(bomList.get(i).getInventoryId());
            copyBOMModel.setParentId(bomList.get(i).getParentId());
            copyBOMModel.setSequence(bomList.get(i).getSequence());
            copyBOMModel.setHideFlag(bomList.get(i).getHideFlag());
            copyBOMModel.setRemark(bomList.get(i).getRemark());
            copyBOMModel.setNum(bomList.get(i).getNum());
            copyBOMModel.setTecVersionId(bomList.get(i).getTecVersionId());
            copyBOMModel.setIsSelfMade(bomList.get(i).getIsSelfMade());
            copyBOMModel.setNewTecVersionId(newVersionId);
            copyBOMlList.add(copyBOMModel);
        }

        for (CopyBOMModel dou : copyBOMlList) {
            //查询出父节点
            if (dou.getParentId().equals("0")) {
                dou.setNewId(UUID.randomUUID().toString());
                dou.setNewParentId("0");
                copy(dou.getId(), "0", dou.getNewId(), "0");
            }
        }

        //把bom的ID做成list
        List<String> bomIdList = new ArrayList<>();
        for (CopyBOMModel dou : copyBOMlList) {

            //做新的bom 方便直接插入
            BOM bom = new BOM();
            bom.setId(dou.getNewId());
            bom.setInventoryid(dou.getInventoryId());
            bom.setParentid(dou.getNewParentId());
            bom.setErpcode(dou.getSequence());
            bom.setArudm(dou.getHideFlag());
            bom.setArdesart(dou.getRemark());
            bom.setNum(dou.getNum());
            bom.setTecversionid(dou.getNewTecVersionId());
            newBomList.add(bom);

            bomIdList.add(dou.getId());
        }


        //查询出所有的工艺-工序数据
        List<TecRoute> tecRoutes = technologyService.list(new QueryWrapper<TecRoute>().eq("tec_version_id", versionId));
        List<String> tecRouteIdList = new ArrayList<>();
        for (TecRoute tec : tecRoutes) {
            CopyTecRouteModel copyTecRoute = new CopyTecRouteModel();
            copyTecRoute.setId(tec.getId());
            copyTecRoute.setHideFlag(tec.getHideFlag());
            copyTecRoute.setSequence(tec.getSequence());
            copyTecRoute.setInspectionFlag(tec.getInspectionFlag());
            copyTecRoute.setProductionMode(tec.getProductionMode());
            copyTecRoute.setInspectionRequirement(tec.getInspectionRequirement());
            copyTecRoute.setKeyFlag(tec.getKeyFlag());
            copyTecRoute.setProcessId(tec.getProcessId());
            copyTecRoute.setProcessNo(tec.getProcessNo());
            copyTecRoute.setProcessName(tec.getProcessName());
            copyTecRoute.setProcessContent(tec.getProcessContent());
            copyTecRoute.setRatedHour(tec.getRatedHour());
            copyTecRoute.setRemarks(tec.getRemarks());
            //设置新工艺路线ID
            copyTecRoute.setNewId(UUID.randomUUID().toString());
            //设置新的工艺版本ID
            copyTecRoute.setNewVersionId(newVersionId);

            TecRoute tecRoute = new TecRoute();
            tecRoute.setId(copyTecRoute.getNewId());
            tecRoute.setHideFlag(copyTecRoute.getHideFlag());
            tecRoute.setSequence(copyTecRoute.getSequence());
            tecRoute.setInspectionFlag(copyTecRoute.getInspectionFlag());
            tecRoute.setProductionMode(copyTecRoute.getProductionMode());
            tecRoute.setInspectionRequirement(copyTecRoute.getInspectionRequirement());
            tecRoute.setKeyFlag(copyTecRoute.getKeyFlag());
            tecRoute.setProcessId(copyTecRoute.getProcessId());
            tecRoute.setProcessNo(copyTecRoute.getProcessNo());
            tecRoute.setProcessName(copyTecRoute.getProcessName());
            tecRoute.setProcessContent(copyTecRoute.getProcessContent());
            tecRoute.setRatedHour(copyTecRoute.getRatedHour());
            tecRoute.setRemarks(copyTecRoute.getRemarks());
            tecRoute.setTecVersionId(newVersionId);
            newRouteList.add(tecRoute);

            //复制工艺图纸
            iFile.shareFileByFormId("technologyDrawing", tec.getId(), "technologyDrawing", copyTecRoute.getNewId());

            //将工艺路线老ID加入集合
            tecRouteIdList.add(tec.getId());

            //加入新的工艺集合
            copyRouteList.add(copyTecRoute);
        }

        //查询并复制检验标准
        List<TecInspectionBind> tecInspectionBinds = tecInspectionBindService.list(new QueryWrapper<TecInspectionBind>().in("tec_route_id", tecRouteIdList));
        for (TecInspectionBind esp : tecInspectionBinds) {
            for (CopyTecRouteModel dou : copyRouteList) {
                if (dou.getId().equals(esp.getTecRouteId())) {
                    esp.setId(UUID.randomUUID().toString());
                    esp.setTecRouteId(dou.getNewId());
                    tecInspectionBindList.add(esp);
                }
            }
        }

        //查询并做新的材料绑定
        List<TecMaterialBind> tecMaterialBinds = tecMaterialBindService.list(new QueryWrapper<TecMaterialBind>().in("tec_route_id", tecRouteIdList));
        for (TecMaterialBind esp : tecMaterialBinds) {
            for (CopyTecRouteModel cpt : copyRouteList) {
                if (cpt.getId().equals(esp.getTecRouteId())) {
                    esp.setId(UUID.randomUUID().toString());
                    esp.setTecRouteId(cpt.getNewId());
                    tecMaterialBindList.add(esp);
                }
            }
        }

        // 创建流程实例
        FlowInstance flowInstanceByCode = bpmManager.createFlowInstanceByCode(tecVersion.getFlowCode(), newVersionId);

        if (flowInstanceByCode.getId().length() > 0) {
            tecVersionService.save(newTecVersion);

            //复制产品图纸
            iFile.shareFileByFormId("productDrawing", versionId, "productDrawing", newVersionId);

            if (newBomList.size() > 0) {
                bomService.saveBatch(newBomList);
                newBomList.clear();
            }
            if (newRouteList.size() > 0) {
                technologyService.saveBatch(newRouteList);
                newRouteList.clear();
            }
            if (tecMaterialBindList.size() > 0) {
                tecMaterialBindService.saveBatch(tecMaterialBindList);
                tecMaterialBindList.clear();
            }
            if (tecInspectionBindList.size() > 0) {
                tecInspectionBindService.saveBatch(tecInspectionBindList);
                tecInspectionBindList.clear();
            }
            return true;
        } else {
            throw new RuntimeException("工艺复制失败 请刷新后重试！");
        }
    }


    public static void copy(String oldId,
                            String oldParentId,
                            String newId,
                            String newParentId) {

        //如果有儿子  就把 儿子的父ID 都设置成 父亲的新ID
        for (CopyBOMModel dou : copyBOMlList) {
            if (dou.getParentId().equals(oldId)) {
                dou.setNewId(UUID.randomUUID().toString());
                dou.setNewParentId(newId);
                copy(dou.getId(), "", dou.getNewId(), "");
            }
        }
    }

    public List<String> impTec(MultipartFile file, String versionId) throws IOException {
        String versionNo = null;
        //清理缓存
        addInventoryList.clear();
        impBomList.clear();

        List<String> exceptionList = new ArrayList<>();
        Workbook workbook = new HSSFWorkbook(file.getInputStream());
        List<ImpBomModel> impBomModelList = new ArrayList<>();
        List<String> impCodeList = new ArrayList<>();
        List<BasInventory> existInventoryList = new ArrayList<>();
        //第一遍先检查所有数据的数据格式
//        ①查看版本号是否存在
        try {
            try {
                versionNo = workbook.getSheetAt(2).getRow(1).getCell(8, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL).getStringCellValue();
                System.out.println(versionNo);
            } catch (IllegalStateException e) {
                exceptionList.add("总BOM 版本号 格式不正确");
            }
        } catch (NullPointerException e) {
            exceptionList.add("总BOM 版本号 为空");
        }

        for (int i = 3; i < workbook.getNumberOfSheets(); i++) {
            for (int k = 1; ; k++) {
                Row nowRow = workbook.getSheetAt(i).getRow(k);
                try {
                    try {
                        //code
                        Double dbCode = nowRow.getCell(1, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL).getNumericCellValue();
                    } catch (IllegalStateException e) {
                        exceptionList.add("表 " + workbook.getSheetName(i) + " B" + (k + 1) + " 数据格式有误");
                    }
                } catch (NullPointerException e) {
                    break;
                }
                try {
                    //InventoryName
                    nowRow.getCell(2).setCellType(CellType.STRING);
                    nowRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " C" + (k + 1) + " 数据格式有误");
                }
                try {
                    //type
                    nowRow.getCell(3).setCellType(CellType.STRING);
                    nowRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                } catch (IllegalStateException e) {
                    exceptionList.add("第" + (i + 1) + "张表 D" + (k + 1) + " 数据格式有误");
                }
                try {
                    //unit
                    nowRow.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellType(CellType.STRING);
                    nowRow.getCell(4).getStringCellValue();
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " E" + (k + 1) + " 数据格式有误");
                }
                try {
                    //num
                    nowRow.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getNumericCellValue();
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " F" + (k + 1) + " 数据格式有误");
                }
                try {
                    //isSelfMade
                    if (nowRow.getCell(6).getStringCellValue().equals("自制件")) {
//                            impBomModel.setIsSelfMade(1);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("采购件")) {
//                            impBomModel.setIsSelfMade(0);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("外协件")) {
//                            impBomModel.setIsSelfMade(-1);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("虚设品号")) {
//                            impBomModel.setIsSelfMade(-2);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("甲供件")) {
//                            impBomModel.setIsSelfMade(-3);
                    } else {
                        exceptionList.add("表 " + workbook.getSheetName(i) + " G" + (k + 1) + " 数据格式有误");
                    }
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " G" + (k + 1) + " 数据格式有误");
                }
                try {
                    //supplierName
                    if (nowRow.getCell(7) == null) {
                        nowRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                    } else {
                        nowRow.getCell(7).setCellType(CellType.STRING);
                        nowRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                    }
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " H" + (k + 1) + " 数据格式有误");
                }
                try {
                    //childSheetName
                    if (nowRow.getCell(8) == null) {
                        nowRow.getCell(8, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                    } else {
                        nowRow.getCell(8).setCellType(CellType.STRING);
                        nowRow.getCell(8, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                    }
                } catch (IllegalStateException e) {
                    exceptionList.add("表 " + workbook.getSheetName(i) + " I" + (k + 1) + " 数据格式有误");
                }
                //第一遍遍历出impCodeList
                if (!(exceptionList.size() > 0)) {
                    impCodeList.add(new DecimalFormat("#").format(workbook.getSheetAt(i).getRow(k).getCell(1).getNumericCellValue()));
                }
            }
        }
        //如果数据格式正确就进行下一步操作
        if (exceptionList.size() > 0) {
            return exceptionList;
        } else {
//          第二遍 遍历内部编码相同的数据是否一致
            impCodeList = impCodeList.stream().distinct().collect(Collectors.toList());
            existInventoryList = basInventoryService.list(new QueryWrapper<BasInventory>().in("code", impCodeList));
            for (int i = 3; i < workbook.getNumberOfSheets(); i++) {
                for (int k = 1; ; k++) {
                    Integer sheetId = i;
                    Row nowRow = workbook.getSheetAt(i).getRow(k);
//                    try {
                    ImpBomModel impBomModel = new ImpBomModel();
                    impBomModel.setSheetId(sheetId);
                    impBomModel.setSheetName(workbook.getSheetName(i));
                    impBomModel.setRowId(k);
                    try {
                        //code
                        Double dbCode = nowRow.getCell(1, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL).getNumericCellValue();
                        DecimalFormat df = new DecimalFormat("#");
                        impBomModel.setCode((df.format(dbCode)));
                    } catch (NullPointerException e) {
                        break;
                    }
                    try {
                        //InventoryName
                        String inventoryName = nowRow.getCell(2).getStringCellValue();
                        impBomModel.setInventoryName(inventoryName);
                    } catch (NullPointerException e) {

                    }

                    //type
                    String type = nowRow.getCell(3).getStringCellValue();
                    impBomModel.setType(type);
                    //unit
                    String mainUnit = nowRow.getCell(4).getStringCellValue();
                    impBomModel.setMainUnit(mainUnit);
                    //num
                    Double num = workbook.getSheetAt(sheetId).getRow(k).getCell(5).getNumericCellValue();
                    impBomModel.setNum(Float.valueOf(num.toString()));
                    //isSelfMade
                    if (nowRow.getCell(6).getStringCellValue().equals("自制件")) {
                        impBomModel.setIsSelfMade(1);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("采购件")) {
                        impBomModel.setIsSelfMade(0);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("外协件")) {
                        impBomModel.setIsSelfMade(-1);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("虚设品号")) {
                        impBomModel.setIsSelfMade(-2);
                    } else if (nowRow.getCell(6).getStringCellValue().equals("甲供件")) {
                        impBomModel.setIsSelfMade(-3);
                    } else {
                        exceptionList.add("表 " + workbook.getSheetName(sheetId) + " G" + (k + 1) + " 数据格式有误");
                    }
                    //supplierName
                    String supplierName = nowRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                    impBomModel.setSupplierName(supplierName);
                    //childSheetName
                    String childSheetName = nowRow.getCell(8).getStringCellValue();
                    impBomModel.setChildSheetName(childSheetName);
                    boolean checkFlag = false;
                    //检测子表是否存在
                    if (childSheetName.length() > 0) {
                        for (int t = 3; t < workbook.getNumberOfSheets(); t++) {
                            if (childSheetName.equals(workbook.getSheetName(t))) {
                                checkFlag = true;
                            }
                        }
                        if (!checkFlag) {
                            exceptionList.add(impBomModel.getSheetName() + "表第 " + impBomModel.getRowId() + " 行所绑定的子表不存在");

                        }
                    }

                    //和数据库数据比对  并对impBomModel存货ID赋值
                    for (BasInventory csd : existInventoryList) {
                        if (impBomModel.getCode().equals(csd.getCode())) {
                            String s = "";
                            if (!(impBomModel.getInventoryName().replace(" ", "").equals(csd.getInventoryName().replace(" ", "")))) {
                                s = s + "存货名称 ";
                            }
                            if (!(impBomModel.getType().replace(" ", "").equals(csd.getType().replace(" ", "")))) {
                                s = s + "规格型号 ";
                            }
                            try {
                                if (!(impBomModel.getMainUnit().replace(" ", "").equals(csd.getMainUnit().replace(" ", "")))) {
                                    s = s + "单位 ";
                                }
                            } catch (NullPointerException e) {

                            }
                            if (impBomModel.getIsSelfMade() != csd.getIsSelfMade()) {
                                s = s + "属性 ";
                            }
//                            if (csd.getSupplierName() != null) {
//                                if (!(impBomModel.getSupplierName().replace(" ", "").equals(csd.getSupplierName().replace(" ", "")))) {
////                                      //优选供应商更新操作
//                                    csd.setSupplierName(impBomModel.getSupplierName());
//                                    addInventoryList.add(csd);
//                                }
//                            } else if (impBomModel.getSupplierName().length() > 0) {
//                                csd.setSupplierName(impBomModel.getSupplierName());
//                                addInventoryList.add(csd);
//                            }
                            if (s.length() > 0) {
                                exceptionList.add(impBomModel.getSheetName() + "表第" + (impBomModel.getRowId() + 1)
                                        + "行的 " + s + "和数据库内信息不匹配");
                            } else {
                                impBomModel.setInventoryId(csd.getId());
                            }
                        }

                    }
                    for (ImpBomModel csd : impBomModelList) {
                        if (impBomModel.getCode().equals(csd.getCode())) {
                            String s = "";
                            if (!(impBomModel.getInventoryName().replace(" ", "").equals(csd.getInventoryName().replace(" ", "")))) {
                                s = s + "存货名称 ";
                            }
                            if (!(impBomModel.getType().replace(" ", "").equals(csd.getType().replace(" ", "")))) {
                                s = s + "规格型号 ";
                            }
                            if (!(impBomModel.getMainUnit().replace(" ", "").equals(csd.getMainUnit().replace(" ", "")))) {
                                s = s + "单位 ";
                            }
                            if (impBomModel.getIsSelfMade() != csd.getIsSelfMade()) {
                                s = s + "属性 ";
                            }
                            if (!(impBomModel.getSupplierName().replace(" ", "").equals(csd.getSupplierName().replace(" ", "")))) {
                                s = s + "优选供应商 ";
                            }
                            if (s.length() > 0) {
                                exceptionList.add(csd.getSheetName() + "表第" + (csd.getRowId() + 1)
                                        + "行和" + impBomModel.getSheetName() + "表第" + (impBomModel.getRowId() + 1)
                                        + "行的 " + s + "不一致");
                            }
                        }
                    }
                    impBomModelList.add(impBomModel);
                }
            }
            //如果数据全部内容校验成功， 就进行树的制作操作
            if (exceptionList.size() > 0) {
                return exceptionList;
            } else {
                //验证全部通过 补充数据造树
                treeMade(3, existInventoryList, workbook, "0", versionId);

                //检索存货分类是否存在并给存货分类赋值

                List<BasInventoryCategory> basInventoryCategoryList = basInventoryCategoryService.list(new QueryWrapper<>());

                String codeProfix = null;
                for (BasInventory dou : addInventoryList) {
                    if (dou.getCode().substring(0, 3).equals("100")) {
                        codeProfix = dou.getCode().substring(0, 7);
                    } else {
                        codeProfix = dou.getCode().substring(0, 6);
                    }
                    for (BasInventoryCategory csq : basInventoryCategoryList) {
                        if (csq.getSortPath().equals(codeProfix)) {
                            dou.setCategoryId(csq.getId());
                        }
                    }
                    if (dou.getCategoryId() == null) {
                        exceptionList.add("存货编码为 " + dou.getCode() + "的存货 存货分类不存在");
                    }
                }
                if (exceptionList.size() > 0) {
                    return exceptionList;
                } else {
                    System.out.println(addInventoryList);
                    System.out.println(impBomList);

                    FlowInstance flowInstanceByCode = bpmManager.createFlowInstanceByCode("technologyEditApplication", versionId);
                    if (flowInstanceByCode.getId().length() > 0) {
                        TecVersion tecVersion = new TecVersion();
                        tecVersion.setId(versionId);
                        tecVersion.setVersionNo(versionNo);
                        tecVersion.setFlowCode("technologyEditApplication");
                        tecVersion.setInventoryId(productId);
                        tecVersion.setCreateTime(new Date());
                        tecVersion.setCreateUserId(securityUtils.getCurrentUserId());
                        tecVersion.setCreateUserName(securityUtils.getCurrentUser().getRealName());
                        tecVersionService.save(tecVersion);
                        if (addInventoryList.size() > 0) {
                            basInventoryService.saveBatch(addInventoryList);
                            addInventoryList.clear();
                        }
                        bomService.saveBatch(impBomList);
                    }
                    productId = null;
                    impBomList.clear();
                    return exceptionList;
                }
            }
        }
    }

    public static void treeMade(Integer sheetId,
                                List<BasInventory> existInventoryList,
                                Workbook workbook,
                                String parentId,
                                String versionId
    ) {
        DecimalFormat df = new DecimalFormat("#");
        if (sheetId == 3 && impBomList.size() == 0) {
            Row firstRow = workbook.getSheetAt(sheetId).getRow(1);
            //code
            Double dbCode = firstRow.getCell(1, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL).getNumericCellValue();
            String code = df.format(dbCode);
            BOM bom = new BOM();
            for (BasInventory csq : existInventoryList) {
                if (csq.getCode().equals(code)) {
                    String UUID = java.util.UUID.randomUUID().toString();
                    bom.setId(UUID);
//                    先赋值再改值
                    bom.setParentid(parentId);
                    parentId = UUID;
                    bom.setInventoryid(csq.getId());
                    //给产品ID 赋值
                    productId = csq.getId();
                    bom.setTecversionid(versionId);
                    bom.setNum(Float.parseFloat(df.format(workbook.getSheetAt(sheetId).getRow(1).getCell(5).getNumericCellValue())));
                    impBomList.add(bom);
                }
            }
            if (bom.getId() == null) {
                bom.setId(UUID.randomUUID().toString());
                BasInventory inventory = new BasInventory();
                inventory.setId(UUID.randomUUID().toString());
                //给产品赋ID
                productId = inventory.getId();
                bom.setTecversionid(versionId);
                bom.setInventoryid(inventory.getId());
                inventory.setCode(code);
                /**
                 * 临时插入分类
                 */
//                inventory.setCategoryId("1");
                //InventoryName
                String inventoryName = firstRow.getCell(2).getStringCellValue();
                inventory.setInventoryName(inventoryName);

                //type
                String type = firstRow.getCell(3).getStringCellValue();
                inventory.setType(type);
                //unit
                String mainUnit = firstRow.getCell(4).getStringCellValue();
                inventory.setMainUnit(mainUnit);
                //num
                Double num = firstRow.getCell(5).getNumericCellValue();
                bom.setNum(Float.valueOf(df.format(num)));
                //isSelfMade
                if (firstRow.getCell(6).getStringCellValue().equals("自制件")) {
                    inventory.setIsSelfMade(1);
                } else if (firstRow.getCell(6).getStringCellValue().equals("采购件")) {
                    inventory.setIsSelfMade(0);
                } else if (firstRow.getCell(6).getStringCellValue().equals("外协件")) {
                    inventory.setIsSelfMade(-1);
                } else if (firstRow.getCell(6).getStringCellValue().equals("虚设品号")) {
                    inventory.setIsSelfMade(-2);
                }else if (firstRow.getCell(6).getStringCellValue().equals("甲供件")) {
                    inventory.setIsSelfMade(-3);
                }
                //supplierName
                String supplierName = firstRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                inventory.setSupplierName(supplierName);
                //先赋值  再改变parentId的值
                bom.setParentid(parentId);
                parentId = bom.getId();
                addInventoryList.add(inventory);
                impBomList.add(bom);
            }
            treeMade(3, existInventoryList, workbook, parentId, versionId);
        } else {
//            int k = 1;
//            if (sheetId == 3) {
            int k = 2;
//            }
            for (; ; k++) {
                Row nowRow = workbook.getSheetAt(sheetId).getRow(k);
                BOM bom = new BOM();
                //code
                try {
                    Double dbCode = nowRow.getCell(1, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL).getNumericCellValue();
                    String code = df.format(dbCode);
                    //检索如果存在就直接赋值
                    for (BasInventory csq : existInventoryList) {
                        if (csq.getCode().equals(code)) {
                            String UUID = java.util.UUID.randomUUID().toString();
                            bom.setId(UUID);
                            //先赋值 再改值
                            bom.setParentid(parentId);
//                            parentId = UUID;
                            bom.setInventoryid(csq.getId());
                            //bom设置版本ID
                            bom.setTecversionid(versionId);
                            impBomList.add(bom);
                            break;
                        }
                    }
                    if (bom.getId() == null) {
                        bom.setId(UUID.randomUUID().toString());
                        //bom设置版本ID
                        bom.setTecversionid(versionId);
                        BasInventory inventory = new BasInventory();
                        inventory.setId(UUID.randomUUID().toString());
                        bom.setInventoryid(inventory.getId());
                        inventory.setCode(code);
                        //先赋值  再改变parentId的值
                        bom.setParentid(parentId);
//                        parentId = bom.getId();
                        /**
                         * 临时插入分类
                         */
//                        inventory.setCategoryId("1");
                        //InventoryName
                        String inventoryName = nowRow.getCell(2).getStringCellValue();
                        inventory.setInventoryName(inventoryName);

                        //type
                        String type = nowRow.getCell(3).getStringCellValue();
                        inventory.setType(type);
                        //unit
                        String mainUnit = nowRow.getCell(4).getStringCellValue();
                        inventory.setMainUnit(mainUnit);
                        //num
                        //isSelfMade
                        if (nowRow.getCell(6).getStringCellValue().equals("自制件")) {
                            inventory.setIsSelfMade(1);
                        } else if (nowRow.getCell(6).getStringCellValue().equals("采购件")) {
                            inventory.setIsSelfMade(0);
                        } else if (nowRow.getCell(6).getStringCellValue().equals("外协件")) {
                            inventory.setIsSelfMade(-1);
                        } else if (nowRow.getCell(6).getStringCellValue().equals("虚设品号")) {
                            inventory.setIsSelfMade(-2);
                        } else if (nowRow.getCell(6).getStringCellValue().equals("甲供件")) {
                            inventory.setIsSelfMade(-3);
                        }
                        //supplierName
                        String supplierName = nowRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue();
                        inventory.setSupplierName(supplierName);

                        addInventoryList.add(inventory);
                        impBomList.add(bom);
                    }
                    //childSheetName
                    bom.setNum(Float.parseFloat(df.format(workbook.getSheetAt(sheetId).getRow(k).getCell(5).getNumericCellValue())));
                    String childSheetName = nowRow.getCell(8).getStringCellValue();
                    if (childSheetName != null) {
                        for (int t = 4; t < workbook.getNumberOfSheets(); t++) {
                            if (childSheetName.equals(workbook.getSheetName(t))) {
                                treeMade(t, existInventoryList, workbook, bom.getId(), versionId);
                            }
                        }

                    }
                } catch (NullPointerException e) {
                    break;
                }


            }

        }


    }

}