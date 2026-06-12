package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.mapper.InStorageMapper;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage.service.InStorageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class InStorageServiceImpl extends BaseServiceImpl<InStorageMapper, InStorage> implements InStorageService {
    public List<InStorageModel> queryInStorageList(Map<String, Object> map) {
        return baseMapper.queryInStorageList(map);
    }

    public int totalInStorage(Map<String, Object> map) {
        return baseMapper.totalInStorage(map);
    }

    public List<StorageRoom> queryRoomIdAndName() {
        return baseMapper.queryRoomIdAndName();
    }

    public StorageRoom findRoomIdAndNameById(String roomId) {
        return baseMapper.findRoomIdAndNameById(roomId);
    }

    public List<InStorageDetailModel> queryInStorageDetailByInStorageId(String inStorageId) {
        return baseMapper.queryInStorageDetailByInStorageId(inStorageId);
    }
//    public List<InStorage> selectInstorageNo (){
//        return baseMapper.selectInstorageNo();
//    }

}