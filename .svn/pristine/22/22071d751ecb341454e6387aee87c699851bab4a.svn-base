package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsManuProcess;
import com.example.demo.aps.mapper.ApsManuProcessMapper;
import com.example.demo.aps.model.ApsManuProcessModel;
import com.example.demo.aps.service.ApsManuProcessService;
import org.springframework.stereotype.Service;

@Service
public class ApsManuProcessServiceImpl extends BaseServiceImpl<ApsManuProcessMapper, ApsManuProcess> implements ApsManuProcessService {
    @Override
    public IPage<ApsManuProcessModel> getManuProcessList(Page<ApsManuProcessModel> page, String search,String deptcode) {
        return baseMapper.getManuProcessList(page,search,deptcode);
    }

    @Override
    public ApsManuProcessModel getManuProcessByID(String id) {
        return baseMapper.getManuProcessByID(id);
    }

    @Override
    public IPage<ApsManuProcessModel> getManuProcListByNum(Page<ApsManuProcessModel> page, String search,
                                                        String deptcode, String usernum) {
        return baseMapper.getManuProcListByNum(page,search,deptcode,usernum);
    }

    @Override
    public IPage<ApsManuProcessModel> getManuBomProcessList(Page<ApsManuProcessModel> page, String search,String olCodice) {
        return baseMapper.getManuBomProcessList(page,search,olCodice);
    }
}
