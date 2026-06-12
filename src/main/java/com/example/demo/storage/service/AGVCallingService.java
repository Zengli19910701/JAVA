package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.StAgvcalled;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.model.ERPPreModel;
import com.example.demo.storage.model.ERPSerchModel;
import com.example.demo.storage.model.agvcallModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface AGVCallingService extends IBaseService<StAgvcalled> {

    IPage<agvcallModel> getList(Page<agvcallModel> page, String userId);

    IPage<agvcallModel> queryList(Page<agvcallModel> page, @Param("searchModel") agvcallModel searchModel);

    int delAGV();

    String selName(@Param("erpCode") String erpCode);

    int insAGV(@Param("OrderWms") String OrderWms, @Param("BoxCode") String BoxCode,
               @Param("GetNode") String GetNode, @Param("PutNode") String PutNode,
               @Param("erpCode") String erpCode, @Param("mName") String mName,
               @Param("qty") String qty, @Param("nowdate") String nowdate, @Param("userId") String userId);

    List<Map<String, Object>> getAGVPosition(@Param("agvposition") String agvposition, @Param("agvmsg") String agvmsg);

    List<Map<String, Object>> getQYPosition(@Param("agvmsg") String agvmsg);

    agvcallModel getOne(@Param("id") String id);

    int upagv(@Param("status") String status, @Param("userId") String userId, @Param("code") String code,
              @Param("stockBarcode") String stockBarcode, @Param("sagvpositionno") String sagvpositionno,
              @Param("eagvpositionnoone") String eagvpositionnoone);

}