package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWA;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426YWAMapper;
import com.example.demo.cargoDataAnalysis.service.RdNH426YWAS1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH426YWAS1ServiceImpl extends BaseServiceImpl<RdNH426YWAMapper, RdNH426YWA> implements RdNH426YWAS1Service {
}
