package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.pojo.domain.FileInfoDO;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.BasRouteModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.basic.service.BasRouteDetailService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.service.InspectionStandardService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.entity.TecMaterialBind;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.model.RouteMaterialModel;
import com.example.demo.technology.model.TecInspectionModel;
import com.example.demo.technology.model.TecRouteModel;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.TecInspectionBindService;
import com.example.demo.technology.service.TecMaterialBindService;
import com.example.demo.technology.service.TechnologyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/technology")
public class TechnologyController extends BaseController {
    @Autowired
    private TechnologyService technologyService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    private BasRouteDetailService basRouteDetailService;
    @Autowired
    private BasProcessService basProcessService;
    @Autowired
    private TecMaterialBindService materialBindService;
    @Autowired
    private TecInspectionBindService tecInspectionBindService;
    @Autowired
    private IFile iFile;
    @Autowired
    private BOMService bomService;
    @Autowired
    private InspectionStandardService inspectionStandardService;


    /**
     * 公益路线分页查询
     *
     * @param current
     * @param size
     * @param versionId
     * @return
     */
    @RequestMapping(value = "queryTecRoutePage", method = RequestMethod.GET)
    public R queryTecRoutePage(
            @RequestParam(value = "current", required = true) Integer current,
            @RequestParam(value = "size", required = true) Integer size,
            @RequestParam(value = "versionId", required = true) String versionId) {

        Page<TecRouteModel> page = new Page<>(current, size);
        IPage<TecRouteModel> pageList = technologyService.queryTecRoutePage(page, versionId);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryTecRouteList", method = RequestMethod.GET)
    public R queryTecRouteList(@RequestParam(value = "versionId", required = true) String versionId) {
        QueryWrapper<TecRoute> queryWrapper = new QueryWrapper<>();
        List<TecRouteModel> list = technologyService.queryTecRouteList(versionId);
        return R.ok().put("list", list);
    }

    /**
     * 列出工艺路线，并分页
     *
     * @param params
     * @return
     */
    @RequestMapping(value = "queryRouteListByCategoryId", method = RequestMethod.GET)
    public R queryRouteListByCategoryId(@RequestParam Map<String, Object> params) {

        String firstDataId = params.get("firstDataId").toString();
        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        //将树的子ID封装成 idList
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("firstDataId", firstDataId);
        map.put("search", search);
        map.put("idList", idList);
        List<BasRouteModel> records = technologyService.queryRouteListByCategoryId(map);
        Integer totalCount = technologyService.totalRoute(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("list", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        TecRoute tecRoute = technologyService.getById(id);
        return R.ok().put("instance", tecRoute);
    }

    @Transactional(rollbackFor = Exception.class)
    @PostMapping(value = "/addBasRouteProcess")
    public R addRouteProcess(@RequestBody Map<String, Object> params) {
        String basRouteId = params.get("basRouteId").toString();
        String tecVersionId = params.get("tecVersionId").toString();
        Integer frontSequence;
        Integer maxSequence = technologyService.findMaxSequenceByTecVersionId(tecVersionId);
        frontSequence = maxSequence;
        System.out.println("maxSequence" + maxSequence);
        List<BasRouteDetail> basRouteDetails = technologyService.queryProcessIdsByBasRouteId(basRouteId);
        System.out.println("size======" + basRouteDetails.size());
        List<TecRoute> tecRouteList = new ArrayList<>();
        if (basRouteDetails.size() > 0) {
            try {
                for (BasRouteDetail dou : basRouteDetails) {
                    BasProcess basProcess = basProcessService.getById(dou.getId());
                    TecRoute tecRoute = new TecRoute();
                    tecRoute.setTecVersionId(tecVersionId);
                    tecRoute.setProcessId(basProcess.getId());
                    tecRoute.setProcessNo(basProcess.getFnumber());
                    tecRoute.setProcessContent(basProcess.getFname());
                    tecRoute.setInspectionRequirement(basProcess.getFname());
                    tecRoute.setProcessName(basProcess.getFname());
                    tecRoute.setRatedHour(1);
                    tecRoute.setProductionMode(1);
                    tecRoute.setRemarks(basProcess.getRemark());
                    tecRoute.setKeyFlag(1);
                    tecRoute.setInspectionFlag("1");
                    tecRoute.setSequence(++frontSequence);
                    tecRouteList.add(tecRoute);
                }
                technologyService.saveBatch(tecRouteList);
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            } catch (Exception e) {
                e.printStackTrace();
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
            }
        } else {
            return R.error("当前工艺路线数据为空，请重新选择！");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @PostMapping(value = "/addProcess")
    public R addProcess(@RequestBody Map<String, Object> params) {

        String versionId = params.get("versionId").toString();
        String ids = params.get("processIds").toString();
        String isInsert = params.get("isInsert").toString();
        List<String> list = Arrays.asList(ids.split(","));
        String listNum = String.valueOf(list.size());
        Integer frontSequence;
        if (isInsert.equals("1")) {
            frontSequence = Integer.parseInt(params.get("sequence").toString());
            technologyService.largeProcessSequencePlusN(versionId, frontSequence.toString(), listNum);
        } else {
            TecRoute technologyServiceOne = technologyService.getOne(new QueryWrapper<TecRoute>().eq("tec_version_id", versionId).orderByDesc("sequence"));
            Integer maxSequence;
            if (technologyServiceOne == null) {
                maxSequence = 0;
            } else {
                maxSequence = technologyServiceOne.getSequence();
            }
            frontSequence = maxSequence;
        }
        List<TecRoute> tecRouteList = new ArrayList<>();
        try {
            for (String dou : list) {
                BasProcess basProcess = basProcessService.getById(dou);
                TecRoute tecRoute = new TecRoute();
//                tecRoute.setBomNodeId(bomNodeId);
                tecRoute.setProcessId(basProcess.getId());
                tecRoute.setProcessNo(basProcess.getFnumber());
                tecRoute.setProcessContent(basProcess.getFname());
                tecRoute.setInspectionRequirement(basProcess.getFname());
                tecRoute.setProcessName(basProcess.getFname());
                tecRoute.setRatedHour(1);
                tecRoute.setProductionMode(1);
                tecRoute.setRemarks(basProcess.getRemark());
                tecRoute.setKeyFlag(1);
                tecRoute.setInspectionFlag("1");
                tecRoute.setSequence(++frontSequence);
                tecRoute.setTecVersionId(versionId);
                tecRouteList.add(tecRoute);
            }
            technologyService.saveBatch(tecRouteList);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody TecRoute instance) {
        if (technologyService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    //    @AceAuth("修改工序顺序")
    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(value = "/processMove", method = RequestMethod.PUT)
    public R processMove(@RequestBody Map<String, Object> map) {
        String moveFlag = map.get("moveFlag").toString();
        String id = map.get("id").toString();
        TecRoute tecRoute = technologyService.getById(map.get("id").toString());
        String versionId = tecRoute.getTecVersionId();
        String sequence = tecRoute.getSequence().toString();
        try {
            if (moveFlag.equals("-1")) {
                technologyService.sideProcessSequenceReduceOne(versionId, sequence);
                technologyService.nowProcessSequencePlusOne(id);
            } else if (moveFlag.equals("1")) {
                technologyService.sideProcessSequencePlusOne(versionId, sequence);
                technologyService.nowProcessSequenceReduceOne(id);
            } else {

            }
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @RequestMapping(value = "/queryMaterialList", method = RequestMethod.GET)
    public R getMaterialList(@RequestParam("versionId") String versionId,
                             @RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "10") Integer size,
                             @RequestParam(value = "search") String search) {
        Page<Map<String, Object>> page = new Page<>(current, size);
        IPage<Map<String, Object>> pageMap = technologyService.queryMaterialList(page, versionId, search);
        return R.ok().put("page", pageMap);
    }

    //    @AceAuth("删除工序对象")
    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(value = "/deleteProcess", method = RequestMethod.DELETE)
    public R deleteProcess(@RequestBody String[] ids) {
        try {
            List<String> list = Arrays.asList(ids);
            for (String dou : list) {
                TecRoute tecRoute = technologyService.getById(dou);
                String versionId = tecRoute.getTecVersionId();
                String sequence = tecRoute.getSequence().toString();
                technologyService.removeById(dou);
                technologyService.largeProcessSequenceReduceOne(versionId, sequence);
                iFile.deleteFileByFormId("technologyDrawing", dou);
            }
            materialBindService.remove(new QueryWrapper<TecMaterialBind>().in("tec_route_id", list));
            tecInspectionBindService.remove(new QueryWrapper<TecInspectionBind>().in("tec_route_id", list));
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        }
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (technologyService.removeByIds(Arrays.asList(ids))) {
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
            List<FileInfoDO> list = iFile.listFileByFormId(params.get("configurationKey").toString(), params.get("formId").toString());

            return R.ok().put("list", list);
        }
    }

    /**
     * @return
     */
    @RequestMapping(value = "getMaterialListByRouteId", method = RequestMethod.GET)
    public R getMaterialListByRouteId(@RequestParam("tecRouteId") String tecRouteId) {
        List<RouteMaterialModel> materials = technologyService.queryRouteMaterialList(tecRouteId);
        return R.ok().put("list", materials);
    }


    /**
     * 材料绑定
     */
    @RequestMapping(value = "materialBind", method = RequestMethod.POST)
    public R materialBind(@RequestBody Map<String, Object> params) {
        String ids = params.get("ids").toString();
        String tecRouteId = params.get("tecRouteId").toString();

        String[] idList = ids.split(",");
        List<TecMaterialBind> lists = new ArrayList<>();

        for (String dou : idList) {
            TecMaterialBind tecMaterialBind = new TecMaterialBind();
            tecMaterialBind.setInventoryId(dou);
            tecMaterialBind.setNum(1F);
            tecMaterialBind.setTecRouteId(tecRouteId);
            lists.add(tecMaterialBind);
        }
        if (materialBindService.saveBatch(lists)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(value = "materialBindUpdate", method = RequestMethod.PUT)
    public R materialBindUpdate(@RequestParam("id") String id,
                                @RequestParam("inventoryId") String inventoryId,
                                @RequestParam("num") Float num,
                                @RequestParam("tecRouteId") String tecRouteId,
                                @RequestParam("versionId") String versionId) {
        List<TecRoute> tecRouteList = technologyService.list(new QueryWrapper<TecRoute>().select("id").eq("tec_version_id", versionId));
        List<String> idList = new ArrayList<>();
        for (TecRoute dou : tecRouteList) {
            idList.add(dou.getId());
        }

        Float total = Float.parseFloat(bomService.getMap(new QueryWrapper<BOM>()
                .select("nvl(sum(num),0) as total")
                .eq("inventory_id", inventoryId)
                .eq("tec_version_id", versionId)).get("TOTAL").toString());
        Float usedNum = Float.parseFloat(materialBindService.getMap(new QueryWrapper<TecMaterialBind>()
                .select("nvl(sum(num),0) as total")
                .eq("inventory_id", inventoryId)
                .in("tec_route_id", idList)).get("TOTAL").toString());
        Float nowNum = materialBindService.getById(id).getNum();
        if (total - usedNum + nowNum - num >= 0) {
            TecMaterialBind tecMaterialBind = new TecMaterialBind();
            tecMaterialBind.setId(id);
            tecMaterialBind.setNum(num);
            materialBindService.updateById(tecMaterialBind);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        } else {
            return R.error("所选物料超过定额 请进行自查");
        }
    }

    /**
     * 取消材料的绑定
     *
     * @param ids
     * @return
     */
    @RequestMapping(value = "materialBindCancel", method = RequestMethod.DELETE)
    public R materialBindCancel(@RequestBody String[] ids) {
        if (materialBindService.removeByIds(Arrays.asList(ids))) {
            return R.ok("取消绑定成功！");
        }
        return R.error("操作失败！");
    }


    /**
     * 检验标准列表
     */
    @RequestMapping(value = "queryInspectionStandardByTecRouteId", method = RequestMethod.GET)
    public R queryInspectionStandardByTecRouteId(@RequestParam Map<String, Object> params) {
        String tecRouteId = params.get("tecRouteId").toString();
        List<TecInspectionModel> tecInspectionModels = tecInspectionBindService.queryInspectionStandardByTecRouteId(tecRouteId);
        return R.ok().put("list", tecInspectionModels);


    }


    /**
     * 检验标准绑定
     */
    @RequestMapping(value = "inspectionStandardBind", method = RequestMethod.POST)
    public R inspectionStandardBind(@RequestBody Map<String, Object> params) {
        String standardIds = params.get("standardIds").toString();
        String tecRouteId = params.get("tecRouteId").toString();

        String[] standardIdList = standardIds.split(",");
        List<TecInspectionBind> inspectionBindList = new ArrayList<>();

        for (String dou : standardIdList) {
            TecInspectionBind tecInspectionBind = new TecInspectionBind();
            tecInspectionBind.setInspectionStandardId(dou);
            tecInspectionBind.setTecRouteId(tecRouteId);
            inspectionBindList.add(tecInspectionBind);
        }
        if (tecInspectionBindService.saveBatch(inspectionBindList)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    /**
     * 检验标准绑定
     */
    @RequestMapping(value = "inspectionStandardCheck", method = RequestMethod.POST)
    public R inspectionStandardBind(@RequestParam("tecVersionId") String tecVersionId) {
        List<TecRoute> tecRouteList = technologyService.list(
                new QueryWrapper<TecRoute>().eq("tec_version_id", tecVersionId));
        for (TecRoute dou : tecRouteList) {
            List<TecInspectionBind> tecInspectionBinds = tecInspectionBindService.list(
                    new QueryWrapper<TecInspectionBind>().eq("tec_route_id", dou.getId())
            );
            List<String> inspectionFlagList = Arrays.asList(dou.getInspectionFlag().split(","));

            if (inspectionFlagList.size() == 1) {
                if (tecInspectionBinds.size() == 0) {
                    return R.error("操作失败 第" + dou.getSequence() + "道工序检验标准不全");
                }
            } else {
                boolean flag1 = false;
                boolean flag2 = false;
                for (TecInspectionBind stc : tecInspectionBinds) {
                    if (inspectionStandardService.getById(stc.getInspectionStandardId()).getInspectionFlag() == 0) {
                        flag1 = true;
                    } else {
                        flag2 = true;
                    }
                }
                if (!(flag1 && flag2)) {
                    return R.error("操作失败 第" + dou.getSequence() + "道工序检验标准不全");
                }
            }
        }
        return R.ok("校验成功");
    }


    /**
     * 检验标准删除
     *
     * @param ids
     * @return
     */
    @RequestMapping(value = "inspectionDelete", method = RequestMethod.DELETE)
    public R inspectionDelete(@RequestBody String[] ids) {
        if (tecInspectionBindService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}