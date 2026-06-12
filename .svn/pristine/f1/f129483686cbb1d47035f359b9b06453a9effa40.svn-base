package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.TeamStaff;
import com.example.demo.basic.model.TeamStaffModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface TeamStaffService extends IBaseService<TeamStaff> {
    //  班组员工列
    IPage<TeamStaffModel> queryTeamStaffList(Page<TeamStaffModel> page, String basTeamId, String search);
}