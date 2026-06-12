package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH419;
import com.example.demo.cargoDataAnalysis.mapper.RdNH419Mapper;
import com.example.demo.cargoDataAnalysis.service.RdNH419S1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH419S1ServiceImpl extends BaseServiceImpl<RdNH419Mapper, RdNH419> implements RdNH419S1Service {
}
