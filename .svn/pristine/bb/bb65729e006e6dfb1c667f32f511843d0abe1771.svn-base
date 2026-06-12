package com.example.demo.basic.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.EquipmentBound;
import com.example.demo.basic.model.EquipmentBoundModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Transactional
public interface EquipmentBoundService extends IBaseService<EquipmentBound> {
    //  设备与人员信息列表
    IPage<EquipmentBoundModel> queryDeviceAndPersonList(Page<EquipmentBoundModel> page, String search);

    // 列出设备名称、编号 用于前端下拉框
    List<EquipmentBoundModel> queryMaCodiceAndMaDesmac();

    // 列出人员 用于前端下拉框
    List<EquipmentBoundModel> queryDiCoddipAndDiNomina();

    EquipmentBoundModel queryInformationBymaCodice(String maCodice);

    EquipmentBoundModel queryInformationByDiCoddip(String diCoddip);

    EquipmentBound getNextid();

    EquipmentBoundModel queryDeviceAndPersonByid(String id);

    int insertNew(@Param("maCodice") String maCodice,@Param("diCoddip") String diCoddip, @Param("creatBy")String creatBy,@Param("creatTime") Date creatTime);

}
