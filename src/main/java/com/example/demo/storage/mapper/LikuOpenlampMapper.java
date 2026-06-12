package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.LikuOpenlamp;
import com.example.demo.storage.entity.StStocktotals;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LikuOpenlampMapper extends BaseMapper<LikuOpenlamp> {
    int uplk(@Param("idlist") List<String> idlist);

}
