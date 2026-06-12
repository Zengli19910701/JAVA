package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.model.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface inventoryQueryService extends IBaseService<materialIn> {

    List<materialOutModel> getTList(@Param("fsearchModel") materialSerchModel fsearchModel);

    int totalTList(@Param("fsearchModel") materialSerchModel fsearchModel);

    List<materialOutPreModel> getdetailList(@Param("fsearchModel") materialSerchModel fsearchModel);

    int totaldetailList(@Param("fsearchModel") materialSerchModel fsearchModel);

    List<Map<String, Object>> getDepart();

    List<Map<String, Object>> selectFSUsern();

    String getnow();

    Map<String, Object> getwsid(@Param("wllb") String wllb, @Param("department") String department,
                                @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                                @Param("erpCode") String erpCode);

    int upLOSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                        @Param("wllb") String wllb, @Param("department") String department,
                        @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                        @Param("erpCode") String erpCode);

    int upLOSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                         @Param("wllb") String wllb, @Param("department") String department,
                         @Param("psName") String psName, @Param("COCODICE") String COCODICE,
                         @Param("erpCode") String erpCode);

    int upSTOCKTOTALS(@Param("qty") String qty, @Param("nowdate") String nowdate,
                      @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                      @Param("wllb") String wllb);

    int upSTOCKTOTALS2(@Param("qty") String qty, @Param("nowdate") String nowdate,
                       @Param("ARCODICE") String ARCODICE, @Param("department") String department,
                       @Param("wllb") String wllb);

    int uppreSTOCKINFO(@Param("wsId") String wsId, @Param("userId") String userId,
                       @Param("nowdate") String nowdate);

    IPage<RecoverinfoModel> gethslist(Page<RecoverinfoModel> page, @Param("fsearchModel") hsSerchModel fsearchModel);


}