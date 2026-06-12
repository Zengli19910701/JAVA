package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StAgvcalled;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.model.agvcallModel;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface intelligenceWareoutService extends IBaseService<StAgvPosition> {

    List<intelligencOutModel> getList(@Param("searchModel") mmSerchModel searchModel);

    List<Map<String, Object>> getAGVPosition();

    String selectFSUsern(@Param("FSUSER") String FSUSER);

    List<intelligencOutModel> getRkList(@Param("code") String code, @Param("tplidt") List<String> tplidt);

    List<StLostocktotals> lkruList(@Param("tp") String tp, @Param("reerpcodelist") List<String> reerpcodelist);
}