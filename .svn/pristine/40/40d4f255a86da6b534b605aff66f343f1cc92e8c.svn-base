package com.example.demo.basic.controller;


import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.model.BasMaterialGroupModel;
import com.example.demo.basic.service.BasMaterialGroupService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/materialGroup")
public class BasMaterialGroupController extends BaseController {

    @Autowired
    private BasMaterialGroupService bmSvr;


    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<BasMaterialGroupModel> list = bmSvr.queryTree();
        return R.ok().put("list", list);
    }

    @RequestMapping(value = "/queryTreeLevel/{flevel}", method = RequestMethod.GET)
    public R queryTreeLevel(@PathVariable("flevel") String flevel) {
        List<BasMaterialGroupModel> list = bmSvr.queryTreeLevel(flevel);
        return R.ok().put("list", list);
    }
    @RequestMapping(value = "/queryTreeFparentid", method = RequestMethod.GET)
    public R queryTreeFparentid(@Param("id") String id) {
        String fid=java.net.URLDecoder.decode(id);
        List<BasMaterialGroupModel> list = bmSvr.queryTreeFparentid(fid);
        return R.ok().put("list", list);
    }

}
