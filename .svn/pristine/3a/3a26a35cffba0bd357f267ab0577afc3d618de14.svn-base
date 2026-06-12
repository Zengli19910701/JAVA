package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuPG;
import com.example.demo.production.model.ManuPGModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ManuPGMapper  extends BaseMapper<ManuPG> {
    //获取派工人的派工单列表
    IPage<ManuPGModel> getManuPGByUserList(Page<ManuPGModel> page,@Param("search") String search,@Param("uc") String uc);

    //获取本部门的派工单列表
    IPage<ManuPGModel> getManuPGByDeptList(Page<ManuPGModel> page,@Param("search") String search,@Param("dc") String dc);
}
