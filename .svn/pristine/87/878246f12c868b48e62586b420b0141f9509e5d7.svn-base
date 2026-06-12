package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.TeamStaff;
import com.example.demo.basic.mapper.TeamStaffMapper;
import com.example.demo.basic.model.TeamStaffModel;
import com.example.demo.basic.service.TeamStaffService;
import org.springframework.stereotype.Service;

@Service
public class TeamStaffServiceImpl extends BaseServiceImpl<TeamStaffMapper, TeamStaff> implements TeamStaffService {
    //  工序信息列表
    public IPage<TeamStaffModel> queryTeamStaffList(Page<TeamStaffModel> page, String basTeamId, String search) {
        return baseMapper.queryTeamStaffList(page, basTeamId, search);
    }
}