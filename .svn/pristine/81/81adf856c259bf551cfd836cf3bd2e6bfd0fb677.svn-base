package com.example.demo.equipmentmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.equipmentmanage.entity.zztb;
import com.example.demo.equipmentmanage.model.zztbModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface zztbService extends IBaseService<zztb> {
    //  站长填报的上月工时统计信息
    IPage<zztbModel> queryZZTBList(Page<zztbModel> page,zztbModel search);
}
