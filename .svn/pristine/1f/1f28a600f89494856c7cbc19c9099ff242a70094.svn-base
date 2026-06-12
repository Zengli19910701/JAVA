package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.BomVersion;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.BomVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bomVersion")
public class BomVersionController extends BaseController {
    @Autowired
    private BomVersionService bomVersionService;
    @Autowired
    EncodingRuleService encodingRuleService;
    @Autowired
    BOMService bomService;


    @RequestMapping(value = "queryVersionPage", method = RequestMethod.GET)
    public R queryVersionPage(
            @RequestParam(value = "current", defaultValue = "1") Integer current,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam("inventoryId") String inventoryId) {
        Page<BomVersion> page = new Page<>(current, size);
        IPage<BomVersion> pageList = bomVersionService.page(page, new QueryWrapper<BomVersion>()
                .eq("inventory_id", inventoryId)
                .orderByAsc("version_no")
        );
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryVersionList", method = RequestMethod.GET)
    public R queryVersionList(@RequestParam("inventoryId") String inventoryId) {
        List<BomVersion> list = bomVersionService.list(new QueryWrapper<BomVersion>()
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
    public R save(@RequestBody BomVersion instance) {
        String bomVersionId = UUID.randomUUID().toString();
        String inventoryId = instance.getInventoryId();
        instance.setId(bomVersionId);
        instance.setVersionNo(encodingRuleService.getCodeByIdAndType(inventoryId, "bom"));
        BOM bom = new BOM();
        bom.setParentid("0");
        bom.setTecversionid(bomVersionId);
        bom.setInventoryid(inventoryId);
        bom.setNum(1F);
        if (bomVersionService.save(instance) && bomService.save(bom)) {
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