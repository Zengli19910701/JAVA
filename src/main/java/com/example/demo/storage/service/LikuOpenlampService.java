package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.LikuOpenlamp;
import com.example.demo.storage.entity.StStocktotals;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface LikuOpenlampService extends IBaseService<LikuOpenlamp> {
    int uplk(@Param("idlist") List<String> idlist);

}
