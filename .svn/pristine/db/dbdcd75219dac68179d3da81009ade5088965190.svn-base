package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.model.ERPPreModel;
import com.example.demo.storage.model.ERPSerchModel;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.model.materialOutPreModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface ERPbackingService extends IBaseService<pickingList> {

    List<ERPPreModel> getTList(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalTList(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<ERPPreModel> getPList(@Param("userId") String userId);

    String selectTLNO(@Param("nowno") String nowno);

    int instl(@Param("tl") String tl, @Param("arfiglio") String arfiglio,
              @Param("replacename") String replacename, @Param("replaceqty") String replaceqty,
              @Param("tlqty") String tlqty, @Param("userId") String userId,
              @Param("nowdate") String nowdate, @Param("id") String id,
              @Param("plid") String plid);

    int count1(@Param("backingno") String backingno, @Param("id") String id);

    int uptl(@Param("tlqty") String tlqty, @Param("backingno") String backingno, @Param("id") String id);

    int getxml1(@Param("backingno") String backingno);

    Map<String, Object> xml1(@Param("backingno") String backingno);

    List<Map<String, Object>> xml2(@Param("backingno") String backingno);

    int upsuccess1(@Param("backingno") String backingno);

    int upsuccess2(@Param("backingno") String backingno);

    int deltl(@Param("id") String id, @Param("blid") String blid);

    List<ERPPreModel> selectbackinglist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalbackinglist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<ERPPreModel> changelist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    int totalchangelist(@Param("fsearchModel") ERPSerchModel fsearchModel);

    List<Map<String, Object>> selectFSUsern();

    int countr(@Param("backingNo") String backingNo);

    int upresult(@Param("bStatus") String bStatus, @Param("backingNo") String backingNo);

    int upresult2(@Param("backingNo") String backingNo);

    int upresult3(@Param("backingNo") String backingNo);

}