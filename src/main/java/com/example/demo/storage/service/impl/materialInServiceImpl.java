package com.example.demo.storage.service.impl;


import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.materialInMapper;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.service.ImaterialInService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class materialInServiceImpl extends BaseServiceImpl<materialInMapper, materialIn> implements ImaterialInService {

    @Override
    public List<materialInModel> getPreList(String userId, String department) {
        return baseMapper.getPreList(userId, department);
    }

    @Override
    public String selectDepartNo1(String userId) {
        return baseMapper.selectDepartNo1(userId);
    }

    @Override
    public String selectDepartNo(String PARENTID) {
        return baseMapper.selectDepartNo(PARENTID);
    }

    @Override
    public String selecttp(String wsId) {
        return baseMapper.selecttp(wsId);
    }

    @Override
    public String selectSTARTPOSITION(String wsId) {
        return baseMapper.selectSTARTPOSITION(wsId);
    }

    @Override
    public List<Map<String, Object>> selectpsNote(String wllb, String department) {
        return baseMapper.selectpsNote(wllb, department);
    }

    @Override
    public List<Map<String, Object>> selectFSUsern() {
        return baseMapper.selectFSUsern();
    }

    @Override
    public List<Map<String, Object>> selectpsName(String psNote, String wllb) {
        return baseMapper.selectpsName(psNote, wllb);
    }

    @Override
    public Map<String, Object> selectForerpcode(String erpCode) {
        return baseMapper.selectForerpcode(erpCode);
    }

    @Override
    public int countForerpcode(String erpCode) {
        return baseMapper.countForerpcode(erpCode);
    }

    @Override
    public String getnow() {
        return baseMapper.getnow();
    }

    @Override
    public int insSTOCKINFO(String ARCODICE, String FSUSER, String nowdate,
                            String qty, String userId,
                            String wllb, String psName,
                            String erpCode, String COCODICE,
                            String PROJECTNUMBER, String department,
                            String OLCodice, String OUTSTATUS,
                            String STARTPOSITION, String TP, String TOOL) {
        return baseMapper.insSTOCKINFO(ARCODICE, FSUSER, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OUTSTATUS, STARTPOSITION, TP, TOOL);
    }

    @Override
    public int upSTOCKINFO(String wllb, String OUTSTATUS,
                           String FSUSER, String psName,
                           String erpCode, String qty,
                           String OLCodice, String TP,
                           String STARTPOSITION, String wsId) {
        return baseMapper.upSTOCKINFO(wllb, OUTSTATUS, FSUSER, psName, erpCode, qty, OLCodice, TP, STARTPOSITION, wsId);
    }

    @Override
    public int delSTOCKINFO(String wsId) {
        return baseMapper.delSTOCKINFO(wsId);
    }

    @Override
    public int uppreSTOCKINFO(String wsId, String OrderWms) {
        return baseMapper.uppreSTOCKINFO(wsId, OrderWms);
    }

    @Override
    public Map<String, Object> selectSingle(String erpCode) {
        return baseMapper.selectSingle(erpCode);
    }

    @Override
    public int countSingle(String erpCode) {
        return baseMapper.countSingle(erpCode);
    }

    @Override
    public Map<String, Object> selectkc(String erpCode) {
        return baseMapper.selectkc(erpCode);
    }

    @Override
    public int countkc(String erpCode) {
        return baseMapper.countkc(erpCode);
    }

    @Override
    public int counta(String wllb, String department,
                      String psName, String COCODICE,
                      String erpCode, String OLCodice) {
        return baseMapper.counta(wllb, department, psName, COCODICE, erpCode, OLCodice);
    }

    @Override
    public int insLOSTOCKTOTALS(String wllb, String department,
                                String psName, String ARCODICE,
                                String MNO, String MNAME,
                                String COCODICE, String OLCodice,
                                String erpCode, String qty,
                                String JLDW, String nowdate) {
        return baseMapper.insLOSTOCKTOTALS(wllb, department, psName, ARCODICE, MNO, MNAME, COCODICE, OLCodice, erpCode, qty, JLDW, nowdate);
    }

    @Override
    public int upLOSTOCKTOTALS(String qty, String nowdate,
                               String wllb, String department,
                               String psName, String COCODICE,
                               String erpCode, String OLCodice) {
        return baseMapper.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
    }

    @Override
    public int upLOSTOCKTOTALS2(String qty, String nowdate,
                                String wllb, String department,
                                String psName, String COCODICE,
                                String erpCode, String OLCodice) {
        return baseMapper.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, OLCodice);
    }

    @Override
    public int countb(String ARCODICE, String department,
                      String wllb) {
        return baseMapper.countb(ARCODICE, department, wllb);
    }

    @Override
    public int insSTOCKTOTALS(String wllb, String ARCODICE,
                              String qty, String nowdate, String department) {
        return baseMapper.insSTOCKTOTALS(wllb, ARCODICE, qty, nowdate, department);
    }

    @Override
    public int upSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                             @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                             @Param("wllb") String wllb) {
        return baseMapper.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, wllb);
    }

    @Override
    public int upSTOCKTOTALS2(String qty, String nowdate,
                              String ARCODICE, String department, String wllb) {
        return baseMapper.upSTOCKTOTALS2(qty, nowdate, ARCODICE, department, wllb);
    }

    @Override
    public Map<String, Object> selectktype(String psName) {
        return baseMapper.selectktype(psName);
    }

    @Override
    public int countqty(String psName) {
        return baseMapper.countqty(psName);
    }

    @Override
    public Integer selecttqty(String psName) {
        return baseMapper.selecttqty(psName);
    }

    @Override
    public String getnow2() {
        return baseMapper.getnow2();
    }

    @Override
    public String selectOrderWms(String nowno) {
        return baseMapper.selectOrderWms(nowno);
    }

    @Override
    public Map<String, Object> getOnemap(String userId, String department) {
        return baseMapper.getOnemap(userId, department);
    }

    @Override
    public int getSumByDeptERPCode(String dept, String erpcode) {
        return baseMapper.getSumByDeptERPCode(dept, erpcode);
    }

    @Override
    public List<String> selectAllSingle(String OLCodice) {
        return baseMapper.selectAllSingle(OLCodice);
    }

}