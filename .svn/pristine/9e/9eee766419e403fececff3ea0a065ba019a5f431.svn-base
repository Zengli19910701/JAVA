package com.example.demo.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.device.entity.Device;
import com.example.demo.device.model.DeviceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {
    List<Map<String, Object>> SelectSFEquipmentList();

    //  设备信息列表
    IPage<DeviceModel> queryDeviceList(Page<DeviceModel> page, @Param("categoryId") String categoryId, @Param("typeId") String typeId, @Param("search") String search);

    List<Map<String, Object>> SelectEquipmentList();
}
