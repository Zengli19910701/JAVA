package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.Team;
import com.example.demo.basic.model.TeamIdNameModel;
import com.example.demo.basic.model.TeamModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface TeamService extends IBaseService<Team> {
    //  班组信息列表
    IPage<TeamModel> queryTeamList(IPage<?> page,String search);
    List<Map<String,Object>> selectSFWorkteamListDetaill();
    List<TeamIdNameModel> queryTeamIdAndName();
    List<TeamIdNameModel> queryTeamIdAndNameBySectionId(Map<String, Object> map);

    List<Map<String,Object>> SelectSFCALWorkteamList();
    List<Map<String,Object>> SelectWorkteamList();
}