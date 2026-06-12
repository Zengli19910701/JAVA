package com.example.demo.abnormal.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;

import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.abnormal.entity.AbnManagement;
import com.example.demo.abnormal.model.AbnManagementModel;
import com.example.demo.abnormal.service.AbnManagementService;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.service.BaseDeptService;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/abnManagement")

public class AbnManagementController {

    private static SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");

    @Autowired
    private AbnManagementService abnManagementService;

    @Autowired
    private SecurityUtils securityUtils;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        AbnManagementModel searchModel = JSONObject.parseObject(search, AbnManagementModel.class);
        System.out.println(searchModel);
        System.out.println("________________");


        Page<AbnManagementModel> page = new Page<>(current, size);
        IPage<AbnManagementModel> pageList = abnManagementService.queryAbnManagementList(page, searchModel);
        System.out.println(pageList);
        System.out.println("_____________");
        return R.ok().put("page", pageList);
    }

    /**
     * 获取对应接收人
     * @param
     * @return
     */
    @RequestMapping(value = "getAcceptUser" ,method = RequestMethod.GET)
    public R getAcceptUser(@RequestParam(value = "aType") String aType) {
        List<Map<String, Object>> maps = new ArrayList<Map<String, Object>>();
        if(aType.length()>0){
            maps = abnManagementService.getaTypedata(aType);
        }
        return R.ok().put("page",maps.size()>0?maps.get(0):"");
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {

        AbnManagement abnManagement = abnManagementService.getById(id);
        System.out.println("id:"+id);
        return R.ok().put("instance", abnManagement);
    }

    @AceAuth("新增")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody AbnManagement instance)
    {
        instance.setCreateTime(new Date());
        instance.setCreateUser(securityUtils.getCurrentUser().getRealName());
        abnManagementService.save(instance);
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }

    @AceAuth("修改")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody AbnManagement instance)
    {
        instance.setCloseTime(new Date());
        if (abnManagementService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<AbnManagement> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        abnManagementService.remove(wrapper);
        if (abnManagementService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "/abnManagement/updateExceById",method = RequestMethod.POST)
    public R updateExceById(@RequestParam Map<String,String> param) {
        Map<String,String>  map = new HashMap<String,String>();
        if(param.containsKey("id")){
            if(param.get("id").length()>0){
                map.put("id",param.get("id"));
                abnManagementService.updateExceById(map);
                return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //获取申请单号
    @Autowired
    private IAceCode iAceCode;
    @Autowired
    private AbnManagementService abnManagementsvr;
    @RequestMapping(value = "getYcManager", method = RequestMethod.GET)

    public R getYcManager() {
        String code = iAceCode.getNextNum("znzz-szf-a", "ycManager");
        Date dt =new Date();
        String YcNum = "YC"+sdf1.format(dt)+code;
        return R.ok().put("YcNum",YcNum);
    }


    @AceAuth("getfname")
    @RequestMapping(value = "/getfname",method = RequestMethod.POST )
    public R getfname()
    {
        //list数组 <数据结构（model）>  数据命名 = 方法操作.赋值
        String department = securityUtils.getCurrentUser().getRealName();
        List<AbnManagementModel> abnManagementModelList = abnManagementService.querygetfname(department);
        return R.ok().put("instance", abnManagementModelList);
    }
}
