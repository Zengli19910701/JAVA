package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.mapper.BasSingleinfoMapper;
import com.example.demo.basic.model.BasSingleinfoModel;
import com.example.demo.basic.service.BasSingleinfoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BasSingleinfoServiceImpl extends BaseServiceImpl<BasSingleinfoMapper, BasSingleinfo> implements BasSingleinfoService {
    //  单件信息列表
    public IPage<BasSingleinfoModel> querySingleinfoList(Page<BasSingleinfoModel> page, String search){
        return baseMapper.querySingleinfoList(page,search);
    }

    @Override
    public List<Map<String, Object>> getCheckListByLaid(String laid) {
        return baseMapper.getCheckListByLaid(laid);
    }

    @Override
    public int getSingleCheckedCount(String laId) {
        return baseMapper.getSingleCheckedCount(laId);
    }
}
