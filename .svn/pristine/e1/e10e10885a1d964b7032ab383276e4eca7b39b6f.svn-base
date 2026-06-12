package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.mapper.ERPPickingMapper;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.ERPPickingService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class ERPPickingServiceImpl extends BaseServiceImpl<ERPPickingMapper, pickingList> implements ERPPickingService {

    @Override
    public List<ERPPreModel> getTList(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.getTList(fsearchModel);
    }

    @Override
    public int totalTList(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalTList(fsearchModel);
    }

    @Override
    public List<ERPPreModel> getPList(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.getPList(fsearchModel);
    }

    @Override
    public List<ERPPreModel> selectpinglist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.selectpinglist(fsearchModel);
    }

    @Override
    public int totalpinglist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalpinglist(fsearchModel);
    }

    @Override
    public List<ERPPreModel> selectpingRK(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.selectpingRK(fsearchModel);
    }

    @Override
    public int totalpingRK(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalpingRK(fsearchModel);
    }

    @Override
    public int count1(@Param("tempID") String tempID, @Param("ERPWAR") String ERPWAR,
                      @Param("ISVIRTUAL") String ISVIRTUAL, @Param("ISCHECK") String ISCHECK) {
        return baseMapper.count1(tempID, ERPWAR, ISVIRTUAL, ISCHECK);
    }

    @Override
    public int uppickingrkdel(@Param("plid") String plid) {
        return baseMapper.uppickingrkdel(plid);
    }

    @Override
    public int uppickingrksend(@Param("plid") String plid) {
        return baseMapper.uppickingrksend(plid);
    }

    @Override
    public String getpickingno(@Param("ERPWAR") String ERPWAR, @Param("tempID") String tempID,
                               @Param("ISVIRTUAL") String ISVIRTUAL, @Param("ISCHECK") String ISCHECK) {
        return baseMapper.getpickingno(ERPWAR, tempID, ISVIRTUAL, ISCHECK);
    }

    @Override
    public int upbom(@Param("tempID") String tempID, @Param("pickingno") String pickingno,
                     @Param("ERPWAR") String ERPWAR, @Param("id") String id) {
        return baseMapper.upbom(tempID, pickingno, ERPWAR, id);
    }

    @Override
    public int count2(@Param("id") String id) {
        return baseMapper.count2(id);
    }

    @Override
    public int inspl(@Param("pickingno") String pickingno, @Param("bomqty") String bomqty,
                     @Param("userId") String userId, @Param("nowdate") String nowdate,
                     @Param("hideflag") String hideflag, @Param("id") String id) {
        return baseMapper.inspl(pickingno, bomqty, userId, nowdate, hideflag, id);
    }

    @Override
    public String selectPICKINGNO(@Param("nowno") String nowno) {
        return baseMapper.selectPICKINGNO(nowno);
    }

    @Override
    public int upbom2(@Param("id") String id) {
        return baseMapper.upbom2(id);
    }

    @Override
    public int delpl(@Param("id") String id) {
        return baseMapper.delpl(id);
    }

    @Override
    public int count3(@Param("pickingno") String pickingno) {
        return baseMapper.count3(pickingno);
    }

    @Override
    public Map<String, Object> xml1(@Param("pickingno") String pickingno) {
        return baseMapper.xml1(pickingno);
    }

    @Override
    public int getxml1(@Param("pickingno") String pickingno) {
        return baseMapper.getxml1(pickingno);
    }

    @Override
    public List<Map<String, Object>> xml2(@Param("pickingno") String pickingno) {
        return baseMapper.xml2(pickingno);
    }

    @Override
    public int upsuccess1(@Param("pickingno") String pickingno) {
        return baseMapper.upsuccess1(pickingno);
    }

    @Override
    public int upsuccess2(@Param("pickingno") String pickingno) {
        return baseMapper.upsuccess2(pickingno);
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
    public int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("FSUSER") String FSUSER, @Param("nowdate") String nowdate,
                            @Param("qty") String qty, @Param("userId") String userId,
                            @Param("wllb") String wllb, @Param("psName") String psName,
                            @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                            @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                            @Param("OLCodice") String OLCodice, @Param("OUTSTATUS") String OUTSTATUS,
                            @Param("pickingno") String pickingno, @Param("plid") String plid) {
        return baseMapper.insSTOCKINFO(ARCODICE, FSUSER, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, OUTSTATUS, pickingno, plid);
    }

    @Override
    public int countForerpcode(@Param("ARCODICE") String ARCODICE) {
        return baseMapper.countForerpcode(ARCODICE);
    }

    @Override
    public Map<String, Object> selectForerpcode(@Param("ARCODICE") String ARCODICE) {
        return baseMapper.selectForerpcode(ARCODICE);
    }

    @Override
    public int uppickingrk(@Param("plid") String plid) {
        return baseMapper.uppickingrk(plid);
    }

    @Override
    public List<materialOutPreModel> getPreList(@Param("userId") String userId, @Param("department") String department) {
        return baseMapper.getPreList(userId, department);
    }

    @Override
    public List<materialInModel> getPreList11(@Param("userId") String userId, @Param("department") String department) {
        return baseMapper.getPreList11(userId, department);
    }

    @Override
    public List<Map<String, Object>> selectFSUsern() {
        return baseMapper.selectFSUsern();
    }

    @Override
    public int uppickingresult(@Param("argeeQty") String argeeQty, @Param("now") String now, @Param("pickingShr") String pickingShr,
                               @Param("pickingShtime") String pickingShtime, @Param("jyr") String jyr,
                               @Param("jyTime") String jyTime, @Param("pickingNo") String pickingNo,
                               @Param("mesrowno") String mesrowno) {
        return baseMapper.uppickingresult(argeeQty, now, pickingShr, pickingShtime, jyr, jyTime, pickingNo, mesrowno);
    }

    @Override
    public int uppickingresult2(@Param("pickingNo") String pickingNo, @Param("mesrowno") String mesrowno) {
        return baseMapper.uppickingresult2(pickingNo, mesrowno);
    }

    @Override
    public int countr(@Param("pickingNo") String pickingNo, @Param("mesrowno") String mesrowno) {
        return baseMapper.countr(pickingNo, mesrowno);
    }

    @Override
    public int upllscBOM(@Param("backingNo") String backingNo){
        return baseMapper.upllscBOM(backingNo);
    }
}