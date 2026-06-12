package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tecVersion")
public class TecVersionController extends BaseController {

    @Autowired
    private BOMService bomService;
    @Autowired
    private TecVersionService tecVersionService;


    /**
     * 存货的版本信息分页
     */
    @RequestMapping(value = "queryVersionPage/{inventoryId}", method = RequestMethod.GET)
    public R queryVersionPage(@PathVariable("inventoryId") String inventoryId,
                              @RequestParam(value = "current", defaultValue = "1") Integer current,
                              @RequestParam(value = "size", defaultValue = "10") Integer size
    ) {
        QueryWrapper<TecVersion> queryWrapper = new QueryWrapper<TecVersion>()
                .eq("inventory_id", inventoryId)
                .orderByAsc("version_no");
        Page<TecVersion> page = new Page<TecVersion>(current, size);

        IPage<TecVersion> pageList = tecVersionService.page(page, queryWrapper);
        return R.ok().put("page", pageList);
    }

    /**
     * 根据存货ID查询的历史版本信息
     */
    @RequestMapping(value = "getOldVersionByInventoryId/{inventoryId}", method = RequestMethod.GET)
    public R getOldVersionByInventoryId(@PathVariable("inventoryId") String inventoryId) {
        QueryWrapper<TecVersion> queryWrapper = new QueryWrapper<TecVersion>()
                .eq("inventory_id", inventoryId)
                .ne("version_no", "0")
                .orderByAsc("version_no");
        List<TecVersion> list = tecVersionService.list(queryWrapper);
        return R.ok().put("list", list);
    }

    @RequestMapping(value = "getApplyVersionByInventoryId/{inventoryId}", method = RequestMethod.GET)
    public R getApplyVersionByInventoryId(@PathVariable("inventoryId") String inventoryId) {
        QueryWrapper<TecVersion> queryWrapper = new QueryWrapper<TecVersion>()
                .eq("inventory_id", inventoryId)
                .ne("version_no", "0")
                .orderByAsc("version_no")
                .isNotNull("apply_time");
        List<TecVersion> list = tecVersionService.list(queryWrapper);
        return R.ok().put("list", list);
    }

    /**
     * 新建工艺（版本）
     *
     * @param tecVersion
     * @return
     */
    @RequestMapping(value = "/add/addTechnologyVersion", method = RequestMethod.POST)
    public R addTechnologyVersion(@RequestBody TecVersion tecVersion) {
        if (bomService.addTechnologyVersion(tecVersion)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    /**
     * 版本定义
     */
    @RequestMapping(value = "versionDefine", method = RequestMethod.PUT)
    public R update(@RequestBody TecVersion instance) {
//        if (tecVersionService.updateById(instance)) {
        return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//        return null;
    }

    /**
     * 版本复制
     */
    @RequestMapping(value = "versionCopy", method = RequestMethod.POST)
    public R versionCopy(
            @RequestParam(value = "versionId", required = true) String versionId,
            @RequestParam(value = "newVersionId", required = true) String newVersionId,
            @RequestParam(value = "versionNo", required = true) String versionNo) {
        Date applyTime =  tecVersionService.getById(versionId).getApplyTime();
        if (applyTime == null) {
            return R.error("未过审或审核中版本不可迭代");
        } else {
            try {
                tecVersionService.versionCopy(versionId, newVersionId, versionNo);
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            } catch (RuntimeException e) {
                return R.error(e.getMessage());
            }
        }
    }

    /**
     * 工艺文件导入
     */
    @RequestMapping(value = "/tecImp", method = RequestMethod.POST)
    public R impTec(@RequestParam(value = "file", required = true) MultipartFile file) {
        try {
            String versionId = UUID.randomUUID().toString();
            List<String> errorList = tecVersionService.impTec(file,versionId);
            if (errorList.size() > 0) {
                return R.error("导入数据表存在部分问题").put("list", errorList);
            } else {
                return R.ok().put("versionId", versionId);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return R.error();
        }
    }

    /**
     * 工艺转交前验证是否都绑定了检验标准
     */

}