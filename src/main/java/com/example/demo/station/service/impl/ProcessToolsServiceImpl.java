package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ProcessTools;
import com.example.demo.production.mapper.ProcessToolsMapper;
import com.example.demo.production.model.ProcessToolsModel;
import com.example.demo.production.service.ProcessToolsService;
import org.springframework.stereotype.Service;

@Service
public class ProcessToolsServiceImpl extends BaseServiceImpl<ProcessToolsMapper, ProcessTools>
        implements ProcessToolsService {
    @Override
    public IPage<ProcessToolsModel> getToolsListBySmId(Page<ProcessToolsModel> page, String smid) {
        return baseMapper.getToolsListBySmId(page,smid);
    }
}
