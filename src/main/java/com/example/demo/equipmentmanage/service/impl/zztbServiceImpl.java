package com.example.demo.equipmentmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.equipmentmanage.entity.zztb;
import com.example.demo.equipmentmanage.mapper.zztbMapper;
import com.example.demo.equipmentmanage.model.zztbModel;
import com.example.demo.equipmentmanage.service.zztbService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class zztbServiceImpl extends BaseServiceImpl<zztbMapper, zztb> implements zztbService {
    //  站长填报的上月工时统计信息
    public IPage<zztbModel> queryZZTBList(Page<zztbModel> page, zztbModel search){
        return baseMapper.queryZZTBList(page, search);
    }
}
