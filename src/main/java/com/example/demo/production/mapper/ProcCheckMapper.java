package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.model.ProcCheckModel;
import com.example.demo.production.entity.ProcCheck;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface ProcCheckMapper extends BaseMapper<ProcCheck> {

    IPage<ProcCheckModel> getProcCheckList(Page<ProcCheckModel> page,
                                                 @Param("batchNumber") String batchNumber,
                                                 @Param("procName") String procName,
                                                 @Param("search") String search);


}
