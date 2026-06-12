package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RDNH426APPEAL;
import com.example.demo.cargoDataAnalysis.model.RDNH426APPEALModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RDNH426APPEALMapper extends BaseMapper<RDNH426APPEAL> {
    IPage<RDNH426APPEALModel> getAppealList(Page<RDNH426APPEALModel> page, String stime, String etime);
}




