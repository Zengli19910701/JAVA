package com.example.demo.outsource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.outsource.model.OutsourceInstorageModel;
import com.example.demo.outsource.model.OutsourceModel;
import com.example.demo.technology.entity.BOM;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface OutsourceMapper extends BaseMapper<BOM> {
    List<OutsourceModel> queryOutsource(String versionId);

    List<OutsourceInstorageModel> queryOutsourceInstorage(String orderNo);

}
