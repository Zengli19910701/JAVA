package com.example.demo.station.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.MapWrapper;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.station.entity.WipPurchase;
import com.example.demo.station.service.IWipPurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/wipPurchase")
public class WipPurchaseController extends BaseController {
    @Autowired
    private ISecurity security;
    @Autowired
    private IWipPurchaseService iWipPurchaseService;

    @GetMapping(value = "/{id}")
    public R get(@PathVariable("id")String id){
        WipPurchase instance=iWipPurchaseService.getDetail(id);
        instance.setUser(security.getUserByUserId(instance.getUserId()));
        instance.setDep(security.getMainDeptByUserId(instance.getUserId()));
        return R.ok().put("instance",instance);
    }

    @PostMapping(value = "/list")
    public R list(@RequestBody Map<String,Object> params){
        int current=(Integer)params.get("current");
        int size=(Integer)params.get("size");
        String userId=params.get("userId").toString();
        Page<WipPurchase> page=new Page<>(current,size);
        IPage list=iWipPurchaseService.getWipPurchases(page, userId);
        return R.ok().put("page",list);
    }

    @PostMapping(value = "/list/paramJson")
    public R listByParamJson(@RequestBody Map<String,Object> params){
        int current = (Integer) params.get("current");
        int size = (Integer) params.get("size");
        Page<WipPurchase> page=new Page<>(current,size);
        IPage list=iWipPurchaseService.page(page,MapWrapper.getInstanceByParamJson(params));
        return R.ok().put("page",list);
    }

    @PostMapping(value = "/add/addWipPurchase")
    public R addWipPurchase(@RequestBody WipPurchase wipPurchase){
        if(iWipPurchaseService.addWipPurchase(wipPurchase)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @PutMapping()
    public R update(@RequestBody WipPurchase wipPurchase) {
        if (iWipPurchaseService.updateById(wipPurchase)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @DeleteMapping()
    public R delete(@RequestBody String[] ids){
        if(iWipPurchaseService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
