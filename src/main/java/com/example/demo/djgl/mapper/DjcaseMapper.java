package com.example.demo.djgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.djgl.entity.Djcase;
import com.example.demo.djgl.model.DjcaseModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DjcaseMapper extends BaseMapper<Djcase> {
    //  党建案例文件列表
    IPage<DjcaseModel> queryDJcaseList(Page<DjcaseModel> page, @Param("searchModel") DjcaseModel searchModel);
}
