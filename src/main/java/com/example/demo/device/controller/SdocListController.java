package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.device.entity.SdocList;
import com.example.demo.device.model.DeviceDeptTreeModel;
import com.example.demo.device.model.SdocListModel;
import com.example.demo.device.service.SdocListService;
import com.example.demo.technology.model.BomMiddleTreeModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/sdoclist")
public class SdocListController extends BaseController {
    @Autowired
    private SdocListService sdocListService;
    
    @Autowired
    private SecurityUtils securityUtils;

    /**
     * 返回设备部门树结构
     * @param params
     * @return
     */
    @RequestMapping(value = "queryDeviceDeptTree",method = RequestMethod.GET)
    public R queryDeviceDeptTree(@RequestParam Map<String, Object> params) {
        List<Map<String, Object>> maps = sdocListService.queryDeviceDeptTree();
        List<DeviceDeptTreeModel> child = new ArrayList<>();
        for(Map<String, Object> obj : maps){
            child.add(new DeviceDeptTreeModel(obj.get("sybm").toString()));
        }
        //封装工号根节点
        List<DeviceDeptTreeModel> top = new ArrayList<>();
        DeviceDeptTreeModel  borTree = new DeviceDeptTreeModel();
        borTree.setFname("武汉船用机械有限责任公司");
        borTree.setChildren(child);
        top.add(borTree);
        return R.ok().put("list", top);
    }

    /**
     * 设备信息列表
     * @param params
     * @return
     */
    @RequestMapping(value = "querySdocList" ,method = RequestMethod.GET)
    public R querySdocList(@RequestParam(value = "current",defaultValue = "1") Integer current,
                             @RequestParam(value = "size",defaultValue = "10") Integer size,
                             @RequestParam(value = "sybm") String sybm,
                             @RequestParam(value = "search") String search) {
        String userName = securityUtils.getCurrentUser().getUserName();
        List<String> sybms = new ArrayList<String>();
        if(sybm.equals("设备台账")){
            //获取一级部门
            List<Map<String, Object>> firstDeptnames = sdocListService.getFirstDeptname(userName);
            for(Map<String, Object> obj: firstDeptnames){
                sybms.add(obj.get("dept").toString());
            }
        }else if(sybm.length()>0){
            sybms.add(sybm);
        }
        Page<SdocListModel> page = new Page<>(current,size);
        IPage<SdocListModel> pageList = sdocListService.queryDeviceList(page,sybms,search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        SdocList device = sdocListService.getById(id);
        return R.ok().put("instance", device);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody SdocList instance) {
        if (sdocListService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody SdocList instance) {
        if (sdocListService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<SdocList> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        SdocList sdocList = new SdocList();
        if (sdocListService.update(sdocList, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}