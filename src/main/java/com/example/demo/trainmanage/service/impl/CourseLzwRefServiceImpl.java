package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.CourseLzwRef;
import com.example.demo.trainmanage.mapper.CourseLzwRefMapper;
import com.example.demo.trainmanage.service.CourseLzwRefService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class CourseLzwRefServiceImpl extends BaseServiceImpl<CourseLzwRefMapper, CourseLzwRef> implements CourseLzwRefService {
}
