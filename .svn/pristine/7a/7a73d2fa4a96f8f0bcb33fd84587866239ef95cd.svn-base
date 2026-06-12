package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300devAlarmInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author admin
* @description 针对表【LPG3300DEV_ALARM_INFO】的数据库操作Mapper
* @createDate 2024-07-25 09:59:36
* @Entity com.example.demo.LPG3300.entity.Lpg3300devAlarmInfo
*/
@Mapper
public interface Lpg3300devAlarmInfoMapper extends BaseMapper<Lpg3300devAlarmInfo> {
    IPage<Lpg3300devAlarmInfoModel> getSAList(Page<Lpg3300devAlarmInfoModel> page,
                                              @Param("stime")String stime,
                                              @Param("etime")String etime,
                                              @Param("devname")String devname);
    IPage<Lpg3300devAlarmInfoModel> getMAList(Page<Lpg3300devAlarmInfoModel> page,
                                              @Param("stime")String stime,
                                              @Param("etime")String etime);
}




