package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.mapper.materialInMapper;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage.model.materialInModel;

import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface ImaterialInService extends IBaseService<materialIn> {

    List<materialInModel> getPreList(String userId, String department);

    String selectDepartNo1(String userId);

    String selectDepartNo(String PARENTID);

    String selecttp(String wsId);

    String selectSTARTPOSITION(String wsId);

    List<Map<String, Object>> selectpsNote(String wllb, String department);

    List<Map<String, Object>> selectFSUsern();

    List<Map<String, Object>> selectpsName(String psNote, String wllb);

    Map<String, Object> selectForerpcode(String erpCode);

    int countForerpcode(String erpCode);

    String getnow();

    int insSTOCKINFO(String ARCODICE, String FSUSER, String nowdate,
                     String qty, String userId,
                     String wllb, String psName,
                     String erpCode, String COCODICE,
                     String PROJECTNUMBER, String department,
                     String OLCodice, String OUTSTATUS,
                     String STARTPOSITION, String TP, String TOOL);

    int upSTOCKINFO(String wllb, String OUTSTATUS,
                    String FSUSER, String psName,
                    String erpCode, String qty,
                    String OLCodice, String TP,
                    String STARTPOSITION, String wsId);

    int delSTOCKINFO(String wsId);

    int uppreSTOCKINFO(String wsId, String OrderWms);

    Map<String, Object> selectSingle(String erpCode);

    int countSingle(String erpCode);

    Map<String, Object> selectkc(String erpCode);

    int countkc(String erpCode);

    int counta(String wllb, String department,
               String psName, String COCODICE,
               String erpCode, String OLCodice);

    int insLOSTOCKTOTALS(String wllb, String department,
                         String psName, String ARCODICE,
                         String MNO, String MNAME,
                         String COCODICE, String OLCodice,
                         String erpCode, String qty,
                         String JLDW, String nowdate);

    int upLOSTOCKTOTALS(String qty, String nowdate,
                        String wllb, String department,
                        String psName, String COCODICE,
                        String erpCode, String OLCodice);

    int upLOSTOCKTOTALS2(String qty, String nowdate,
                         String wllb, String department,
                         String psName, String COCODICE,
                         String erpCode, String OLCodice);

    int countb(String ARCODICE, String department,
               String wllb);

    int insSTOCKTOTALS(String wllb, String ARCODICE,
                       String qty, String nowdate, String department);

    int upSTOCKTOTALS(String qty, String nowdate,
                      String ARCODICE, String department,
                      String wllb);

    int upSTOCKTOTALS2(String qty, String nowdate,
                       String ARCODICE, String department,
                       String wllb);

    Map<String, Object> selectktype(String psName);

    int countqty(String psName);

    Integer selecttqty(String psName);

    String getnow2();

    String selectOrderWms(String nowno);

    Map<String, Object> getOnemap(String userId, String department);

    //根据部门和ERP_code查询库存状态 zm
    int getSumByDeptERPCode(String dept, String erpcode);

    List<String> selectAllSingle(String OLCodice);
}