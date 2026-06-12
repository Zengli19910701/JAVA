package com.example.demo.storage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.mapper.kniftoolsManageMapper;
import com.example.demo.storage.model.*;
import com.example.demo.storage.service.kniftoolsManageService;
//import org.apache.cxf.common.util.PackageUtils;
import org.apache.ibatis.annotations.Param;
import org.bouncycastle.pqc.crypto.newhope.NHOtherInfoGenerator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class kniftoolsManageServiceImpl extends BaseServiceImpl<kniftoolsManageMapper, materialIn> implements kniftoolsManageService {

    @Override
    public List<kniftoolslyjyModel> getTList(@Param("fsearchModel") kniftoolSerchModel fsearchModel) {
        return baseMapper.getTList(fsearchModel);
    }

    @Override
    public int totalTList(@Param("fsearchModel") kniftoolSerchModel fsearchModel) {
        return baseMapper.totalTList(fsearchModel);
    }

    @Override
    public IPage<kniftoolsModel> geterpcode(Page<kniftoolsModel> page, @Param("fsearchModel") materialSerchModel fsearchModel) {
        return baseMapper.geterpcode(page, fsearchModel);
    }

    @Override
    public Map<String, Object> selectInfo(@Param("erpcode") String erpcode) {
        return baseMapper.selectInfo(erpcode);
    }

    @Override
    public String getname(@Param("userId") String userId) {
        return baseMapper.getname(userId);
    }

    @Override
    public int inshs(@Param("erpcode") String erpcode, @Param("department") String department,
                     @Param("wlbm") String wlbm, @Param("wlmc") String wlmc,
                     @Param("gg") String gg, @Param("xh") String xh,
                     @Param("hsqty") String hsqty, @Param("jldw") String jldw,
                     @Param("pp") String pp, @Param("FSUSER") String FSUSER,
                     @Param("hsrmc") String hsrmc, @Param("nowdate") String nowdate,
                     @Param("userId") String userId, @Param("kgy") String kgy) {
        return baseMapper.inshs(erpcode, department, wlbm, wlmc, gg, xh, hsqty, jldw, pp, FSUSER, hsrmc, nowdate, userId, kgy);
    }

    @Override
    public int isRk(@Param("erpcode") String erpcode, @Param("department") String department) {
        return baseMapper.isRk(erpcode, department);
    }

    @Override
    public int countly(@Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
                       @Param("department") String department, @Param("erpcode") String erpcode) {
        return baseMapper.countly(wlbm, FSUSER, department, erpcode);
    }

    @Override
    public int insly(@Param("wlbm") String wlbm, @Param("erpcode") String erpcode,
                     @Param("FSUSER") String FSUSER, @Param("lyqty") String lyqty,
                     @Param("nowdate") String nowdate, @Param("department") String department) {
        return baseMapper.insly(wlbm, erpcode, FSUSER, lyqty, nowdate, department);
    }

    @Override
    public int insjy(@Param("wlbm") String wlbm, @Param("erpcode") String erpcode,
                     @Param("FSUSER") String FSUSER, @Param("jyqty") String jyqty,
                     @Param("nowdate") String nowdate, @Param("department") String department) {
        return baseMapper.insjy(wlbm, erpcode, FSUSER, jyqty, nowdate, department);
    }

    @Override
    public int uply(@Param("lyqty") String lyqty, @Param("nowdate") String nowdate,
                    @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
                    @Param("department") String department, @Param("erpCode") String erpCode) {
        return baseMapper.uply(lyqty, nowdate, wlbm, FSUSER, department, erpCode);
    }

    @Override
    public int upjy(@Param("jyqty") String jyqty, @Param("nowdate") String nowdate,
                    @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
                    @Param("department") String department, @Param("erpCode") String erpCode) {
        return baseMapper.upjy(jyqty, nowdate, wlbm, FSUSER, department, erpCode);
    }

    @Override
    public int upgh(@Param("ghqty") String ghqty, @Param("nowdate") String nowdate,
                    @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
                    @Param("department") String department, @Param("erpCode") String erpCode) {
        return baseMapper.upgh(ghqty, nowdate, wlbm, FSUSER, department, erpCode);
    }

    @Override
    public int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                            @Param("qty") String qty, @Param("userId") String userId,
                            @Param("wllb") String wllb, @Param("psName") String psName,
                            @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                            @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                            @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                            @Param("OrderWms") String OrderWms) {
        return baseMapper.insSTOCKINFO(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, FSUSER, OrderWms);
    }

    @Override
    public int insSTOCKINFO2(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                             @Param("qty") String qty, @Param("userId") String userId,
                             @Param("wllb") String wllb, @Param("psName") String psName,
                             @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                             @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                             @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                             @Param("OrderWms") String OrderWms) {
        return baseMapper.insSTOCKINFO2(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, FSUSER, OrderWms);
    }

    @Override
    public int insSTOCKINFO3(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                             @Param("qty") String qty, @Param("userId") String userId,
                             @Param("wllb") String wllb, @Param("psName") String psName,
                             @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                             @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                             @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                             @Param("OrderWms") String OrderWms) {
        return baseMapper.insSTOCKINFO3(ARCODICE, nowdate, qty, userId, wllb, psName, erpCode, COCODICE, PROJECTNUMBER, department, OLCodice, FSUSER, OrderWms);
    }

    @Override
    public int inswcs(@Param("bh") String bh, @Param("nowdate") String nowdate,
                      @Param("OrderWms") String OrderWms) {
        return baseMapper.inswcs(bh, nowdate, OrderWms);
    }

    @Override
    public String maxQty(@Param("FSUSER") String FSUSER) {
        return baseMapper.maxQty(FSUSER);
    }

    @Override
    public String getJyqty(@Param("FSUSER") String FSUSER, @Param("department") String department) {
        return baseMapper.getJyqty(FSUSER, department);
    }

    @Override
    public IPage<kniftoolsModel> grtGHinfo(Page<kniftoolsModel> page, @Param("FSUSER") String FSUSER) {
        return baseMapper.grtGHinfo(page, FSUSER);
    }

    @Override
    public List<Map<String, Object>> selectpsname(@Param("department") String department, @Param("erpcode") String erpcode,
                                                  @Param("FSUSER") String FSUSER) {
        return baseMapper.selectpsname(department, erpcode, FSUSER);
    }

    @Override
    public int isCk(@Param("erpcode") String erpcode, @Param("department") String department) {
        return baseMapper.isCk(erpcode, department);
    }


}