package com.example.demo.abnormal.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.abnormal.entity.AbnPersonlist;
import com.example.demo.abnormal.mapper.AbnPersonlistMapper;
import com.example.demo.abnormal.model.AbnPersonlistModel;
import com.example.demo.abnormal.service.AbnPersonlistService;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class AbnPersonlistServiceImpl extends BaseServiceImpl<AbnPersonlistMapper, AbnPersonlist> implements AbnPersonlistService{
    public IPage<AbnPersonlistModel> queryAbnPersonlistList(Page<AbnPersonlistModel> page, AbnPersonlistModel search) {
        return baseMapper.queryAbnPersonlistList(page,search);
    }

    public Boolean updateExceById(Map<String,String> param) {
        return baseMapper.updateExceById(param);
    }

}
