package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage.model.materialInModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface materialInMapper extends BaseMapper<materialIn> {

    List<materialInModel> getPreList(@Param("userId") String userId, @Param("department") String department);

    String selectDepartNo1(@Param("userId") String userId);

    String selectDepartNo(@Param("PARENTID") String PARENTID);

    String selecttp(@Param("wsId") String wsId);

    String selectSTARTPOSITION(@Param("wsId") String wsId);

    List<Map<String, Object>> selectpsNote(@Param("wllb") String wllb, @Param("department") String department);

    List<Map<String, Object>> selectFSUsern();

    List<Map<String, Object>> selectpsName(@Param("psNote") String psNote, @Param("wllb") String wllb);

    Map<String, Object> selectForerpcode(@Param("erpCode") String erpCode);

    int countForerpcode(@Param("erpCode") String erpCode);

    String getnow();

    int insSTOCKINFO(@Param("ARCODICE") String ARCODICE, @Param("FSUSER") String FSUSER, @Param("nowdate") String nowdate,
                     @Param("qty") String qty, @Param("userId") String userId,
                     @Param("wllb") String wllb, @Param("psName") String psName,
                     @Param("erpCode") String erpCode, @Param("COCODICE") String COCODICE,
                     @Param("PROJECTNUMBER") String PROJECTNUMBER, @Param("department") String department,
                     @Param("OLCodice") String OLCodice, @Param("OUTSTATUS") String OUTSTATUS,
                     @Param("STARTPOSITION") String STARTPOSITION, @Param("TP") String TP, @Param("TOOL") String TOOL);


    int upSTOCKINFO(@Param("wllb") String wllb, @Param("OUTSTATUS") String OUTSTATUS,
                    @Param("FSUSER") String FSUSER, @Param("psName") String psName,
                    @Param("erpCode") String erpCode, @Param("qty") String qty,
                    @Param("OLCodice") String OLCodice, @Param("TP") String TP,
                    @Param("STARTPOSITION") String STARTPOSITION, @Param("wsId") String wsId);

    int delSTOCKINFO(@Param("wsId") String wsId);

    int uppreSTOCKINFO(@Param("wsId") String wsId, @Param("OrderWms") String OrderWms);

    Map<String, Object> selectSingle(@Param("erpCode") String erpCode);

    int countSingle(@Param("erpCode") String erpCode);

    Map<String, Object> selectkc(@Param("erpCode") String erpCode);

    int countkc(@Param("erpCode") String erpCode);

    int counta(@Param("wllb") String wllb, @Param("department") String department,
               @Param("psName") String psName, @Param("COCODICE") String COCODICE,
               @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice);

    int insLOSTOCKTOTALS(@Param("wllb") String wllb, @Param("department") String department,
                         @Param("psName") String psName, @Param("ARCODICE") String ARCODICE,
                         @Param("MNO") String MNO, @Param("MNAME") String MNAME,
                         @Param("COCODICE") String COCODICE, @Param("OLCodice") String OLCodice,
                         @Param("erpCode") String erpCode, @Param("qty") String qty,
                         @Param("JLDW") String JLDW, @Param("nowdate") String nowdate);

    int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                        @Param("wllb") String wllb, @Param("department") String department,
                        @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                        @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice);

    int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                         @Param("wllb") String wllb, @Param("department") String department,
                         @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                         @Param("erpCode") String erpCode, @Param("OLCodice") String OLCodice);

    int countb(@Param("ARCODICE") String ARCODICE, @Param("department") String department,
               @Param("wllb") String wllb);

    int insSTOCKTOTALS(@Param("wllb") String wllb, @Param("ARCODICE") String ARCODICE,
                       @Param("qty") String qty, @Param("nowdate") String nowdate,
                       @Param("department") String department);

    int upSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                      @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                      @Param("wllb") String wllb);

    int upSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                       @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                       @Param("wllb") String wllb);

    Map<String, Object> selectktype(@Param("psName") String psName);

    int countqty(@Param("psName") String psName);

    Integer selecttqty(@Param("psName") String psName);

    String getnow2();

    String selectOrderWms(@Param("nowno") String nowno);

    Map<String, Object> getOnemap(@Param("userId") String userId, @Param("department") String department);

    //根据部门和ERP_code查询库存状态 zm
    int getSumByDeptERPCode(@Param("dept") String dept, @Param("erpcode") String erpcode);

    List<String> selectAllSingle(@Param("OLCodice") String OLCodice);

}
