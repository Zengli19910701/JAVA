package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.FileInfoDO;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.BasRoute;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.model.RouteProcessModel;
import com.example.demo.basic.service.BasRouteDetailService;
import com.example.demo.basic.service.BasRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/basRoute")
public class BasRouteController extends BaseController {
    @Autowired
    private BasRouteService basRouteService;
    @Autowired
    BasRouteDetailService basRouteDetailService;

    @Autowired
    private IFile iFile;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<InventoryCategoryTreeModel> list = basRouteService.queryTree();
        return R.ok().put("list", list);
    }


    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        List<BasRoute> list = basRouteService.queryBasRouteList(params);
        return R.ok().put("list", list);
    }

    @GetMapping("/processList")
    public R queryProcessList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "1") Integer size,
                              @RequestParam(value = "search") String search,
                              @RequestParam(value = "routeId") String routeId) {
        Page<RouteProcessModel> page = new Page<>(current, size);
        IPage<RouteProcessModel> pageList = basRouteDetailService.queryRouteProcessList(page, search, routeId);
        return R.ok().put("page", pageList);
    }

    @PostMapping(value = "/addRouteProcess")
    public R addRouteProcess(@RequestBody Map<String, Object> params) {
        if (basRouteService.addRouteProcess(params)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //    @AceAuth("修改工序顺序")
    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(value = "/processMove", method = RequestMethod.PUT)
    public R processMove(@RequestBody Map<String, Object> map) {
        if (basRouteService.processMove(map)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    //    @AceAuth("删除工序对象")
    @RequestMapping(value = "/deleteProcess", method = RequestMethod.DELETE)
    public R deleteProcess(@RequestBody String[] ids) {  //routeId
        if (basRouteService.deleteProcess(ids)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasRoute basRoute = basRouteService.getById(id);
        return R.ok().put("instance", basRoute);
    }

    //    @AceAuth("保存工序对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasRoute instance) {
        if (basRouteService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasRoute instance) {
        if (basRouteService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //    @AceAuth("删除工艺对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (basRouteService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    /**
     * 工艺指导书上传下载
     *
     * @return
     */
    @RequestMapping(value = "getFileListByFromId", method = RequestMethod.GET)
    public R getFileListByFromId(@RequestParam Map<String, Object> params) {
        if (StringUtils.isBlank(params.get("formId").toString())) {
            return R.error("form_id 为空！");
        } else {
            List<FileInfoDO> list = iFile.listFileByFormId("testEnclosure1", params.get("formId").toString());
            return R.ok().put("list", list);
        }
    }

}