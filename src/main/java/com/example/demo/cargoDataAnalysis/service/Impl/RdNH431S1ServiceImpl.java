package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH431;
import com.example.demo.cargoDataAnalysis.mapper.RdNH431Mapper;
import com.example.demo.cargoDataAnalysis.service.RdNH431S1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH431S1ServiceImpl  extends BaseServiceImpl<RdNH431Mapper, RdNH431> implements RdNH431S1Service {
}
