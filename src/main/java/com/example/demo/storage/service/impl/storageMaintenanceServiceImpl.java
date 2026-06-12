package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.mapper.storageMaintenanceMapper;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import com.example.demo.storage.service.storageMaintenanceService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class storageMaintenanceServiceImpl extends BaseServiceImpl<storageMaintenanceMapper, storageMaintenance> implements storageMaintenanceService {


    @Override
    public IPage<storageMaintenanceModel> getKWList(Page<storageMaintenanceModel> page, materialSerchModel fsearchModel) {
        return baseMapper.getKWList(page,fsearchModel);
    }
}