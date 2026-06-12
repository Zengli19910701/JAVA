package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface materialOutService extends IBaseService<materialIn> {

    List<materialOutModel> getList(@Param("fsearchModel") materialSerchModel fsearchModel);

    int totalList(@Param("fsearchModel") materialSerchModel fsearchModel);

    List<materialOutPreModel> getPreList(@Param("userId") String userId, @Param("department") String department);

    String selectDepartNo1(@Param("userId") String userId);

    List<Map<String, Object>> andonuser();

    String selectDepartNo(@Param("PARENTID") String PARENTID);

    List<Map<String, Object>> selectpsNote(@Param("wllb") String wllb, @Param("department") String department);

    Map<String, Object> selectFSUsern(@Param("usercard") String usercard);

    String getnow();

    String getnow2();

    int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("nowdate") String nowdate,
                     @Param("qty") String qty, @Param("userId") String userId,
                     @Param("wllb") String wllb, @Param("psName") String psName,
                     @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                     @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                     @Param("OLCodice") String OLCodice);

    String selectOrderWms(@Param("nowno") String nowno);

    int counta(@Param("wllb") String wllb, @Param("department") String department,
               @Param("psName") String psName, @Param("COCODICE") String COCODICE,
               @Param("erpCode") String erpCode, @Param("qty") String qty,
               @Param("OLCodice") String OLCodice);

    int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                        @Param("wllb") String wllb, @Param("department") String department,
                        @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                        @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice);

    int countb(@Param("ARCODICE") String ARCODICE, @Param("department") String department,
               @Param("wllb") String wllb, @Param("qty") String qty);

    int upSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                      @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                      @Param("wllb") String wllb);

    int uppreSTOCKINFO(@Param("wsId") String wsId, @Param("OrderWms") String OrderWms, @Param("TOOL") String TOOL,
                       @Param("FSUSER") String FSUSER, @Param("OUTSTATUS") String OUTSTATUS,
                       @Param("TOPOSITION") String TOPOSITION);

    int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                         @Param("wllb") String wllb, @Param("department") String department,
                         @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                         @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice);

    int upSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                       @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                       @Param("wllb") String wllb);

    int acount(@Param("reciveman") String reciveman);

    int acount2(@Param("reciveman") String reciveman);

    int upAndonCheck(@Param("nowdate") String nowdate, @Param("reciveman") String reciveman);

    int insAndonCheck(@Param("nowdate") String nowdate, @Param("reciveman") String reciveman);

    int countConfig(@Param("psName") String psName);

    Map<String, Object> getConfig(@Param("psName") String psName);

    String getDT(@Param("address") String address, @Param("controllerID") String controllerID);

    int inslikuAndon(@Param("kwId") String kwId, @Param("psName") String psName,
                     @Param("ARCODICE") String ARCODICE, @Param("projectname") String projectname,
                     @Param("erpCode") String erpCode, @Param("FSUSER") String FSUSER,
                     @Param("userId") String userId, @Param("qty") String qty,
                     @Param("nowdate") String nowdate);

    int upAndonCheck1(@Param("nowdate") String nowdate);

    Map<String, Object> getsequence(@Param("address") String address, @Param("controllerID") String controllerID);


}