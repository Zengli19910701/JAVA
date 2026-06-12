package com.example.demo.production.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.production.entity.ProOrder;
import com.example.demo.production.model.ProOrderModel;
import com.example.demo.production.service.ProOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/proOrder")
public class ProOrderController extends BaseController {
    @Autowired
    private ProOrderService proOrderService;
    @Autowired
    private SecurityUtils securityUtils;

    //    @AceAuth("获取生产订单列表并分页")
//    @RequestMapping(method = RequestMethod.GET)
//    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
//                  @RequestParam(value = "size", defaultValue = "10") Integer size,
//                  @RequestParam(value = "search") String search) {
//
//        Page<ProOrderModel> page = new Page<ProOrderModel>(current, size);
//        IPage<ProOrderModel> pageList = proOrderService.queryProOrderList(page,search);
//        return R.ok().put("page", pageList);
//    }
//   //       @AceAuth("获取单个项目信息")
//    @RequestMapping(value = "/{rcId}", method = RequestMethod.GET)
//    public R get(@PathVariable("rcId") String rcId) {
//        ProOrder proOrder = proOrderService.getById(rcId);
//        return R.ok().put("instance", proOrder);
//    }

    //    @AceAuth("获取生产订单列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<ProOrderModel> page = new Page<ProOrderModel>(current, size);
        IPage<ProOrderModel> pageList = proOrderService.queryProOrderListAll(page,search);
        return R.ok().put("page", pageList);
    }
    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{rcId}", method = RequestMethod.GET)
    public R get(@PathVariable("rcId") String rcId) {
        List<ProOrderModel> proOrder = proOrderService.queryProOrderListgetById(rcId);
        return R.ok().put("instance", proOrder);
    }

//    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ProOrder instance) {

        List<Object> proOrder = proOrderService.listObjs(new QueryWrapper<ProOrder>().eq("rc_id", instance.getRcId()));
        if (proOrder.size() > 0) {
            return R.error("项目编码已存在 不可重复使用");
        } else {
//            instance.setCreateTime(new Date());
//            instance.setCreateUserName(securityUtils.getCurrentUser().getRcId());
//            instance.setCreateUserId(securityUtils.getCurrentUserId());
            if (proOrderService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //@AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ProOrder instance) {
        if (proOrderService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //@AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<ProOrder> wrapper = new QueryWrapper<ProOrder>();
        wrapper.in("rc_id", idList);

        proOrderService.remove(wrapper);
        if (proOrderService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}
