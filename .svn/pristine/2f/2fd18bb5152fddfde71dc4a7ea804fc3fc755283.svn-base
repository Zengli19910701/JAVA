package com.example.demo.abnormal.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.abnormal.entity.AbnReceive;
import com.example.demo.abnormal.mapper.AbnReceiveMapper;
import com.example.demo.abnormal.model.AbnReceiveModel;
import com.example.demo.abnormal.service.AbnReceiveService;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class AbnReceiveServiceImpl extends BaseServiceImpl<AbnReceiveMapper, AbnReceive> implements AbnReceiveService {

    public IPage<AbnReceiveModel> queryAbnReceiveList(Page<AbnReceiveModel> page, AbnReceiveModel search) {
        return baseMapper.queryAbnReceiveList(page,search);
    }

    public Boolean updateExceById(Map<String,String> param) {
        return baseMapper.updateExceById(param);
    }

}