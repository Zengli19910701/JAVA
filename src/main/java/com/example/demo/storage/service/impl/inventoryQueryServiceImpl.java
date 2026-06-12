package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.inventoryQueryMapper;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.inventoryQueryService;
import org.apache.ibatis.annotations.Param;
import org.bouncycastle.pqc.crypto.newhope.NHOtherInfoGenerator;
import org.springframework.stereotype.Service;

import javax.swing.plaf.PanelUI;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class inventoryQueryServiceImpl extends BaseServiceImpl<inventoryQueryMapper, materialIn> implements inventoryQueryService {

    @Override
    public List<materialOutModel> getTList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.getTList(fsearchModel);
    }

    @Override
    public int totalTList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.totalTList(fsearchModel);
    }

    @Override
    public List<materialOutPreModel> getdetailList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.getdetailList(fsearchModel);
    }

    @Override
    public int totaldetailList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.totaldetailList(fsearchModel);
    }

    @Override
    public List<Map<String, Object>> getDepart() {
        return baseMapper.getDepart();
    }

    @Override
    public List<Map<String, Object>> selectFSUsern() {
        return baseMapper.selectFSUsern();
    }

    @Override
    public String getnow() {
        return baseMapper.getnow();
    }

    @Override
    public Map<String, Object> getwsid(@Param("wllb") String wllb, @Param("department") String department,
                                       @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                                       @Param("erpCode") String erpCode) {
        return baseMapper.getwsid(wllb, department, psName, COCODICE, erpCode);
    }

    @Override
    public int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                               @Param("wllb") String wllb, @Param("department") String department,
                               @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                               @Param("erpCode") String erpCode) {
        return baseMapper.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
    }

    @Override
    public int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                                @Param("wllb") String wllb, @Param("department") String department,
                                @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                                @Param("erpCode") String erpCode) {
        return baseMapper.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode);
    }

    @Override
    public int upSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                             @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                             @Param("wllb") String wllb) {
        return baseMapper.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
    }

    @Override
    public int upSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                              @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                              @Param("wllb") String wllb) {
        return baseMapper.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
    }

    @Override
    public int uppreSTOCKINFO(@Param("wsId") String wsId, @Param("userId") String userId,
                              @Param("nowdate") String nowdate) {
        return baseMapper.uppreSTOCKINFO(wsId, userId, nowdate);
    }

    @Override
    public IPage<RecoverinfoModel> gethslist(Page<RecoverinfoModel> page, @Param("fsearchModel") hsSerchModel fsearchModel) {
        return baseMapper.gethslist(page, fsearchModel);
    }


}