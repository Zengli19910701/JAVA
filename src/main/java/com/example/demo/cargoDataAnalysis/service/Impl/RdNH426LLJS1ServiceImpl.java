package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426LLJ;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426LLJMapper;
import com.example.demo.cargoDataAnalysis.service.RdNH426LLJS1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH426LLJS1ServiceImpl  extends BaseServiceImpl<RdNH426LLJMapper, RdNH426LLJ> implements RdNH426LLJS1Service {
}
