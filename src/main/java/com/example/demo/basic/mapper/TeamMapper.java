package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.basic.entity.Team;
import com.example.demo.basic.model.TeamIdNameModel;
import com.example.demo.basic.model.TeamModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TeamMapper extends BaseMapper<Team> {

    //  班组信息列表
    IPage<TeamModel> queryTeamList(IPage<?> page, @Param("search") String search);

    List<Map<String, Object>> SelectSFCALWorkteamList();

    List<Map<String, Object>> selectSFWorkteamListDetaill();

    List<TeamIdNameModel> queryTeamIdAndName();

    List<TeamIdNameModel> queryTeamIdAndNameBySectionId(Map<String, Object> map);

    List<Map<String, Object>> SelectWorkteamList();
}
