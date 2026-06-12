package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.pojo.domain.OrgOrganizationDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IOrg;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.basic.service.BasRouteDetailService;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.service.TechnologyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/basProcess")
public class BasProcessController extends BaseController {
    @Autowired
    private BasProcessService basProcessService;
    @Autowired
    BasRouteDetailService basRouteDetailService;
    @Autowired
    TechnologyService technologyService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    EncodingRuleService encodingRuleService;

    //    @AceAuth("获取工序列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<BasProcessModel> page = new Page<>(current, size);
        IPage<BasProcessModel> pageList = basProcessService.queryBasProcessList(page, search);
        return R.ok().put("page", pageList);
    }

    //        @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasProcess basProcess = basProcessService.getById(id);
        return R.ok().put("instance", basProcess);
    }

    @RequestMapping(value = "/getNextProcessNo", method = RequestMethod.GET)
    public R getNextCode() {
        BasProcess basProcess = basProcessService.getOne(new QueryWrapper<BasProcess>().orderByDesc("fnumber"));
        if (basProcess == null) {
            return R.ok().put("processNo", "01001");
        } else {
            return R.ok().put("processNo", "0"+(String.format("%06d", Integer.parseInt(basProcess.getFnumber().substring(1, 4))+1)));
        }
    }

    //    @AceAuth("保存工序对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasProcess instance) {

        List<Object> basProcesses = basProcessService.listObjs(new QueryWrapper<BasProcess>().eq("process_no", instance.getFnumber()));
        if (basProcesses.size() > 0) {
            return R.error("工序编码已存在 不可重复使用");
        } else {
            if (basProcessService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("保存成功"));
            }
            return R.error(InternationUtils.getInternationalMsg("保存失败"));
        }
    }

    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasProcess instance) {
        if (basProcessService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasProcess> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasProcess basProcess = new BasProcess();
        basProcess.setHideflag(1);
        if (basProcessService.update(basProcess, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}