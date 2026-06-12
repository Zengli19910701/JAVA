package com.example.demo.basic.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasWorkcenter;
import com.example.demo.basic.mapper.BasWorkcenterMapper;
import com.example.demo.basic.model.BasWorkcenterModel;
import com.example.demo.basic.service.BasWorkcenterService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasWorkcenterServiceImpl extends BaseServiceImpl<BasWorkcenterMapper, BasWorkcenter> implements BasWorkcenterService {
    public IPage<BasWorkcenterModel> queryBasWorkcenterList(Page<BasWorkcenterModel> page, String search)
    {
        return baseMapper.queryBasWorkcenterList(page,search);
    }

    @Override
    public List<BasWorkcenterModel> getDeptListByAll() {
        return baseMapper.getDeptListByAll();
    }

    @Override
    public List<BasWorkcenterModel> getWCByDeptNo(String deptno) {
        return baseMapper.getWCByDeptNo(deptno);
    }

    public IPage<BasWorkcenterModel> queryCheckDeviceList(Page<BasWorkcenterModel> page, String basdevnum, String search) {
        return baseMapper.queryCheckDeviceList(page, basdevnum, search);

}}
