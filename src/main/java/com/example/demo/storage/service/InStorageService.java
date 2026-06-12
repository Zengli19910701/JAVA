package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.model.CheckItemModel;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface InStorageService extends IBaseService<InStorage> {
    //InStorage 的列表
    List<InStorageModel> queryInStorageList(Map<String, Object> map);
    int totalInStorage(Map<String, Object> map);

    // 列出所有的仓库名称 用于前端下拉框
    List<StorageRoom> queryRoomIdAndName();
    // 通过ID查询出当前仓库的ID 和名称
    StorageRoom findRoomIdAndNameById(String roomId);

    // 通过入库单 ID  查询 入库单详情
    List<InStorageDetailModel> queryInStorageDetailByInStorageId(String inStorageId);

//    List<InStorage> selectInstorageNo ();

}