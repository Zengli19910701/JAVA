package com.example.demo.erp.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.service.BaseDeptService;
import com.example.demo.erp.entity.HandlQR;
import com.example.demo.erp.model.HandlQRModel;
import com.example.demo.erp.service.HandlQRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/handlQR")
public class HandlQRController {
    @Autowired
    private HandlQRService handlQRSvr;

    @Autowired
    private IAceCode iAceCode;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private BaseDeptService basDeptsvr;

    private static SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");

    //获取所有手工录入二维码单信息
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<HandlQRModel> page = new Page<>(current, size);
        IPage<HandlQRModel> pageList = handlQRSvr.getHandlQRList(page,ds);
        return R.ok().put("page", pageList);
    }

    //获取手工新增单号
    @RequestMapping(value = "getHandlQRNo", method = RequestMethod.GET)
    public R getPGRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "erpPlannerOrder");
        Date dt =new Date();
        String qrNum = "PLANX"+sdf1.format(dt)+"-"+code;
        return R.ok().put("qrNum",qrNum);
    }

    //新增记录
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody HandlQR instance) {
        List<Object> handlQR = handlQRSvr.listObjs(new QueryWrapper<HandlQR>().eq("fnumber", instance.getFnumber()));
        if (handlQR.size() > 0) {
            return R.error("编码已存在 不可重复使用");
        } else {
            //获取当前登录人的部门信息
            String docid = securityUtils.getCurrentUser().getPersonDocId();
            BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
            String deptCode = basdept.getCode();

            instance.setCreater(securityUtils.getCurrentUser().getRealName());
            instance.setCreatetime(new Date());
            instance.setDept(deptCode);
            if (handlQRSvr.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //修改记录
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody HandlQR instance)
    {
        QueryWrapper<HandlQR> wrapper = new QueryWrapper<>();
        wrapper.in("fnumber", instance.getFnumber());
        if (handlQRSvr.update(instance,wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //删除记录
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        ids = ids.substring(1,ids.length()-1);
        QueryWrapper<HandlQR> wrapper = new QueryWrapper<>();
        wrapper.eq("id", ids);
        if (handlQRSvr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
