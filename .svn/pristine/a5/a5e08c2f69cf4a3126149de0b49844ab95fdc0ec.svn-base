package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.LikuOpenlamp;
import com.example.demo.storage.entity.StStocktotals;
import com.example.demo.storage.mapper.LikuOpenlampMapper;
import com.example.demo.storage.mapper.StStocktotalsMapper;
import com.example.demo.storage.service.LikuOpenlampService;
import com.example.demo.storage.service.StStocktotalsService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikuOpenlampServiceImpl extends BaseServiceImpl<LikuOpenlampMapper, LikuOpenlamp> implements LikuOpenlampService {
    @Override
    public int uplk(@Param("idlist") List<String> idlist) {
        return baseMapper.uplk(idlist);
    }

}
