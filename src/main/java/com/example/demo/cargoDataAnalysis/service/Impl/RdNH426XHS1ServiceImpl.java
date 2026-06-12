package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426XH;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426XHMapper;
import com.example.demo.cargoDataAnalysis.service.RdNH426XHS1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH426XHS1ServiceImpl extends BaseServiceImpl<RdNH426XHMapper, RdNH426XH> implements RdNH426XHS1Service {
}
