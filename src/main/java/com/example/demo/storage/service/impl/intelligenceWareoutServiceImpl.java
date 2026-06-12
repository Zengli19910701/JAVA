package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StAgvcalled;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.mapper.AGVCallingMapper;
import com.example.demo.storage.mapper.intelligenceWareoutMapper;
import com.example.demo.storage.model.agvcallModel;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.service.AGVCallingService;
import com.example.demo.storage.service.intelligenceWareoutService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service

public class intelligenceWareoutServiceImpl extends BaseServiceImpl<intelligenceWareoutMapper, StAgvPosition> implements intelligenceWareoutService {

    @Override
    public List<intelligencOutModel> getList(@Param("searchModel") mmSerchModel searchModel) {
        return baseMapper.getList(searchModel);
    }

    @Override
    public List<Map<String, Object>> getAGVPosition() {
        return baseMapper.getAGVPosition();
    }

    @Override
    public String selectFSUsern(@Param("FSUSER") String FSUSER) {
        return baseMapper.selectFSUsern(FSUSER);
    }

    @Override
    public List<intelligencOutModel> getRkList(@Param("code") String code, @Param("tplidt") List<String> tplidt) {
        return baseMapper.getRkList(code, tplidt);
    }

    @Override
    public List<StLostocktotals> lkruList(@Param("tp") String tp, @Param("reerpcodelist") List<String> reerpcodelist) {
        return baseMapper.lkruList(tp, reerpcodelist);
    }


}