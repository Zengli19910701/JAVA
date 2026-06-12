package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.TecTempChanGxzb;
import com.example.demo.technology.mapper.TecTempChanGxzbMapper;
import com.example.demo.technology.model.TecTempChanGxzbModel;
import com.example.demo.technology.service.TecTempChanGxzbService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TecTempChanGxzbServiceImpl extends BaseServiceImpl<TecTempChanGxzbMapper, TecTempChanGxzb> implements TecTempChanGxzbService {

    public IPage<TecTempChanGxzbModel> getTempChangeGxzbList(Page<TecTempChanGxzbModel> page, String search, String parentid) {
        return baseMapper.getTempChangeGxzbList(page,search,parentid);
    }

}
