package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH421;
import com.example.demo.cargoDataAnalysis.mapper.RdNH421Mapper;
import com.example.demo.cargoDataAnalysis.service.RdNH421S1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH421S1ServiceImpl extends BaseServiceImpl<RdNH421Mapper, RdNH421> implements RdNH421S1Service {
}
