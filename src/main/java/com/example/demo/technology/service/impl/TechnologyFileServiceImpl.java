package com.example.demo.technology.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.TechnologyFile;
import com.example.demo.technology.mapper.TechnologyFileMapper;
import com.example.demo.technology.service.ITechnologyFileService;
import org.springframework.stereotype.Service;


@Service
public class TechnologyFileServiceImpl extends BaseServiceImpl<TechnologyFileMapper, TechnologyFile> implements ITechnologyFileService {
}
