package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.CtwojdHead;
import com.example.demo.device.entity.CtwojdInfo;
import com.example.demo.device.model.CtwojdHeadModel;
import com.example.demo.device.model.CtwojdInfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CtwojdInfoMapper extends BaseMapper<CtwojdInfo> {

    //  设备二级保养精度检验-明细
    IPage<CtwojdInfoModel> queryCtwojdInfo(Page<CtwojdInfoModel> page, @Param("parentID") String parentID, @Param("search") String search);

}
