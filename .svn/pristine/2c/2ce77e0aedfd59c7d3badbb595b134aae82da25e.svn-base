package com.example.demo.djgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.djgl.entity.Publicity;
import com.example.demo.djgl.model.PublicityModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PublicityMapper extends BaseMapper<Publicity> {
    //  宣传情况文件列表
    IPage<PublicityModel> queryFileList(Page<PublicityModel> page, @Param("searchModel") PublicityModel searchModel);
}
