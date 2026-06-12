package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.Offer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OfferMapper extends BaseMapper<Offer> {
}
