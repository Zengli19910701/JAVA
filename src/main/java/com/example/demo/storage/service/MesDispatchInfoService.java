package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.MesDispatchInfo;
import com.example.demo.storage.model.MesDispatchInfoModel;
import com.example.demo.storage.model.MesDispatchModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface MesDispatchInfoService extends IBaseService<MesDispatchInfo> {
    //获取配送任务详细列表
    IPage<MesDispatchModel> getDispatchInfoByDcList(Page<MesDispatchModel> page, String search, String deptcode);

    List<MesDispatchInfoModel> getDispatchByid(@Param("id") String id);
}
