package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.CheckedInfo;
import com.example.demo.device.model.CheckedInfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CheckedInfoMapper extends BaseMapper<CheckedInfo> {

    //  设备保养信息子表
    IPage<CheckedInfoModel> queryCheckedInfo(Page<CheckedInfoModel> page, @Param("parentID") String parentID, @Param("search") String search);


}