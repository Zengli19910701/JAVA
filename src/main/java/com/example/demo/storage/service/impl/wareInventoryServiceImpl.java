package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.wareInventoryMapper;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.service.wareInventoryService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import javax.print.DocFlavor;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class wareInventoryServiceImpl extends BaseServiceImpl<wareInventoryMapper, materialIn> implements wareInventoryService {

    @Override
    public List<materialOutModel> getTList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.getTList(fsearchModel);
    }

    @Override
    public int totalTList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.totalTList(fsearchModel);
    }

    @Override
    public String selectDepartNo1(@Param("userId") String userId) {
        return baseMapper.selectDepartNo1(userId);
    }

    @Override
    public String selectDepartNo(@Param("PARENTID") String PARENTID) {
        return baseMapper.selectDepartNo(PARENTID);
    }

    @Override
    public List<Map<String, Object>> selectpsName(@Param("department") String department, @Param("wllb") String wllb) {
        return baseMapper.selectpsName(department, wllb);
    }

    @Override
    public List<Map<String, Object>> selectpsName2(@Param("department") String department, @Param("wllb") String wllb, @Param("selps") String selps) {
        return baseMapper.selectpsName2(department, wllb, selps);
    }

    @Override
    public int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                            @Param("qty") String qty, @Param("userId") String userId,
                            @Param("wllb") String wllb, @Param("psName") String psName,
                            @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                            @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                            @Param("OLCodice") String OLCodice, @Param("OrderWms") String OrderWms) {
        return baseMapper.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
    }

    @Override
    public int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                               @Param("KCID") String KCID) {
        return baseMapper.upLOSTOCKTOTALS(qty, nowdate, KCID);
    }

    @Override
    public int insSTOCKINFO2(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                             @Param("qty") String qty, @Param("userId") String userId,
                             @Param("wllb") String wllb, @Param("psName") String psName,
                             @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                             @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                             @Param("OLCodice") String OLCodice, @Param("OrderWms") String OrderWms) {
        return baseMapper.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OrderWms);
    }

    @Override
    public int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                                @Param("KCID") String KCID) {
        return baseMapper.upLOSTOCKTOTALS2(qty, nowdate, KCID);
    }


}