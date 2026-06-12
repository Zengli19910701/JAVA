package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.Publicity;
import com.example.demo.djgl.mapper.PublicityMapper;
import com.example.demo.djgl.model.PublicityModel;
import com.example.demo.djgl.service.PublicityService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class PublicityServiceImpl extends BaseServiceImpl<PublicityMapper, Publicity> implements PublicityService {
    //  宣传情况文件列表
    public IPage<PublicityModel> queryFileList(Page<PublicityModel> page, @Param("searchModel") PublicityModel searchModel){
        return baseMapper.queryFileList(page, searchModel);
    }
}
