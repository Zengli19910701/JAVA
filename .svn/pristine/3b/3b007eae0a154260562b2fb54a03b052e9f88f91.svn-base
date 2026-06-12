package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface wareInventoryService extends IBaseService<materialIn> {

    List<materialOutModel> getTList(@Param("fsearchModel") materialSerchModel fsearchModel);

    int totalTList(@Param("fsearchModel") materialSerchModel fsearchModel);

    String selectDepartNo1(@Param("userId") String userId);

    String selectDepartNo(@Param("PARENTID") String PARENTID);

    List<Map<String, Object>> selectpsName(@Param("department") String department, @Param("wllb") String wllb);

    List<Map<String, Object>> selectpsName2(@Param("department") String department, @Param("wllb") String wllb, @Param("selps") String selps);

    int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                     @Param("qty") String qty, @Param("userId") String userId,
                     @Param("wllb") String wllb, @Param("psName") String psName,
                     @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                     @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                     @Param("OLCodice") String OLCodice,@Param("OrderWms") String OrderWms);

    int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                        @Param("KCID") String KCID);

    int insSTOCKINFO2(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                      @Param("qty") String qty, @Param("userId") String userId,
                      @Param("wllb") String wllb, @Param("psName") String psName,
                      @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                      @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                      @Param("OLCodice") String OLCodice,@Param("OrderWms") String OrderWms);

    int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                         @Param("KCID") String KCID);


}