package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.Standardmanual;
import com.example.demo.djgl.mapper.StandardmanualMapper;
import com.example.demo.djgl.model.StandardmanualModel;
import com.example.demo.djgl.service.StandardmanualService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class StandardmanualServiceImpl extends BaseServiceImpl<StandardmanualMapper, Standardmanual> implements StandardmanualService {
    //  标准化手册文件列表
    public IPage<StandardmanualModel> queryFileList(Page<StandardmanualModel> page, StandardmanualModel searchModel){
        return baseMapper.queryFileList(page, searchModel);
    }
    //添加标准化手册文件类别
    public void insertFilelb(String remark,long fileId,String manualCategory){
        baseMapper.insertFilelb(remark, fileId, manualCategory);
    }
    //删除标准化手册文件类别
    public void deleteFilelb(long fileId){
        baseMapper.deleteFilelb(fileId);
    }
}
