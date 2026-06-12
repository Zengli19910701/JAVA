package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.EquipmentBound;
import com.example.demo.basic.model.EquipmentBoundModel;
import com.example.demo.basic.service.EquipmentBoundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/EquipmentBound")
public class EquipmentBoundController {
    @Autowired
    private EquipmentBoundService EquipmentBoundService;

    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取设备与人员信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<EquipmentBoundModel> page = new Page<>(current, size);
        IPage<EquipmentBoundModel> pageList = EquipmentBoundService.queryDeviceAndPersonList(page, search);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个设备与人员信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        //EquipmentBound equipmentBound = EquipmentBoundService.getById(id);
        EquipmentBoundModel equipmentBound = EquipmentBoundService.queryDeviceAndPersonByid(id);
        return R.ok().put("instance", equipmentBound);
    }

    /**
     * 查询设备编号
     */
    @RequestMapping (value="maCodiceList",method = RequestMethod.GET)
    public R maCodiceList() {
        List<EquipmentBoundModel> map = EquipmentBoundService.queryMaCodiceAndMaDesmac();
        return R.ok().put("list", map);
    }

    /**
     * 查询员工工号
     */
    @RequestMapping (value="diCoddipList",method = RequestMethod.GET)
    public R diCoddipList() {
        List<EquipmentBoundModel> map = EquipmentBoundService.queryDiCoddipAndDiNomina();
        return R.ok().put("list", map);
    }


    @RequestMapping(value = "getNextid", method = RequestMethod.GET)
    public R getNextid() {
        EquipmentBound equipmentBound = EquipmentBoundService.getNextid();
        String id = equipmentBound.getId();
        System.out.println("id = " + id);
        if (equipmentBound == null) {
            return R.ok().put("id", "1");
        } else {
            return R.ok().put("list", equipmentBound);
        }
    }


    @RequestMapping(value = "getInformationBymaCodice", method = RequestMethod.GET)
    public R getInformationBymaCodice(@RequestParam Map<String, Object> params){
        String maCodice = params.get("maCodice").toString();
        EquipmentBoundModel map = EquipmentBoundService.queryInformationBymaCodice(maCodice);

//        EquipmentBoundModel item = new EquipmentBoundModel();
//        List<EquipmentBoundModel> deviceAndPersonArrayList = new ArrayList<>();
//        item.setMaDesmac((String) map.get("maDesmac"));
//        item.setDepartment((String) map.get("department"));
//        item.setMuIdUser((String) map.get("muIdUser"));
//        item.setDiNomina((String) map.get("diNomina"));
//        item.setReCodrep((String) map.get("reCodrep"));
//        item.setReDesrep((String) map.get("reDesrep"));
//        item.setReDesrep2((String) map.get("reDesrep2"));
//        deviceAndPersonArrayList.add(item);
//        String maDesmac = map.getMaDesmac();
//        System.out.println("maDesmac = " + maDesmac);
//
//        String reDesrep2 = map.getReDesrep2();
//        System.out.println("reDesrep2 = " + reDesrep2);
        return R.ok().put("list", map);
    }

    @RequestMapping(value = "getInformationByDiCoddip", method = RequestMethod.GET)
    public R getInformationByDiCoddip(@RequestParam Map<String, Object> params){
        String diCoddip = params.get("diCoddip").toString();
        EquipmentBoundModel map = EquipmentBoundService.queryInformationByDiCoddip(diCoddip);
        return R.ok().put("list", map);
    }

    @AceAuth("新增设备与人员信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody EquipmentBound instance) {
        String MaCodice = instance.getMaCodice();
        String DiCoddip = instance.getDiCoddip();
        String creatBy = instance.getCreatBy();
        System.out.println("creatBy = " + creatBy);
        int i = EquipmentBoundService.insertNew(MaCodice, DiCoddip, creatBy, new Date());

        System.out.println("i = " + i);

        if (i==1) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

//    @AceAuth("新增/修改设备与人员信息")
//    @RequestMapping(value = "addOrUpdate",method = RequestMethod.POST)
//    public R save(@RequestParam Map<String, Object>  params) {    //@RequestBody Map<String, Object> params
//        String maCodice = params.get("maCodice").toString();
//        String diCoddip = params.get("diCoddip").toString();
//        String creatBy = securityUtils.getCurrentUserId();
//        Date creatTime = new Date();
//        String isInserting = params.get("isInserting").toString();
//
//        try {
//            if (isInserting == "true") {
//                EquipmentBound equipmentBound = new EquipmentBound();
//                equipmentBound.setMaCodice(maCodice);
//                equipmentBound.setDiCoddip(diCoddip);
//                equipmentBound.setCreatBy(creatBy);
//                equipmentBound.setCreatTime(creatTime);
//                EquipmentBoundService.save(equipmentBound);
//                //EquipmentBoundService.insertNew(maCodice,diCoddip,creatBy,creatTime);
//            } else if (isInserting == "false") {
//                String id = params.get("id").toString();
//                EquipmentBound equipmentBound = new EquipmentBound();
//                equipmentBound.setMaCodice(maCodice);
//                equipmentBound.setDiCoddip(diCoddip);
//                equipmentBound.setCreatBy(creatBy);
//                equipmentBound.setCreatTime(creatTime);
//                EquipmentBoundService.updateById(equipmentBound);
//            }
//
//        } catch (Exception ex) {
//            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//        }
//        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//
//
//    }

    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody EquipmentBound instance) {
        if (EquipmentBoundService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<EquipmentBound> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        EquipmentBoundService.remove(wrapper);
        if (EquipmentBoundService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
