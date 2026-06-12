package com.example.demo.storage.service;

import com.example.demo.storage.model.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface kniftoolsManageService extends IBaseService<materialIn> {

    List<kniftoolslyjyModel> getTList(@Param("fsearchModel") kniftoolSerchModel fsearchModel);

    int totalTList(@Param("fsearchModel") kniftoolSerchModel fsearchModel);

    IPage<kniftoolsModel> geterpcode(Page<kniftoolsModel> page, @Param("fsearchModel") materialSerchModel fsearchModel);

    Map<String, Object> selectInfo(@Param("erpcode") String erpcode);

    String getname(@Param("userId") String userId);

    int inshs(@Param("erpcode") String erpcode, @Param("department") String department,
              @Param("wlbm") String wlbm, @Param("wlmc") String wlmc,
              @Param("gg") String gg, @Param("xh") String xh,
              @Param("hsqty") String hsqty, @Param("jldw") String jldw,
              @Param("pp") String pp, @Param("FSUSER") String FSUSER,
              @Param("hsrmc") String hsrmc, @Param("nowdate") String nowdate,
              @Param("userId") String userId, @Param("kgy") String kgy);

    int isRk(@Param("erpcode") String erpcode, @Param("department") String department);

    int countly(@Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
                @Param("department") String department, @Param("erpcode") String erpcode);

    int insly(@Param("wlbm") String wlbm, @Param("erpcode") String erpcode,
              @Param("FSUSER") String FSUSER, @Param("lyqty") String lyqty,
              @Param("nowdate") String nowdate, @Param("department") String department);

    int insjy(@Param("wlbm") String wlbm, @Param("erpcode") String erpcode,
              @Param("FSUSER") String FSUSER, @Param("jyqty") String jyqty,
              @Param("nowdate") String nowdate, @Param("department") String department);

    int uply(@Param("lyqty") String lyqty, @Param("nowdate") String nowdate,
             @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
             @Param("department") String department, @Param("erpCode") String erpCode);

    int upjy(@Param("jyqty") String jyqty, @Param("nowdate") String nowdate,
             @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
             @Param("department") String department, @Param("erpCode") String erpCode);

    int upgh(@Param("ghqty") String ghqty, @Param("nowdate") String nowdate,
             @Param("wlbm") String wlbm, @Param("FSUSER") String FSUSER,
             @Param("department") String department, @Param("erpCode") String erpCode);

    int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                     @Param("qty") String qty, @Param("userId") String userId,
                     @Param("wllb") String wllb, @Param("psName") String psName,
                     @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                     @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                     @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                     @Param("OrderWms") String OrderWms);

    int insSTOCKINFO2(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                      @Param("qty") String qty, @Param("userId") String userId,
                      @Param("wllb") String wllb, @Param("psName") String psName,
                      @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                      @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                      @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                      @Param("OrderWms") String OrderWms);

    int insSTOCKINFO3(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                      @Param("qty") String qty, @Param("userId") String userId,
                      @Param("wllb") String wllb, @Param("psName") String psName,
                      @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                      @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                      @Param("OLCodice") String OLCodice, @Param("FSUSER") String FSUSER,
                      @Param("OrderWms") String OrderWms);

    int inswcs(@Param("bh") String bh, @Param("nowdate") String nowdate,
               @Param("OrderWms") String OrderWms);

    String maxQty(@Param("FSUSER") String FSUSER);

    String getJyqty(@Param("FSUSER") String FSUSER, @Param("department") String department);

    IPage<kniftoolsModel> grtGHinfo(Page<kniftoolsModel> page, @Param("FSUSER") String FSUSER);

    List<Map<String, Object>> selectpsname(@Param("department") String department, @Param("erpcode") String erpcode,
                                           @Param("FSUSER") String FSUSER);

    int isCk(@Param("erpcode") String erpcode, @Param("department") String department);

}