package com.example.demo.device.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.KnowledgeCategory;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import com.example.demo.device.service.KnowledgeCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/knowledgeCategory")
public class KnowledgeCategoryController extends BaseController {
    @Autowired
    private KnowledgeCategoryService knowledgeCategoryService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<KnowledgeCategoryTreeModel> list = knowledgeCategoryService.queryTree();
        return R.ok().put("list", list);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        KnowledgeCategory knowledgeCategory = knowledgeCategoryService.getById(id);
        return R.ok().put("instance", knowledgeCategory);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody KnowledgeCategory instance) {
        if (knowledgeCategoryService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody KnowledgeCategory instance) {
        if (knowledgeCategoryService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "/queryChildIdList/{id}", method = RequestMethod.GET)
    public R queryChildIdList(@PathVariable("id") String id) {
        List<String> ids = knowledgeCategoryService.queryChildIdList(id);
        return R.ok().put("childIdList", ids);
    }
}

