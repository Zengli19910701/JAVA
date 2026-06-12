package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300devOpsPlan;
import com.example.demo.LPG3300.model.Lpg3300devOpsPlanModel;
import org.apache.ibatis.annotations.Mapper;

/**
* @author admin
* @description 针对表【LPG3300DEV_OPS_PLAN】的数据库操作Mapper
* @createDate 2024-07-25 16:29:49
* @Entity com.example.demo.LPG3300.entity.Lpg3300devOpsPlan
*/
@Mapper
public interface Lpg3300devOpsPlanMapper extends BaseMapper<Lpg3300devOpsPlan> {

    IPage<Lpg3300devOpsPlanModel> getList(Page<Lpg3300devOpsPlanModel> page,
                                          String stime,
                                          String etime);
}




