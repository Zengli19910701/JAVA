package com.example.demo.djgl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.djgl.entity.Publicity;
import com.example.demo.djgl.model.PublicityModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PublicityService extends IBaseService<Publicity> {
    //  宣传情况文件列表
    IPage<PublicityModel> queryFileList(Page<PublicityModel> page, @Param("searchModel") PublicityModel searchModel);
}
