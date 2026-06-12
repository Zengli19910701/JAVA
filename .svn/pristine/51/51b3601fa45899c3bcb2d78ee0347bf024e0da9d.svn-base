package com.example.demo.production.service.impl;


import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuWXInfos;
import com.example.demo.production.mapper.ManuWXInfosMapper;
import com.example.demo.production.model.ManuWXInfosModel;
import com.example.demo.production.service.ManuWXInfosService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManuWXInfosServiceImpl extends BaseServiceImpl<ManuWXInfosMapper,ManuWXInfos> implements ManuWXInfosService {
    @Override
    public List<ManuWXInfosModel> getManuWXinfosList(String wxnum) {
        return baseMapper.getManuWXinfosList(wxnum);
    }

    @Override
    public List<ManuWXInfosModel> getManuWXToERPList(String wxnum) {
        return baseMapper.getManuWXToERPList(wxnum);
    }
}
