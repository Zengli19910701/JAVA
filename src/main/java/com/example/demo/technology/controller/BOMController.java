package com.example.demo.technology.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.model.BOMModel;
import com.example.demo.technology.model.BOMTreeModel;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.util.FindsBOMChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bom")
public class BOMController extends BaseController {
    @Autowired
    private BOMService bomService;

    /**
     * 返回BOM树 （包括自制件和非自制件）
     * @param params
     * @return
     */
    @RequestMapping(value = "queryBOMTreeList",method = RequestMethod.GET)
    public R queryBOMTreeList(@RequestParam Map<String, Object> params) {
        String versionId = params.get("versionId").toString();
        List<BOMModel> ist = bomService.queryBOMTreeList(versionId);
        List<BOMTreeModel> list = FindsBOMChildrenUtil.wrapTreeDataToTreeList(ist);
        System.out.println(list);
        return R.ok().put("list", list);
    }

    /**
     * 返回BOM树 （只有自制件）
     * @param params
     * @return
     */
    @RequestMapping(value = "/queryBOMSelfMadeTreeList",method = RequestMethod.GET)
    public R queryBOMSelfMadeTreeList(@RequestParam Map<String, Object> params) {
        String versionId = params.get("versionId").toString();
        List<BOMModel> ist = bomService.queryBOMSelfMadeTreeList(versionId);
        List<BOMTreeModel> list = FindsBOMChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }

    @RequestMapping(value = "/queryChildIdList",method = RequestMethod.GET)
    public R queryChildIdList(@RequestParam Map<String, Object> params) {
        List<BOMModel> ist = bomService.queryBOMTreeList(params.get("versionId").toString());
        List<String> ids = FindsBOMChildrenUtil.findChildIdList(ist, params.get("id").toString());
        return R.ok().put("childIdList", ids);
    }

    @RequestMapping(value = "/queryProjectList",method = RequestMethod.GET)
    public R queryProjectList(@RequestParam String queryString) {
        List<String> ids = bomService.queryProjectList(queryString);
        return R.ok().put("ProjectList", ids);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BOM bom = bomService.getById(id);
        return R.ok().put("instance", bom);
    }

    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BOM instance) {
        String[] list = instance.getInventoryid().split(",");
        try {
            for (String dou : list) {
                BOM bom = new BOM();
                bom.setInventoryid(dou);
                bom.setTecversionid(instance.getTecversionid());
                bom.setParentid(instance.getParentid());
                //修改 1-26 yangkaiyue
                String id=java.util.UUID.randomUUID().toString();
                bom.setId(id);
                bomService.save(bom);
            }
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BOM instance) {
        if (StringUtils.isNoneBlank(instance.getInventoryid())) {
            instance.setInventoryid(instance.getInventoryid().replace(",",""));
        }
        if (bomService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody Map<String,Object> params) {
        String[] idList = params.get("ids").toString().split(",");
        try {
            for (String dou : idList) {
                List<BOMModel> ist = bomService.queryBOMTreeList(params.get("versionId").toString());
                List<String> childIds = FindsBOMChildrenUtil.findChildIdList(ist, dou);
                bomService.removeByIds(childIds);
            }
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        }
    }
}