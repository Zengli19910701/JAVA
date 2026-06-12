package com.example.demo.djgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.djgl.entity.Assessment;
import com.example.demo.djgl.model.AssessmentModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AssessmentMapper extends BaseMapper<Assessment> {
    //  考核情况文件列表
    IPage<AssessmentModel> queryFileList(Page<AssessmentModel> page, @Param("searchModel") AssessmentModel searchModel);

    //查询组织id
    Long getOrgId(@Param("orgName") String orgName,@Param("orgCategory") String orgCategory);
}