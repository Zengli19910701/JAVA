package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IMessage;
import com.example.demo.production.model.WipProblemModel;
import com.example.demo.production.service.WipProblemService;
import com.example.demo.station.entity.WipProblem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/wipProblem")
public class WipProblemController extends BaseController {
    @Autowired
    private WipProblemService wipProblemService;
    @Autowired
    private IMessage iMessage;

    //    @AceAuth("问题反馈列表")
    @RequestMapping(value = "queryProblemList", method = RequestMethod.GET)
    public R queryProblemList(@RequestParam(value = "current",defaultValue = "1") Integer current,
                              @RequestParam(value = "size",defaultValue = "10") Integer size,
                              @RequestParam(value = "stateFlag") String stateFlag,
                              @RequestParam(value = "search") String search) {

        Page<WipProblemModel> page = new Page<>(current,size);
        IPage<WipProblemModel> pageList = wipProblemService.queryProblemList(page,stateFlag,search);
        return R.ok().put("page", pageList);
    }


    //    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        WipProblem wipProblem = wipProblemService.getById(id);
        return R.ok().put("instance", wipProblem);
    }

    /**
     * 问题反馈
     * @param instance
     * @return
     */

    @Transactional
    @RequestMapping(value = "/problemFeedBack",method = RequestMethod.PUT)
    public R problemFeedBack(@RequestBody WipProblem instance) {
        instance.setCloseFlag(1);
        instance.setHandleTime(new Date());
        wipProblemService.updateById(instance);
        List<String> receivers = new ArrayList<>();
        receivers.add(instance.getHandlerId());

        Map<String, Object> data = new HashMap<>();
        data.put("message", instance.getTreatmentOpinion());
        data.put("handlerName", instance.getHandlerName());
        iMessage.sendMessage(receivers,"sc_problem_feedback","sc_problem_feedback",data);
        return R.ok();
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody WipProblem instance) {
        if (wipProblemService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }



}