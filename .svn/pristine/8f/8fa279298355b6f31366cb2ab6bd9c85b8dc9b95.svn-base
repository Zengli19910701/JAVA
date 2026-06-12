package com.example.demo.djgl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.djgl.entity.Assessment;
import com.example.demo.djgl.model.AssessmentModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface AssessmentService extends IBaseService<Assessment> {
    //  考核情况文件列表
    IPage<AssessmentModel> queryFileList(Page<AssessmentModel> page,AssessmentModel searchModel);

    //查询组织id
    Long getOrgId(String orgName,String orgCategory);
}