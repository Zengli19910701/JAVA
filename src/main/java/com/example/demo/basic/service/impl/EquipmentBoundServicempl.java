package com.example.demo.basic.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.EquipmentBound;
import com.example.demo.basic.mapper.EquipmentBoundMapper;
import com.example.demo.basic.model.EquipmentBoundModel;
import com.example.demo.basic.service.EquipmentBoundService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@DS("slave1")
@Service
public class EquipmentBoundServicempl extends BaseServiceImpl<EquipmentBoundMapper, EquipmentBound> implements EquipmentBoundService {
    //  设备与人员信息列表
    public IPage<EquipmentBoundModel> queryDeviceAndPersonList(Page<EquipmentBoundModel> page, String search)
    {
        return baseMapper.queryDeviceAndPersonList(page, search);
    }

    public EquipmentBound getNextid()  {
        return baseMapper.getNextid();
    }

    public int insertNew(String maCodice, String diCoddip, String creatBy, Date creatTime)
    { return  baseMapper.insertNew(maCodice,diCoddip,creatBy,creatTime); }

    public List<EquipmentBoundModel> queryMaCodiceAndMaDesmac() {
        return baseMapper.queryMaCodiceAndMaDesmac();
    }

    public List<EquipmentBoundModel> queryDiCoddipAndDiNomina() {
        return baseMapper.queryDiCoddipAndDiNomina();
    }

    public EquipmentBoundModel queryInformationBymaCodice(String maCodice){
        return baseMapper.queryInformationBymaCodice(maCodice);
    }

    public EquipmentBoundModel queryDeviceAndPersonByid(String id){
        return baseMapper.queryDeviceAndPersonByid(id);
    }

    public EquipmentBoundModel queryInformationByDiCoddip(String diCoddip) {
        return baseMapper.queryInformationByDiCoddip(diCoddip);
    }
}
