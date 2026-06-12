package com.example.demo.basic.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.exceptions.MybatisPlusException;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.Team;
import com.example.demo.basic.entity.TeamStaff;
import com.example.demo.basic.model.TeamIdNameModel;
import com.example.demo.basic.model.TeamModel;
import com.example.demo.basic.model.TeamStaffModel;
import com.example.demo.basic.service.TeamService;
import com.example.demo.basic.service.TeamStaffService;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.WipTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/team")
public class TeamController extends BaseController {
    @Autowired
    private TeamService teamService;
    @Autowired
    private TeamStaffService teamStaffService;
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    private SecurityUtils securityUtils;

    /**
     * 班组信息列表
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(name = "current", defaultValue = "1") Integer current,
                  @RequestParam(name = "size", defaultValue = "10") Integer size,
                  @RequestParam(name = "search") String search) {

        Page<TeamModel> page = new Page<>(current, size);
        IPage<TeamModel> pageList = teamService.queryTeamList(page, search);
        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "queryTeamList", method = RequestMethod.GET)
    public R queryTeamList(@RequestParam Map<String, Object> params) {
        List<Team> list = teamService.list(new QueryWrapper<>());
        return R.ok().put("list", list);
    }


    @RequestMapping(value = "queryTeamIdAndName", method = RequestMethod.GET)
    public R queryTeamIdAndName(@RequestParam Map<String, Object> params) {
        List<TeamIdNameModel> list = teamService.queryTeamIdAndName();
        return R.ok().put("list", list);
    }


    @RequestMapping(value = "queryTeamIdAndNameBySectionId", method = RequestMethod.GET)
    public R queryTeamIdAndNameBySectionId(@RequestParam Map<String, Object> params) {
        List<TeamIdNameModel> list = teamService.queryTeamIdAndNameBySectionId(params);
        return R.ok().put("list", list);
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Team team = teamService.getById(id);
        return R.ok().put("instance", team);
    }


    @RequestMapping(value = "queryTeamStaff", method = RequestMethod.GET)
    public R queryTeamStaffList(@RequestParam(name = "current", defaultValue = "1") Integer current,
                                @RequestParam(name = "size", defaultValue = "10") Integer size,
                                @RequestParam(name = "basTeamId") String basTeamId,
                                @RequestParam(name = "search") String search) {

        Page<TeamStaffModel> page = new Page<>(current, size);
        IPage<TeamStaffModel> pageList = teamStaffService.queryTeamStaffList(page, basTeamId, search);
        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "addTeamStaff", method = RequestMethod.POST)
    public R addTeamStaff(@RequestBody JSONObject jsonObject) {
        String basTeamId = jsonObject.getString("basTeamId");
        JSONArray jsonArray = JSONObject.parseArray(String.valueOf(jsonObject.getJSONObject("userList").getJSONArray("0")));
        List<TeamStaff> teamStaffList = new ArrayList<>();
        List<TeamStaff> updateList = new ArrayList<>();
        List<TeamStaff> addList = new ArrayList<>();

        Integer stateFlag = -1;
        String staffName = "";
        for (Object dou : jsonArray) {
            TeamStaff teamStaff = new TeamStaff();
            teamStaff.setBasTeamId(basTeamId);
            teamStaff.setUserId(String.valueOf(JSONObject.parseObject(dou.toString()).get("id")));
            teamStaff.setStaffName(String.valueOf(JSONObject.parseObject(dou.toString()).get("name")));

            List<TeamStaff> teamStaffs = teamStaffService.list(new QueryWrapper<TeamStaff>()
                    .ne("bas_team_id", teamStaff.getBasTeamId())
                    .eq("user_id", teamStaff.getUserId())
                    .eq("hide_flag", 0)
            );
            if (teamStaffs.size() > 0) {
                staffName = teamStaff.getStaffName();
                stateFlag = 0;
                break;
            }

            List<TeamStaff> teamStaffs1 = teamStaffService.list(new QueryWrapper<TeamStaff>()
                    .eq("bas_team_id", teamStaff.getBasTeamId())
                    .eq("user_id", teamStaff.getUserId())
                    .eq("hide_flag", 1)
            );
            if (teamStaffs1.size() > 0) {
                teamStaff.setId(teamStaffs1.get(0).getId());
                teamStaff.setHideFlag(0);
                updateList.add(teamStaff);
            } else {
                addList.add(teamStaff);
            }
        }

        if (stateFlag == 0) {
            return R.error("添加失败 " + " 人员: " + staffName + " 已存在于其他班组");
        } else {
            if (updateList.size() > 0) {
                teamStaffService.updateBatchById(updateList);
            }
            if (addList.size() > 0) {
                teamStaffService.saveBatch(addList);
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }


//        if (teamStaffService.saveBatch(teamStaffList)) {
//            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Team instance) {

        instance.setCreateTime(new Date());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        instance.setCreateUserId(securityUtils.getCurrentUserId());

        if (teamService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Team instance) {
        if (teamService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "updateTeamStaff", method = RequestMethod.PUT)
    public R updateTeamStaff(@RequestBody TeamStaff instance) {
        if (teamStaffService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(value = "staffDelete", method = RequestMethod.DELETE)
    public R staffDelete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<TeamStaff> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        TeamStaff teamStaff = new TeamStaff();
        teamStaff.setHideFlag(1);
        if (teamStaffService.update(teamStaff, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Team> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);


        List<WipTask> list = wipTaskService.list(new QueryWrapper<WipTask>().in("group_id", idList).ne("state", "完成"));

        if (list.size() > 0) {
            return R.error("当前班组尚有任务未执行完成 不可删除");
        } else {
            Team team = new Team();
            team.setDeleteUserId(securityUtils.getCurrentUserId());
            team.setDeleteUserName(securityUtils.getCurrentUser().getRealName());
            team.setDeleteTime(new Date());
            team.setHideFlag(1);

            TeamStaff teamStaff = new TeamStaff();
            teamStaff.setHideFlag(1);
            if (teamService.update(team, wrapper)) {
                teamStaffService.update(teamStaff, new QueryWrapper<TeamStaff>().in("bas_team_id", idList));
                return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        }
    }
}