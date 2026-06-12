package com.example.demo.BC7500.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.BC7500.entity.Bc7500DevOpsPlan;
import com.example.demo.BC7500.model.Bc7500DevOpsPlanModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Bc7500DevOpsPlanMapper extends BaseMapper<Bc7500DevOpsPlan> {

    IPage<Bc7500DevOpsPlanModel> getList(Page<Bc7500DevOpsPlanModel> page, String stime, String etime);
}




