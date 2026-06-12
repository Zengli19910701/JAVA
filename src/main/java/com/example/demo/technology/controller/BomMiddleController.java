package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.production.model.ManuNXModel;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.model.*;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.impl.BomMiddleServiceImpl;
import com.example.demo.technology.util.FindsBOMChildrenUtil;
import com.example.demo.technology.util.FindsBomMiddleChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bommiddle")
public class BomMiddleController extends BaseController {
    @Autowired
    private BomMiddleServiceImpl bomMiddleServiceImpl;

    /**
     * 返回BOM树 （包括自制件和非自制件）
     * @param params
     * @return
     */
    @RequestMapping(value = "queryBomMiddleTreeList",method = RequestMethod.GET)
    public R queryBOMTreeList(@RequestParam Map<String, Object> params) {
        String fprojectname = params.get("fprojectname").toString();
        List<BomMiddleModel> ist = bomMiddleServiceImpl.queryBomMiddleTreeList(fprojectname);
        List<BomMiddleTreeModel> list = FindsBomMiddleChildrenUtil.wrapTreeDataToTreeList(ist);
        //封装工号根节点
        List<BomMiddleTreeModel> top = new ArrayList<>();
        BomMiddleTreeModel  borTree = new BomMiddleTreeModel();
        borTree.setFname(fprojectname);
        borTree.setChildren(list);
        top.add(borTree);
        return R.ok().put("list", top);
    }

    //获取BOM子项清单列表
    @RequestMapping(value = "/childbom",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "fid") String fid) {

        //解析查询框输入内容，智能查询
        if(search.contains("自制"))
        {
            search="10030";
        }else if(search.contains("外购"))
        {
            search="10040";
        }else if(search.contains("委外"))
        {
            search="10050";
        }
        else if(search.contains("规划"))
        {
            search="10010";
        }else if(search.contains("虚拟"))
        {
            search="10020";
        }else if(search.contains("其他"))
        {
            search="10060";
        }

        Page<BomMiddleModel> page = new Page<>(current, size);
        IPage<BomMiddleModel> pageList=null;
        pageList = bomMiddleServiceImpl.getBOMChildList(page,search,fid);
        return R.ok().put("page", pageList);
    }

    //获取BOM工艺信息
    @RequestMapping(value = "/bomProcess",method = RequestMethod.GET)
    public R getbomProcesslist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "fid") String fid) {
        Page<BomMiddleEntryModel> page = new Page<>(current, size);
        IPage<BomMiddleEntryModel> pageList=null;
        pageList = bomMiddleServiceImpl.getBOMPorcessList(page,search,fid);
        return R.ok().put("page", pageList);
    }
}