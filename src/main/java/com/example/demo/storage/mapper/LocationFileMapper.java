package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.LocationFile;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.LocationFileModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface LocationFileMapper extends BaseMapper<LocationFile> {

    List<LocationFileModel> queryLocationFile(Map<String,Object> map);

    int totalLocationFile(Map<String,Object> map);

    List<LocationFile> queryLocation(String stStorageId);

    List<StorageRoom> roomShelves();
}
