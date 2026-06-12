package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.SdocList;
import com.example.demo.device.model.SdocListModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SdocListMapper extends BaseMapper<SdocList> {

    //  设备信息列表
    IPage<SdocListModel> queryDeviceList(Page<SdocListModel> page, @Param("sybms") List<String> sybms, @Param("search") String search);
    //  获取一级部门信息
    List<Map<String,Object>> getFirstDeptname(@Param("userId") String userId);

    //  获取设备一级部门
    List<Map<String,Object>> queryDeviceDeptTree();

}
