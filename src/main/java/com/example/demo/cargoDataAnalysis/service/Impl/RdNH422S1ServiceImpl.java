package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH422;
import com.example.demo.cargoDataAnalysis.mapper.RdNH422Mapper;
import com.example.demo.cargoDataAnalysis.service.RdNH422S1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH422S1ServiceImpl extends BaseServiceImpl<RdNH422Mapper, RdNH422> implements RdNH422S1Service {
}
