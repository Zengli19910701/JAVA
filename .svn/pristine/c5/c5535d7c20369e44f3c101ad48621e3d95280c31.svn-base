package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.storageMaintenanceModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.model.materialSerchModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface storageMaintenanceMapper extends BaseMapper<storageMaintenance> {

    // 库位信息列表
    IPage<storageMaintenanceModel> getKWList(Page<storageMaintenanceModel> page,
                                                   @Param("fsearchModel") materialSerchModel fsearchModel);


}
