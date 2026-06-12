package com.example.demo.BC7500.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.BC7500.entity.Bc7500Zydjp21;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Bc7500Zydjp21Mapper extends BaseMapper<Bc7500Zydjp21> {

    IPage<Bc7500Zydjp21> getHistoryList(Page<Bc7500Zydjp21> page, String stime, String etime);
}




