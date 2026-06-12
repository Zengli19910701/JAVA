package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.Assessment;
import com.example.demo.djgl.mapper.AssessmentMapper;
import com.example.demo.djgl.model.AssessmentModel;
import com.example.demo.djgl.service.AssessmentService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class AssessmentServiceImpl extends BaseServiceImpl<AssessmentMapper, Assessment> implements AssessmentService {
    //  考核情况文件列表
    public IPage<AssessmentModel> queryFileList(Page<AssessmentModel> page,AssessmentModel searchModel){
        return baseMapper.queryFileList(page, searchModel);
    }

    //查询组织id
    public Long getOrgId(String orgName,String orgCategory){
        return baseMapper.getOrgId(orgName, orgCategory);
    }
}