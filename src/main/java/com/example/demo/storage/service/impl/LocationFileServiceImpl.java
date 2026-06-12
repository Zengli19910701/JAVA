package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.LocationFile;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.mapper.LocationFileMapper;
import com.example.demo.storage.model.LocationFileModel;
import com.example.demo.storage.service.LocationFileService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class LocationFileServiceImpl extends BaseServiceImpl<LocationFileMapper,LocationFile> implements LocationFileService {

   public List<LocationFileModel> queryLocationFile(Map<String,Object> map){
       return baseMapper.queryLocationFile(map);
   }
   public int totalLocationFile(Map<String,Object> map){
       return baseMapper.totalLocationFile(map);
   }

   public List<LocationFile> queryLocation(String stStorageId){
       return baseMapper.queryLocation(stStorageId);
   }

   public List<StorageRoom> roomShelves(){
       return baseMapper.roomShelves();
   }
}
