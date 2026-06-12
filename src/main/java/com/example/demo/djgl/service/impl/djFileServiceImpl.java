package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.djFile;
import com.example.demo.djgl.mapper.djFileMapper;
import com.example.demo.djgl.service.djFileService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class djFileServiceImpl extends BaseServiceImpl<djFileMapper, djFile> implements djFileService {
}
