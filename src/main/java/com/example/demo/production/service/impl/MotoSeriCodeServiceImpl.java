package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.MotoSeriCode;
import com.example.demo.production.mapper.MotoSeriCodeMapper;
import com.example.demo.production.model.MotoSeriCodeModel;
import com.example.demo.production.service.MotoSeriCodeService;
import org.springframework.stereotype.Service;


@Service
public class MotoSeriCodeServiceImpl extends BaseServiceImpl<MotoSeriCodeMapper, MotoSeriCode> implements MotoSeriCodeService {

    public IPage<MotoSeriCodeModel> getMotoSeriCodeList(Page<MotoSeriCodeModel> page, String search) {
        return baseMapper.getMotoSeriCodeList(page, search);
    }

}
