package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface InStorageMapper extends BaseMapper<InStorage> {
    List<InStorageModel> queryInStorageList(Map<String, Object> map);

    int totalInStorage(Map<String, Object> map);

    List<StorageRoom>  queryRoomIdAndName();

    StorageRoom findRoomIdAndNameById(String roomId);



    List<InStorageDetailModel> queryInStorageDetailByInStorageId(String inStorageId);

//    List<InStorage> selectInstorageNo ();
}
