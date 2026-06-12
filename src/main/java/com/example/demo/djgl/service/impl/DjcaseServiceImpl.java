package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.Djcase;
import com.example.demo.djgl.mapper.DjcaseMapper;
import com.example.demo.djgl.model.DjcaseModel;
import com.example.demo.djgl.service.DjcaseService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class DjcaseServiceImpl extends BaseServiceImpl<DjcaseMapper, Djcase> implements DjcaseService {
    //  党建案例文件列表
    public IPage<DjcaseModel> queryDJcaseList(Page<DjcaseModel> page, DjcaseModel searchModel){
        return baseMapper.queryDJcaseList(page, searchModel);
    }
}
