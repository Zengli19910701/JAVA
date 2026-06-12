package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.LocationFile;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.LocationFileModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface LocationFileService extends IBaseService<LocationFile> {

    List<LocationFileModel> queryLocationFile(Map<String,Object> map);
    int totalLocationFile(Map<String,Object> map);

    List<LocationFile> queryLocation(String stStorageId);

    List<StorageRoom> roomShelves();
}
