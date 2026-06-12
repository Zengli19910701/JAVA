package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasWcDevice;
import com.example.demo.basic.model.BasWcDeviceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasWcDeviceMapper extends BaseMapper<BasWcDevice> {
    //  工作中心与设备信息列表
    IPage<BasWcDeviceModel> queryWcDeviceList(Page<BasWcDeviceModel> page, @Param("search") String search);
    //  通过id查找工作中心与设备信息
    List<BasWcDeviceModel> queryWcDeviceByid(@Param("id")String id);

    //通过工作中心编号查找设备信息
    List<BasWcDeviceModel> getDevsByWCNO(Page<BasWcDeviceModel> page, @Param("wcno") String wcno);
}