package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasTestgrouper;
import com.example.demo.basic.model.BasTestgroupModel;
import com.example.demo.basic.model.BasTestgrouperModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasTestgrouperMapper extends BaseMapper<BasTestgrouper> {
    //检验组人员信息列表
    Page<BasTestgrouperModel> getPeopleByTGID(Page<BasTestgrouperModel> page, @Param("tgid") String tgid);
}
