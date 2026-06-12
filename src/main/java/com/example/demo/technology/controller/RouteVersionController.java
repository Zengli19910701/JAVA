package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.technology.entity.RouteVersion;
import com.example.demo.technology.service.RouteVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/routeVersion")
public class RouteVersionController extends BaseController {
    @Autowired
    private RouteVersionService routeVersionService;
    @Autowired
    EncodingRuleService encodingRuleService;


    @RequestMapping(value = "queryVersionPage", method = RequestMethod.GET)
    public R queryVersionPage(
            @RequestParam(value = "current", defaultValue = "1") Integer current,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam("inventoryId") String inventoryId) {
        Page<RouteVersion> page = new Page<>(current, size);
        IPage<RouteVersion> pageList = routeVersionService.page(page, new QueryWrapper<RouteVersion>()
                .eq("inventory_id", inventoryId)
                .orderByAsc("version_no")
        );
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryVersionList", method = RequestMethod.GET)
    public R queryVersionList(@RequestParam("inventoryId") String inventoryId) {
        List<RouteVersion> list = routeVersionService.list(new QueryWrapper<RouteVersion>()
                .eq("inventory_id", inventoryId)
                .orderByAsc("version_no")
        );
        return R.ok().put("list", list);
    }

    /**
     * 给某个产品添加新的BOM版本
     *
     * @param instance
     * @return
     */
    @Transactional
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody RouteVersion instance) {
        String versionId = UUID.randomUUID().toString();
        String inventoryId = instance.getInventoryId();
        instance.setId(versionId);
        instance.setVersionNo(encodingRuleService.getCodeByIdAndType(inventoryId, "route"));
        if (routeVersionService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS")).put("versionNo", instance.getVersionNo());
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

//
//    @RequestMapping(method = RequestMethod.PUT)
//    public R update(@RequestBody BomVersion instance) {
//        if (bomVersionService.updateById(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }

//
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (bomVersionService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}