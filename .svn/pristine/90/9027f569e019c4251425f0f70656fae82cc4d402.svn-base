package com.example.demo.production.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuNXinfos;
import com.example.demo.production.mapper.ManuNXinfosMapper;
import com.example.demo.production.model.ManuNXinfosModel;
import com.example.demo.production.service.ManuNXinfosService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManuNXinfosServiceImpl extends BaseServiceImpl<ManuNXinfosMapper,ManuNXinfos> implements ManuNXinfosService {
    @Override
    public List<ManuNXinfosModel> getManuNXinfosList(String nxnum) {
        return baseMapper.getManuNXinfosList(nxnum);
    }

    @Override
    public List<ManuNXinfosModel> getManuNXToERPList(String nxnum) {
        return baseMapper.getManuNXToERPList(nxnum);
    }
}
