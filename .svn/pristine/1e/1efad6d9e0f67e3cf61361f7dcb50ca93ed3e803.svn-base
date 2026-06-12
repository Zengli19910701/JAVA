package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.Team;
import com.example.demo.basic.mapper.TeamMapper;
import com.example.demo.basic.model.TeamIdNameModel;
import com.example.demo.basic.model.TeamModel;
import com.example.demo.basic.service.TeamService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TeamServiceImpl extends BaseServiceImpl<TeamMapper, Team> implements TeamService {

    public IPage<TeamModel> queryTeamList(IPage<?> page, String search) {
        return baseMapper.queryTeamList(page,search);
    }


    @Override
    public List<Map<String, Object>> selectSFWorkteamListDetaill() {
        return baseMapper.selectSFWorkteamListDetaill();
    }


    public List<TeamIdNameModel> queryTeamIdAndName() {
        return baseMapper.queryTeamIdAndName();
    }

    public List<TeamIdNameModel> queryTeamIdAndNameBySectionId(Map<String, Object> map) {
        return baseMapper.queryTeamIdAndNameBySectionId(map);
    }



    @Override
    public List<Map<String, Object>> SelectSFCALWorkteamList() {
        return baseMapper.SelectSFCALWorkteamList();
    }

    @Override
    public List<Map<String, Object>> SelectWorkteamList() {
        return baseMapper.SelectWorkteamList();
    }

}