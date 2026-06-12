package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StAgvcalled;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.model.agvcallModel;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface intelligenceWareoutMapper extends BaseMapper<StAgvPosition> {

    List<intelligencOutModel> getList(@Param("searchModel") mmSerchModel searchModel);

    List<Map<String, Object>> getAGVPosition();

    String selectFSUsern(@Param("FSUSER") String FSUSER);

    List<intelligencOutModel> getRkList(@Param("code") String code, @Param("tplidt") List<String> tplidt);

    List<StLostocktotals> lkruList(@Param("tp") String tp, @Param("reerpcodelist") List<String> reerpcodelist);


}
