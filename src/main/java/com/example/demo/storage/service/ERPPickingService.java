package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.model.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface ERPPickingService extends IBaseService<pickingList> {

    List<ERPPreModel> getTList(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalTList(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<ERPPreModel> getPList(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<ERPPreModel> selectpinglist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalpinglist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<ERPPreModel> selectpingRK(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalpingRK(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int count1(@Param("tempID") String tempID, @Param("ERPWAR") String ERPWAR,
               @Param("ISVIRTUAL") String ISVIRTUAL, @Param("ISCHECK") String ISCHECK);

    String getpickingno(@Param("ERPWAR") String ERPWAR, @Param("tempID") String tempID,
                        @Param("ISVIRTUAL") String ISVIRTUAL, @Param("ISCHECK") String ISCHECK);

    int upbom(@Param("tempID") String tempID, @Param("pickingno") String pickingno,
              @Param("ERPWAR") String ERPWAR, @Param("id") String id);

    int count2(@Param("id") String id);

    int inspl(@Param("pickingno") String pickingno, @Param("bomqty") String bomqty,
              @Param("userId") String userId, @Param("nowdate") String nowdate,
              @Param("hideflag") String hideflag, @Param("id") String id);

    String selectPICKINGNO(@Param("nowno") String nowno);

    int upbom2(@Param("id") String id);

    int delpl(@Param("id") String id);

    int count3(@Param("pickingno") String pickingno);

    Map<String, Object> xml1(@Param("pickingno") String pickingno);

    int getxml1(@Param("pickingno") String pickingno);

    List<Map<String, Object>> xml2(@Param("pickingno") String pickingno);

    int upsuccess1(@Param("pickingno") String pickingno);

    int upsuccess2(@Param("pickingno") String pickingno);

    List<Map<String, Object>> selectpsName(@Param("department") String department, @Param("wllb") String wllb);

    List<Map<String, Object>> selectpsName2(@Param("department") String department, @Param("wllb") String wllb, @Param("selps") String selps);

    int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("FSUSER") String FSUSER, @Param("nowdate") String nowdate,
                     @Param("qty") String qty, @Param("userId") String userId,
                     @Param("wllb") String wllb, @Param("psName") String psName,
                     @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                     @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                     @Param("OLCodice") String OLCodice, @Param("OUTSTATUS") String OUTSTATUS,
                     @Param("pickingno") String pickingno,@Param("plid") String plid);

    int countForerpcode(@Param("ARCODICE") String ARCODICE);

    Map<String, Object> selectForerpcode(@Param("ARCODICE") String ARCODICE);

    int uppickingrk(@Param("plid") String plid);

    int uppickingrkdel(@Param("plid") String plid);

    int uppickingrksend(@Param("plid") String plid);

    List<materialOutPreModel> getPreList(@Param("userId") String userId, @Param("department") String department);

    List<materialInModel> getPreList11(@Param("userId") String userId, @Param("department") String department);

    List<Map<String, Object>> selectFSUsern();

    int uppickingresult(@Param("argeeQty") String argeeQty, @Param("now") String now, @Param("pickingShr") String pickingShr,
                        @Param("pickingShtime") String pickingShtime, @Param("jyr") String jyr,
                        @Param("jyTime") String jyTime, @Param("pickingNo") String pickingNo,
                        @Param("mesrowno") String mesrowno);

    int uppickingresult2(@Param("pickingNo") String pickingNo, @Param("mesrowno") String mesrowno);

    int countr(@Param("pickingNo") String pickingNo, @Param("mesrowno") String mesrowno);

    int upllscBOM(@Param("backingNo") String backingNo);
}