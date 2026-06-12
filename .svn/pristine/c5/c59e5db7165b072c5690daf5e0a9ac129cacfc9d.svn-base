package com.example.demo.aps.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.aps.mapper.ApsBasWorkcenterMapper;
import com.example.demo.aps.model.ApsBasWorkcenterModel;
import com.example.demo.aps.service.ApsBasWorkcenterService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApsBasWorkcenterServiceImpl extends BaseServiceImpl<ApsBasWorkcenterMapper, ApsBasWorkcenter> implements ApsBasWorkcenterService {
    public IPage<ApsBasWorkcenterModel> queryBasWorkcenterList(Page<ApsBasWorkcenterModel> page, String search)
    {
        return baseMapper.queryBasWorkcenterList(page,search);
    }

    @Override
    public List<ApsBasWorkcenterModel> getDeptListByAll() {
        return baseMapper.getDeptListByAll();
    }

    @Override
    public List<ApsBasWorkcenterModel> getWCByDeptNo(String deptno) {
        return baseMapper.getWCByDeptNo(deptno);
    }

}
