package com.example.demo.equipmentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.equipmentmanage.entity.zztb;
import com.example.demo.equipmentmanage.model.zztbModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface zztbMapper extends BaseMapper<zztb> {
    //  站长填报的上月工时统计信息
    IPage<zztbModel> queryZZTBList(Page<zztbModel> page, @Param("searchModel") zztbModel search);
}
