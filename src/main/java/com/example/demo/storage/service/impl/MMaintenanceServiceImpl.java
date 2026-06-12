package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.mapper.MMaintenanceMapper;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.mmModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import com.example.demo.storage.service.MMaintenanceService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MMaintenanceServiceImpl extends BaseServiceImpl<MMaintenanceMapper, storageMaintenance> implements MMaintenanceService {

    @Override
    public List<mmModel> getList(@Param("fsearchModel") mmSerchModel fsearchModel) {
        return baseMapper.getList(fsearchModel);
    }

    @Override
    public int totalList(@Param("fsearchModel") mmSerchModel fsearchModel) {
        return baseMapper.totalList(fsearchModel);
    }

    @Override
    public List<mmModel> selectone(@Param("Id") String Id) {
        return baseMapper.selectone(Id);
    }

    @Override
    public List<Map<String, Object>> getCODESCOM() {
        return baseMapper.getCODESCOM();
    }

    @Override
    public String selecterpcode(@Param("nowno") String nowno) {
        return baseMapper.selecterpcode(nowno);
    }

    @Override
    public String selectmacodice(@Param("nowno") String nowno) {
        return baseMapper.selectmacodice(nowno);
    }

}