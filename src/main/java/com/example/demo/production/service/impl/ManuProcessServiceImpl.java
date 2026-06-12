package com.example.demo.production.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.mapper.ManuProcessMapper;
import com.example.demo.production.model.ManuApartGYModel;
import com.example.demo.production.model.ManuProcessModel;
import com.example.demo.production.service.ManuProcessService;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class ManuProcessServiceImpl extends BaseServiceImpl<ManuProcessMapper, ManuProcess>
        implements ManuProcessService {
    @Override
    public IPage<ManuProcessModel> getAllManuProcessList(Page<ManuProcessModel> page, JSONObject search, String deptcode) {
        return baseMapper.getAllManuProcessList(page,search,deptcode);
    }

    @Override
    public IPage<ManuProcessModel> getManuProcessList(Page<ManuProcessModel> page, JSONObject search, String deptcode) {
        return baseMapper.getManuProcessList(page,search,deptcode);
    }

    @Override
    public ManuProcessModel getManuProcessByID(String id) {
        return baseMapper.getManuProcessByID(id);
    }

    @Override
    public IPage<ManuProcessModel> getManuProcListByNum(Page<ManuProcessModel> page, JSONObject search,
                                                        String deptcode, String usernum) {
        return baseMapper.getManuProcListByNum(page,search,deptcode,usernum);
    }

    @Override
    public Date getManuProcessByDevnum(String laid,String devnum) {
        return baseMapper.getManuProcessByDevnum(laid,devnum);
    }

    @Override
    public List<ManuApartGYModel> getApartGYByLJ(String olcodice) {
        return baseMapper.getApartGYByLJ(olcodice);
    }

    @Override
    public void rollBackById(String laid) {
        baseMapper.rollBackById(laid);
    }

    @Override
    public void removeTimeById(String laid) {
        baseMapper.removeTimeById(laid);
    }
}
