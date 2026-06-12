package com.example.demo.technology.service.impl;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.TecTempChanged;
import com.example.demo.technology.mapper.TecTempChangedMapper;
import com.example.demo.technology.service.TecTempChangedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service("tecTempChangedService")
public class TecTempChangedServiceImpl extends BaseServiceImpl<TecTempChangedMapper, TecTempChanged> implements TecTempChangedService {
    @Autowired
    BpmManager bpmManager;

    @Override
    public boolean addTemporaryTecUpdate(TecTempChanged tecTempChanged){
        tecTempChanged.setCreatetime(LocalDateTime.now());
        tecTempChanged.setCreateuser(securityUtils.getCurrentUserId());
        if(!save(tecTempChanged)){
            return false;
        }
        bpmManager.createFlowInstanceByCode(tecTempChanged.getFlowcode(), tecTempChanged.getId());
        return true;
    }

    public List<Map<String,Object>> getFirstDeptname(String userId) {

        return baseMapper.getFirstDeptname(userId);
    }

}
