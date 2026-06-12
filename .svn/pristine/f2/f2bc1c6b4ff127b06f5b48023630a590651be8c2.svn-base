package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.entity.BasKuAddress;
import com.example.demo.basic.model.BasKuAddressModel;
import com.example.demo.basic.service.BasKuAddressService;
import com.example.demo.basic.service.BaseDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.UnsupportedEncodingException;
import java.util.List;

@RestController
@RequestMapping("/basKuAddress")
public class BasKuAddressController {
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private BaseDeptService basDeptsvr;

    @Autowired
    private BasKuAddressService basKWSvr;

    //获取所有手工录入二维码单信息
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        Page<BasKuAddressModel> page = new Page<>(current, size);
        IPage<BasKuAddressModel> pageList = basKWSvr.getKuAddressList(page,ds,deptCode);
        return R.ok().put("page", pageList);
    }

    //新增记录
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasKuAddress instance) {
        List<Object> kw = basKWSvr.listObjs(new QueryWrapper<BasKuAddress>().eq("kwnum", instance.getKwnum()));
        if (kw.size() > 0) {
            return R.error("库位编码已存在 不可重复使用");
        } else {
            //获取当前登录人的部门信息
            String docid = securityUtils.getCurrentUser().getPersonDocId();
            BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
            String deptCode = basdept.getCode();
            String deptName = basdept.getName();
            instance.setDeptnum(deptCode);
            instance.setDeptname(deptName);
            if (basKWSvr.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //修改记录
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasKuAddress instance)
    {
        QueryWrapper<BasKuAddress> wrapper = new QueryWrapper<>();
        wrapper.eq("id", instance.getId());
        if (basKWSvr.update(instance,wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //删除记录
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        ids = ids.substring(1,ids.length()-1);
        QueryWrapper<BasKuAddress> wrapper = new QueryWrapper<>();
        wrapper.eq("id", ids);
        if (basKWSvr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
