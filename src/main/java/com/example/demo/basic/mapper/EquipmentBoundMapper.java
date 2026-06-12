package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.EquipmentBound;
import com.example.demo.basic.model.EquipmentBoundModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface EquipmentBoundMapper extends BaseMapper<EquipmentBound> {
    //  设备与人员信息列表
    IPage<EquipmentBoundModel> queryDeviceAndPersonList (Page<EquipmentBoundModel> page, @Param("search") String search);

    List<EquipmentBoundModel> queryMaCodiceAndMaDesmac();

    List<EquipmentBoundModel> queryDiCoddipAndDiNomina();

    EquipmentBoundModel queryInformationBymaCodice(String maCodice);

    EquipmentBoundModel queryInformationByDiCoddip(String diCoddip);

    EquipmentBoundModel queryDeviceAndPersonByid(@Param("id") String id);

    EquipmentBound getNextid();

    int insertNew(@Param("maCodice") String maCodice,@Param("diCoddip") String diCoddip, @Param("creatBy")String creatBy,@Param("creatTime") Date creatTime);
}
