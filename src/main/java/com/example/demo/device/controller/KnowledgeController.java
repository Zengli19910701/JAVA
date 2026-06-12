package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.Knowledge;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import com.example.demo.device.service.KnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/knowledge")
public class KnowledgeController extends BaseController {
    @Autowired
    private KnowledgeService knowledgeService;


    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<KnowledgeCategoryTreeModel> list = knowledgeService.queryTree();
        return R.ok().put("list", list);
    }


    //    @AceAuth("获取存货列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        IPage<Knowledge> list = knowledgeService.queryKnowledgeList(params);
        return R.ok().put("page", list);
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Knowledge knowledge = knowledgeService.getById(id);
        return R.ok().put("instance", knowledge);
    }

    //    @AceAuth("保存工序对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Knowledge instance) {
        if (knowledgeService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Knowledge instance) {
        if (knowledgeService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (knowledgeService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}