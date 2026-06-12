package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ProcCheck;
import com.example.demo.production.mapper.ProcCheckMapper;
import com.example.demo.production.model.ProcCheckModel;
import com.example.demo.production.service.ProcCheckService;
import org.springframework.stereotype.Service;



@Service
public class ProcCheckServiceImpl extends BaseServiceImpl<ProcCheckMapper, ProcCheck> implements ProcCheckService {


    public IPage<ProcCheckModel> getProcCheckList(Page<ProcCheckModel> page, String batchNumber, String procName, String search) {
        return baseMapper.getProcCheckList(page, batchNumber, procName, search);
    }

}
