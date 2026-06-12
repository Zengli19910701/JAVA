package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.mapper.BaseDeptMapper;
import com.example.demo.basic.service.BaseDeptService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaseDeptServiceImpl extends BaseServiceImpl<BaseDeptMapper, BasDepartment> implements BaseDeptService {

    //根据员工档案Id获取二级部门信息
    @Override
    public BasDepartment getDeptInfoByCode(String id) {
        return baseMapper.getDeptInfoByCode(id);
    }

    @Override
    public BasDepartment getDeptInfoByDtCode(String dtcode) {
        return baseMapper.getDeptInfoByDtCode(dtcode);
    }

    @Override
    public BasDepartment getDeptInfoByDtName(String dtname) {
        return baseMapper.getDeptInfoByDtName(dtname);
    }

    @Override
    public List<BasDepartment> getAlldepts() {
        return baseMapper.getAlldepts();
    }
}
