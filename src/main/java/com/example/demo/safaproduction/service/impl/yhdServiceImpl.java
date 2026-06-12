package com.example.demo.safaproduction.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.safaproduction.entity.yhd;
import com.example.demo.safaproduction.mapper.yhdMapper;
import com.example.demo.safaproduction.model.yhdModel;
import com.example.demo.safaproduction.service.yhdService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class yhdServiceImpl extends BaseServiceImpl<yhdMapper, yhd> implements yhdService {
    //  月度隐患点信息表
    public IPage<yhdModel> queryYhdList(Page<yhdModel> page, yhdModel searchModel){
        return baseMapper.queryYhdList(page, searchModel);
    }
    //  导出按条件搜索的所有数据
    public List<yhdModel> getAlltoExcel(yhdModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
    //  导出按条件搜索的无照片的所有数据
    public List<yhdModel> getWZPtoExcel(yhdModel searchModel){
        return baseMapper.getWZPtoExcel(searchModel);
    }
}
