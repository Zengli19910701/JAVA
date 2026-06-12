package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RDNH426APPEAL;
import com.example.demo.cargoDataAnalysis.mapper.RDNH426APPEALMapper;
import com.example.demo.cargoDataAnalysis.model.RDNH426APPEALModel;
import com.example.demo.cargoDataAnalysis.service.RDNH426APPEALService;
import org.springframework.stereotype.Service;


@Service
public class RDNH426APPEALServiceImpl extends ServiceImpl<RDNH426APPEALMapper, RDNH426APPEAL>
    implements RDNH426APPEALService{
    @Override
    public IPage<RDNH426APPEALModel> getAppealList(Page<RDNH426APPEALModel> page, String stime, String etime){
        return baseMapper.getAppealList(page, stime, etime);
    }

}




