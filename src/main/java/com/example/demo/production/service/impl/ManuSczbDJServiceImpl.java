package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuSczbDJ;
import com.example.demo.production.mapper.ManuSczbDJMapper;
import com.example.demo.production.model.ManuSczbDJModel;
import com.example.demo.production.service.ManuSczbDJService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManuSczbDJServiceImpl extends BaseServiceImpl<ManuSczbDJMapper, ManuSczbDJ>
        implements ManuSczbDJService {
    @Override
    public IPage<ManuSczbDJModel> getManuSczbDJList(Page<ManuSczbDJModel> page, String search, String deptcode) {
        return baseMapper.getManuSczbDJList(page,search,deptcode);
    }

    @Override
    public List<ManuSczbDJModel> getManuDJQTList(String num) {
        return baseMapper.getManuDJQTList(num);
    }

    @Override
    public String getECardKWByERPcode(String ss) {
        return baseMapper.getECardKWByERPcode(ss);
    }
}
