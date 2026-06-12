package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.materialOutModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface storageMaintenanceService extends IBaseService<storageMaintenance> {
    // 库位信息列表
    IPage<storageMaintenanceModel> getKWList(Page<storageMaintenanceModel> page,materialSerchModel fsearchModel);
}