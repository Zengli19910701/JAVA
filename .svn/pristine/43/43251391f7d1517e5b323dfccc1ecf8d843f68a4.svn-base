package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuPGInfos;
import com.example.demo.production.mapper.ManuPGInfosMapper;
import com.example.demo.production.model.ManuPGInfosModel;
import com.example.demo.production.service.ManuPGInfosService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManuPGInfosServiceImpl extends BaseServiceImpl<ManuPGInfosMapper, ManuPGInfos> implements ManuPGInfosService {
    @Override
    public IPage<ManuPGInfosModel> getManuPGInfos(Page<ManuPGInfosModel> page, String num) {
        return baseMapper.getManuPGInfos(page,num);
    }

    @Override
    public List<ManuPGInfosModel> getPGInfosByNum(String num) {
        return baseMapper.getPGInfosByNum(num);
    }
}
