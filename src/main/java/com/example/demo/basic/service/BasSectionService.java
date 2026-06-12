package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasSection;
import com.example.demo.basic.model.BasSectionModel;
import com.example.demo.basic.model.SectionIdNameModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasSectionService extends IBaseService<BasSection> {

    IPage<BasSectionModel> querySectionList(IPage<BasSectionModel> page, String search);

    List<SectionIdNameModel> querySectionIdAndName();

    }