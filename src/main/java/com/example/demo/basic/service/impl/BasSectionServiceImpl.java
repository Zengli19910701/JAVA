package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasSection;
import com.example.demo.basic.mapper.BasSectionMapper;
import com.example.demo.basic.model.BasSectionModel;
import com.example.demo.basic.model.SectionIdNameModel;
import com.example.demo.basic.service.BasSectionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasSectionServiceImpl extends BaseServiceImpl<BasSectionMapper, BasSection> implements BasSectionService {

    public IPage<BasSectionModel> querySectionList(IPage<BasSectionModel> page, String search){
        return baseMapper.querySectionList(page, search);
    }


    public List<SectionIdNameModel> querySectionIdAndName() {
        return baseMapper.querySectionIdAndName();
    }
}