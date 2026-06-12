package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.TeamStaff;
import com.example.demo.basic.model.TeamStaffModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TeamStaffMapper extends BaseMapper<TeamStaff> {
    //  班组员工列
    IPage<TeamStaffModel> queryTeamStaffList(Page<TeamStaffModel> page, @Param("basTeamId") String basTeamId, @Param("search") String search);
}
