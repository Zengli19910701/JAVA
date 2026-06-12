package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IOrg;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.entity.WipTaskUser;
import com.example.demo.production.model.WipTaskModel;
import com.example.demo.production.service.WipTaskService;
import com.example.demo.production.service.WipTaskUserService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/wipTask")
public class WipTaskController extends BaseController {
    @Autowired
    private WipTaskService wipTaskService;
    @Autowired
    protected SecurityUtils securityUtils;
    @Autowired
    private IOrg iOrg;
    @Autowired
    private IUser iUser;
    @Autowired
    private WipTaskUserService wipTaskUserService;

    /**
     * 务派工列表
     *
     * @param current
     * @param size
     * @param startDate
     * @param endDate
     * @param dispatchFlag
     * @param search
     * @return
     */
    @RequestMapping(value = "/teamTask", method = RequestMethod.GET)
    public R queryTeamTaskList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "10") Integer size,
                              @RequestParam(value = "startDate", required = false) String startDate,
                              @RequestParam(value = "endDate", required = false) String endDate,
                              @RequestParam(value = "dispatchFlag") String dispatchFlag,
                              @RequestParam(value = "search") String search) {

        Page<WipTaskModel> page = new Page<>(current, size);
        String depId = iOrg.getEntityDeptByUserId(securityUtils.getCurrentUserId()).getId();
        IPage<WipTaskModel> pageList = wipTaskService.queryWipTaskList(page, startDate, endDate, depId, dispatchFlag, search);
        for (WipTaskModel dou : pageList.getRecords()) {
            List<String> uNameList = new ArrayList<>();
            List<WipTaskUser> wipTaskUsers = wipTaskUserService.list(
                    new QueryWrapper<WipTaskUser>()
                            .eq("wip_task_id", dou.getId()));
            for (WipTaskUser asa : wipTaskUsers) {
                uNameList.add(iUser.getUserById(asa.getUserId()).getRealName());
            }
            dou.setUserNameList(uNameList);
        }
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/queryDepUserList", method = RequestMethod.GET)
    public R queryDepUserList() {
        List<SysUserDO> userList = iUser.getUsersByDepId(iOrg.getEntityDeptByUserId(securityUtils.getCurrentUserId()).getId());
        return R.ok().put("list", userList);
    }


    /**
     * 班组任务
     *
     * @param current
     * @param size
     * @param startDate
     * @param endDate
     * @param teamId
     * @param state
     * @param taskState
     * @param search
     * @return
     */
    @RequestMapping(value = "/wipTask", method = RequestMethod.GET)
    public R queryAllTaskList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                               @RequestParam(value = "size", defaultValue = "10") Integer size,
                               @RequestParam(value = "startDate", required = false) String startDate,
                               @RequestParam(value = "endDate", required = false) String endDate,
                               @RequestParam(value = "teamId") String teamId,
                               @RequestParam(value = "state") String state,
                               @RequestParam(value = "taskState") String taskState,
                               @RequestParam(value = "search") String search) {

        Page<WipTaskModel> page = new Page<>(current, size);
        IPage<WipTaskModel> pageList = wipTaskService.queryAllList(page, startDate, endDate, teamId, state, taskState, search);
        for (WipTaskModel dou : pageList.getRecords()) {
            List<String> userNameList = new ArrayList<>();
            List<WipTaskUser> wipTaskUsers = wipTaskUserService.list(
                    new QueryWrapper<WipTaskUser>()
                            .eq("wip_task_id", dou.getId())
            );
            for (WipTaskUser asa : wipTaskUsers) {
                userNameList.add(iUser.getUserById(asa.getUserId()).getRealName());
            }
            dou.setUserNameList(userNameList);
        }

        return R.ok().put("page", pageList);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody WipTask instance) {
        if (wipTaskService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    @RequestMapping(value = "dispatch",method = RequestMethod.PUT)
    public R dispatch(@RequestParam("id") String id ,@RequestParam("userIds") String userIds)  {
        WipTask wipTask = wipTaskService.getById(id);
        if (wipTask.getState().equals("派工")) {
            wipTask.setState("准备");
            wipTask.setDispatchFlag(1);
            List<WipTaskUser> wipTaskUsers = new ArrayList<>();
            for (String dou : Arrays.asList(userIds.split(","))) {
                WipTaskUser wipTaskUser = new WipTaskUser();
                wipTaskUser.setWipTaskId(id);
                wipTaskUser.setUserId(dou);
                wipTaskUsers.add(wipTaskUser);
            }
            wipTaskUserService.remove(new QueryWrapper<WipTaskUser>()
                    .eq("wip_task_id", id)
            );
            wipTaskUserService.saveBatch(wipTaskUsers);
            wipTaskService.updateById(wipTask);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "queryDepList", method = RequestMethod.GET)
    public R queryDepList() {
//        iOrg.get
        return R.ok();
    }
    @RequestMapping(value = "cancel",method = RequestMethod.PUT)
    public R cancel(@RequestBody WipTask instance) {
        WipTask wipTask = wipTaskService.getById(instance.getId());
        if (wipTask.getState().equals("准备")) {
            wipTask.setState("派工");
            wipTask.setDispatchFlag(0);
            wipTaskService.updateById(wipTask);
            wipTaskUserService.remove(new QueryWrapper<WipTaskUser>()
                    .eq("wip_task_id", instance.getId()));
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error("更新失败，在产任务不可撤销派工！");
    }


}