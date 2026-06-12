package com.example.demo.safaproduction.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.safaproduction.entity.wxddk;
import com.example.demo.safaproduction.mapper.wxddkMapper;
import com.example.demo.safaproduction.model.wxddkModel;
import com.example.demo.safaproduction.service.wxddkService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class wxddkServiceImpl extends BaseServiceImpl<wxddkMapper, wxddk> implements wxddkService {
    //  月度危险点打卡信息表
    public IPage<wxddkModel> queryWxddkList(Page<wxddkModel> page, wxddkModel searchModel){
        return baseMapper.queryWxddkList(page, searchModel);
    }
    //  导出按条件搜索的所有数据
    public List<wxddkModel> getAlltoExcel(wxddkModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
