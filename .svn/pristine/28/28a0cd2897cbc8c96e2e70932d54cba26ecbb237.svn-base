package com.example.demo.storage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.materialOutMapper;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.service.materialOutService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class materialOutServiceImpl extends BaseServiceImpl<materialOutMapper, materialIn> implements materialOutService {

    @Override
    public List<materialOutModel> getList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.getList(fsearchModel);
    }

    @Override
    //@DS("slave_3")
    public int totalList(@Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.totalList(fsearchModel);
    }

    @Override
    public List<materialOutPreModel> getPreList(@Param("userId") String userId, @Param("department") String department) {
        return baseMapper.getPreList(userId, department);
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
    public List<Map<String, Object>> selectpsNote(@Param("wllb") String wllb, @Param("department") String department) {
        return baseMapper.selectpsNote(wllb, department);
    }

    @Override
    public Map<String, Object> selectFSUsern(@Param("usercard") String usercard) {
        return baseMapper.selectFSUsern(usercard);
    }

    @Override
    public List<Map<String, Object>> andonuser() {
        return baseMapper.andonuser();
    }

    @Override
    public String getnow() {
        return baseMapper.getnow();
    }

    @Override
    public int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                            @Param("qty") String qty, @Param("userId") String userId,
                            @Param("wllb") String wllb, @Param("psName") String psName,
                            @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                            @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                            @Param("OLCodice") String OLCodice) {
        return baseMapper.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice);
    }

    @Override
    public int counta(@Param("wllb") String wllb, @Param("department") String department,
                      @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                      @Param("erpCode") String erpCode, @Param("qty") String qty,
                      @Param("OLCodice") String OLCodice) {
        return baseMapper.counta(wllb, department, psName, COCODICE, erpCode, qty, OLCodice);
    }

    @Override
    public int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                               @Param("wllb") String wllb, @Param("department") String department,
                               @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                               @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice) {
        return baseMapper.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
    }

    @Override
    public int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                                @Param("wllb") String wllb, @Param("department") String department,
                                @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                                @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice) {
        return baseMapper.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
    }

    @Override
    public int countb(@Param("ARCODICE") String ARCODICE, @Param("department") String department,
                      @Param("wllb") String wllb, @Param("qty") String qty) {
        return baseMapper.countb(ARCODICE, department, wllb, qty);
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
    public int uppreSTOCKINFO(@Param("wsId") String wsId, @Param("OrderWms") String OrderWms, @Param("TOOL") String TOOL,
                              @Param("FSUSER") String FSUSER, @Param("OUTSTATUS") String OUTSTATUS,
                              @Param("TOPOSITION") String TOPOSITION) {
        return baseMapper.uppreSTOCKINFO(wsId, OrderWms, TOOL, FSUSER, OUTSTATUS, TOPOSITION);
    }

    @Override
    public String getnow2() {
        return baseMapper.getnow2();
    }

    @Override
    public String selectOrderWms(@Param("nowno") String nowno) {
        return baseMapper.selectOrderWms(nowno);
    }

    @Override
    public int acount(@Param("reciveman") String reciveman) {
        return baseMapper.acount(reciveman);
    }

    @Override
    public int acount2(@Param("reciveman") String reciveman) {
        return baseMapper.acount2(reciveman);
    }

    @Override
    public int upAndonCheck(@Param("nowdate") String nowdate, @Param("reciveman") String reciveman) {
        return baseMapper.upAndonCheck(nowdate, reciveman);
    }

    @Override
    public int insAndonCheck(@Param("nowdate") String nowdate, @Param("reciveman") String reciveman) {
        return baseMapper.insAndonCheck(nowdate, reciveman);
    }

    @Override
    public int countConfig(@Param("psName") String psName) {
        return baseMapper.countConfig(psName);
    }

    @Override
    public Map<String, Object> getConfig(@Param("psName") String psName) {
        return baseMapper.getConfig(psName);
    }

    @Override
    public String getDT(@Param("address") String address, @Param("controllerID") String controllerID) {
        return baseMapper.getDT(address, controllerID);
    }

    @Override
    public int inslikuAndon(@Param("kwId") String kwId, @Param("psName") String psName,
                            @Param("ARCODICE") String ARCODICE, @Param("projectname") String projectname,
                            @Param("erpCode") String erpCode, @Param("FSUSER") String FSUSER,
                            @Param("userId") String userId, @Param("qty") String qty,
                            @Param("nowdate") String nowdate) {
        return baseMapper.inslikuAndon(kwId, psName, ARCODICE, projectname, erpCode, FSUSER, userId, qty, nowdate);
    }

    @Override
    public int upAndonCheck1(@Param("nowdate") String nowdate) {
        return baseMapper.upAndonCheck1(nowdate);
    }

    @Override
    public Map<String, Object> getsequence(@Param("address") String address, @Param("controllerID") String controllerID) {
        return baseMapper.getsequence(address, controllerID);
    }

}