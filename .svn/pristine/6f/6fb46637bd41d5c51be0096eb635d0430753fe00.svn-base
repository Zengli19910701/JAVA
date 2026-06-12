package com.example.demo.dataAnalysis.service.Impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.dataAnalysis.entity.ZDmodel;
import com.example.demo.dataAnalysis.mapper.ZDModelMapper;
import com.example.demo.dataAnalysis.model.ZDModel;
import com.example.demo.dataAnalysis.service.ZDModelService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZDModelServiceImpl extends BaseServiceImpl<ZDModelMapper, ZDmodel> implements ZDModelService
{
    @Override
    public List<ZDModel> getModelByshipID(String shipid)
    {
        List<ZDModel> zdList = baseMapper.getModelByshipID(shipid);
        return zdList;
    }
}
