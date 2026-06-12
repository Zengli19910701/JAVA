package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.MesDispatchInfo;
import com.example.demo.storage.mapper.MesDispatchInfoMapper;
import com.example.demo.storage.model.MesDispatchInfoModel;
import com.example.demo.storage.model.MesDispatchModel;
import com.example.demo.storage.service.MesDispatchInfoService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesDispatchInfoServiceImpl extends BaseServiceImpl<MesDispatchInfoMapper,
        MesDispatchInfo> implements MesDispatchInfoService {
    @Override
    public IPage<MesDispatchModel> getDispatchInfoByDcList(Page<MesDispatchModel> page, String search, String deptcode) {
        return baseMapper.getDispatchInfoByDcList(page, search, deptcode);
    }

    @Override
    public List<MesDispatchInfoModel> getDispatchByid(@Param("id") String id) {
        return baseMapper.getDispatchByid(id);
    }
}
