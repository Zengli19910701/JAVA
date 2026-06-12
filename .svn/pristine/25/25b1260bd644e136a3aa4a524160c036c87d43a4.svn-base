package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsBasWcDevice;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.model.ApsBasWcDeviceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApsBasWcDeviceMapper extends BaseMapper<ApsBasWcDevice> {

    //工作中心与设备列表
//    List<CdFm> getBasWorkcendevById(String id);
    List<ApsBasWcDevice> queryCDFM(@Param("id") String id);

//    List<ApsBasDeviceModel> queryBasWorkcendevByid(@Param("id") String id);
    IPage<ApsBasDeviceModel> queryBasWorkcendevStaffList(Page<ApsBasDeviceModel> page,@Param("basTeamId") String basTeamId, String search);
    IPage<ApsBasWcDeviceModel> queryBasWorkcendevList(Page<ApsBasWcDeviceModel> page, @Param("search") String search);

    void insertCDFM(@Param("clcodice") String clcodice, @Param("macodice") String macodice);


//    List<CdFmModel> queryAllWorkcendev(@Param("idList") List<String> idList, @Param("isSelfMade") Integer isSelfMade, @Param("search") String search);


}