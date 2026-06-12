package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.CourseLzw;
import com.example.demo.trainmanage.mapper.CourseLzwMapper;
import com.example.demo.trainmanage.service.CourseLzwService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class CourseLzwServiceImpl extends BaseServiceImpl<CourseLzwMapper, CourseLzw> implements CourseLzwService {
}
