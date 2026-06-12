package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.FileInfoDO;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.BasRouteInfo;
import com.example.demo.basic.model.BasRoueteProcessModel;
import com.example.demo.basic.model.BasRouteInfoModel;
import com.example.demo.basic.model.BasRouteMaterialModel;
import com.example.demo.basic.service.BasRoueteProcessService;
import com.example.demo.basic.service.BasRouteInfoService;
import com.example.demo.basic.service.BasRouteMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/basRouteInfo")
public class BasRouteInfoController extends BaseController
{
    @Autowired
    private BasRouteInfoService basRouteService;

    @Autowired
    private BasRoueteProcessService basRoProService;

    @Autowired
    private BasRouteMaterialService basRouteMaService ;

    @Autowired
    private BasRouteMaterialService basRouteMaterialService;

    @Autowired
    private IFile iFile;

    /**
     * 存货档案分类树数据
     *
     * @return
     */
    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<BasRouteInfoModel> list = basRouteService.queryTree();
        return R.ok().put("list", list);
    }

    @GetMapping("/processList")
    public R queryProcessList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "1") Integer size,
                              @RequestParam(value = "search") String search,
                              @RequestParam(value = "routeId") String routeId) {
        Page<BasRoueteProcessModel> page = new Page<>(current, size);
        IPage<BasRoueteProcessModel> pageList = basRoProService.queryBasRoueteProcessList(page, search, routeId);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("修改工序顺序")
    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(value = "/processMove", method = RequestMethod.PUT)
    public R processMove(@RequestBody Map<String, Object> map) {
        if (basRoProService.processMove(map)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //    @AceAuth("删除工序对象")
    @RequestMapping(value = "/deleteProcess", method = RequestMethod.DELETE)
    public R deleteProcess(@RequestBody String[] ids) {  //routeId
        if (basRoProService.deleteProcess(ids)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //    @AceAuth("获取工艺路线信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<BasRouteInfoModel> page = new Page<>(current, size);
        IPage<BasRouteInfoModel> pageList = basRouteService.queryBasRouteInfoList(page, search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个工艺路线信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasRouteInfo basRouteInfo = basRouteService.getById(id);
        return R.ok().put("instance", basRouteInfo);
    }

    // @AceAuth("新增工艺路线信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasRouteInfo instance) {

        List<Object> basRouteInfo = basRouteService.listObjs(new QueryWrapper<BasRouteInfo>().eq("route_num", instance.getRouteNum()));
        if (basRouteInfo.size() > 0)
        {
            return R.error("工艺路线编码已存在 不可重复使用");
        }
        else
        {
            if (basRouteService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    // @AceAuth("修改工艺路线信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasRouteInfo instance)
    {
        if (basRouteService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    // @AceAuth("删除工艺路线信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasRouteInfo> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basRouteService.remove(wrapper);
        if (basRouteService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //增加工艺路线下的工序
    @PostMapping(value = "/addRouteProcess")
    public R addRouteProcess(@RequestBody Map<String, Object> params) {
        if (basRoProService.addRouteProcess(params)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //获取工艺路线下的所有工序信息
    @RequestMapping(value = "/getMaterial", method = RequestMethod.GET)
    public R getMaterial(@RequestParam(value = "routeId") String id,
                         @RequestParam(value = "gxid") String gxid)
    {
//        QueryWrapper<BasRouteMaterial> wrapper = new QueryWrapper<>();
//        wrapper.in("route_id", id);
//        wrapper.in("gx_id",gxid);

        //List<BasRouteMaterial> rmList=basRouteMaService.list(wrapper);
        List<BasRouteMaterialModel> Materiallist = basRouteMaService.queryBasRouteMaterialList(id,gxid);
        return R.ok().put("rmlist", Materiallist);
    }

    //增加工序下的备料信息
    @PostMapping(value = "/addRouteMaterial")
    public R addRouteMaterial(@RequestBody Map<String, Object> params) {
        if (basRouteMaterialService.addRouteMaterial(params)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //    @AceAuth("删除工序的备料对象")
    @RequestMapping(value = "/deleteProcessMateiral", method = RequestMethod.DELETE)
    public R deleteProcessMateiral(@RequestBody String[] ids)
    {
        if (basRouteMaterialService.deleteProcessMaterial(ids)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    /**
     * 工艺路线附件下载
     *
     * @return
     */
    @RequestMapping(value = "getFileListByFromId", method = RequestMethod.GET)
    public R getFileListByFromId(@RequestParam Map<String, Object> params) {
        if (StringUtils.isBlank(params.get("formId").toString())) {
            return R.error("form_id 为空！");
        } else {
            List<FileInfoDO> list = iFile.listFileByFormId("routeFiles", params.get("formId").toString());
            return R.ok().put("list", list);
        }
    }
}
