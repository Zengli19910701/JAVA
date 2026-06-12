package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuPG;
import com.example.demo.production.mapper.ManuPGMapper;
import com.example.demo.production.model.ManuPGModel;
import com.example.demo.production.service.ManuPGService;
import org.springframework.stereotype.Service;

@Service
public class ManuPGServiceImpl extends BaseServiceImpl<ManuPGMapper, ManuPG> implements ManuPGService {
    @Override
    public IPage<ManuPGModel> getManuPGByUserList(Page<ManuPGModel> page, String search,String dept) {
        return baseMapper.getManuPGByUserList(page,search,dept);
    }

    @Override
    public IPage<ManuPGModel> getManuPGByDeptList(Page<ManuPGModel> page, String search, String dc) {
        return baseMapper.getManuPGByDeptList(page,search,dc);
    }
}
