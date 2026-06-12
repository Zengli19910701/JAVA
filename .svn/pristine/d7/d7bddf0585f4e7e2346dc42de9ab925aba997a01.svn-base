package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.StAgvcalled;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.mapper.AGVCallingMapper;
import com.example.demo.storage.model.ERPPreModel;
import com.example.demo.storage.model.ERPSerchModel;
import com.example.demo.storage.model.agvcallModel;
import com.example.demo.storage.service.AGVCallingService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service

public class AGVCallingServiceImpl extends BaseServiceImpl<AGVCallingMapper, StAgvcalled> implements AGVCallingService {

    @Override
    public IPage<agvcallModel> getList(Page<agvcallModel> page, String userId) {
        return baseMapper.getList(page, userId);
    }

    @Override
    public IPage<agvcallModel> queryList(Page<agvcallModel> page, @Param("searchModel") agvcallModel searchModel) {
        return baseMapper.queryList(page, searchModel);
    }

    @Override
    public int delAGV() {
        return baseMapper.delAGV();
    }

    @Override
    public String selName(@Param("erpCode") String erpCode) {
        return baseMapper.selName(erpCode);
    }

    @Override
    public int insAGV(@Param("OrderWms") String OrderWms, @Param("BoxCode") String BoxCode,
                      @Param("GetNode") String GetNode, @Param("PutNode") String PutNode,
                      @Param("erpCode") String erpCode, @Param("mName") String mName,
                      @Param("qty") String qty, @Param("nowdate") String nowdate, @Param("userId") String userId) {
        return baseMapper.insAGV(OrderWms, BoxCode, GetNode, PutNode, erpCode, mName, qty, nowdate, userId);
    }

    @Override
    public List<Map<String, Object>> getAGVPosition(@Param("agvposition") String agvposition, @Param("agvmsg") String agvmsg) {
        return baseMapper.getAGVPosition(agvposition, agvmsg);
    }

    @Override
    public List<Map<String, Object>> getQYPosition(@Param("agvmsg") String agvmsg) {
        return baseMapper.getQYPosition(agvmsg);
    }

    @Override
    public agvcallModel getOne(@Param("id") String id) {
        return baseMapper.getOne(id);
    }

    @Override
    public int upagv(@Param("status") String status, @Param("userId") String userId, @Param("code") String code,
                     @Param("stockBarcode") String stockBarcode, @Param("sagvpositionno") String sagvpositionno,
                     @Param("eagvpositionnoone") String eagvpositionnoone) {
        return baseMapper.upagv(status, userId, code, stockBarcode, sagvpositionno, eagvpositionnoone);
    }


}