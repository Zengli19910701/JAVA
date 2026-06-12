package com.example.demo.basic.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.entity.BasDevice;
import com.example.demo.basic.model.BasDevPeopleModel;
import com.example.demo.basic.model.BasDeviceModel;
import com.example.demo.basic.service.BasDevPeopleService;
import com.example.demo.basic.service.BasDeviceService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import org.dom4j.DocumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.UnsupportedEncodingException;
import java.util.*;

@RestController
@RequestMapping("/basDevice")
public class BasDeviceController {
    //设备信息
    @Autowired
    private BasDeviceService basDevSvr;

    @Autowired
    private SecurityUtils securityUtils;

    //设备人员信息
    @Autowired
    private BasDevPeopleService basDevPeopleSvr;

    @Autowired
    private IUser iUser;

    //调用接口
    @Autowired
    private getInterfaceService getInterfaceService;

    //获取所有派工任务信息
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<BasDeviceModel> page = new Page<>(current, size);
        IPage<BasDeviceModel> pageList = basDevSvr.queryDeviceList(page, ds);
        return R.ok().put("page", pageList);

    }

    //根据设备编号获取绑定的人员信息
    @RequestMapping(value = "/people", method = RequestMethod.GET)
    public R getper(@RequestParam(value = "current", defaultValue = "1") Integer current,
                    @RequestParam(value = "size", defaultValue = "10") Integer size,
                    @RequestParam(value = "basDevId", required = false) String basDevId)
    {
        Page<BasDevPeopleModel> page = new Page<>(current, size);
        IPage<BasDevPeopleModel> pageList = basDevPeopleSvr.getPeopleByDevnum(page,basDevId);
        return R.ok().put("page", pageList);
    }

    //添加设备绑定的人员信息
    @RequestMapping(value = "addPeople", method = RequestMethod.POST)
    public R addTeamStaff(@RequestBody JSONObject jsonObject) {
        System.out.println("_____________");
        System.out.println(jsonObject);
        String basDevId = jsonObject.getString("basDevId");
        JSONArray jsonArray = JSONObject.parseArray(String.valueOf(jsonObject.getJSONObject("userList").getJSONArray("0")));

        List<BasDevPeople> addList = new ArrayList<>();

        for (Object dou : jsonArray) {
            //object遍历
            BasDevPeople basDevPeople = new BasDevPeople();
            basDevPeople.setDevnum(basDevId);
            basDevPeople.setCreatime(new Date());
            basDevPeople.setCreator(securityUtils.getCurrentUser().getUserName());
            String userId = String.valueOf(JSONObject.parseObject(dou.toString()).get("id"));
            SysUserDO userDO = iUser.getUserById(userId);
            basDevPeople.setPersonid(userDO!=null?userDO.getUserName():"0");
            basDevPeople.setPersonname(userDO!=null?userDO.getRealName():"0");

            //查找数据库中同一设备下是否有同ID的人员信息，没有则加入到待写库列表，有则自动过滤
            List<BasDevPeople> ps = basDevPeopleSvr.list(new QueryWrapper<BasDevPeople>()
                    .eq("devnum", basDevPeople.getDevnum())
                    .eq("personid", basDevPeople.getPersonid())
            );
            if (ps.size() <1)
            {
                addList.add(basDevPeople);
            }
        }

        if(addList.size()>0 && basDevPeopleSvr.saveBatch(addList))
        {
            //调用主数据接口
//            getiInterface(basDevId);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
       else
        {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //移除设备绑定的人员信息
    @RequestMapping(value = "deletePeople", method = RequestMethod.DELETE)
    public R deletePeople(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasDevPeople> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasDevPeople basDevPeople = basDevPeopleSvr.getOne(new QueryWrapper<BasDevPeople>().eq("id", ids[0]));
        String basDevId = basDevPeople.getDevnum();
        if (basDevPeopleSvr.remove(wrapper)) {
            //调用主数据接口
//            getiInterface(basDevId);
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //拼接字符串
    public String getStr(String Id) {
        String returnValue = "";
        //设备信息
        QueryWrapper<BasDevice> wrapper = new QueryWrapper<>();
        wrapper.in("deviceid", Id);
        BasDevice device = basDevSvr.getOne(wrapper);
        //根据设备编号获取绑定的人员信息
        Page<BasDevPeopleModel> page = new Page<>(1, 1000);
        IPage<BasDevPeopleModel> pageList = basDevPeopleSvr.getPeopleByDevnum(page,Id);

        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<LIST>";
        xmlstr += "<F_Device_Man_Main>";
        xmlstr += "<FNUMBER>" + device.getDeviceid() + "</FNUMBER>";
        xmlstr += "<FNAME>" + device.getFname() + "</FNAME>";
        xmlstr += "<FWORKSHOPID>" + device.getDepartment() + "</FWORKSHOPID>";
        xmlstr += "<DATASTATUS>" + device.getIsseal() + "</DATASTATUS>";
        xmlstr += "<LIST>";
        for (BasDevPeopleModel people : pageList.getRecords()){
            xmlstr += "<EQUIMENT_PERSON>";
            xmlstr += "<FYGID>" + people.getPersonid() + "</FYGID>";
            xmlstr += "<FYGNAME>" + people.getPersonname() + "</FYGNAME>";
            xmlstr += "</EQUIMENT_PERSON>";
        }
        xmlstr += "</LIST>";
        xmlstr += "</F_Device_Man_Main>";
        xmlstr += "</LIST>";
        returnValue = xmlstr;
        return returnValue;
    }

    //调用主数据接口
    public void getiInterface(String Id) {
        String str = getStr(Id);
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.53:8081/cxf/GetMDMBaseInfos",
                "importDataProCodeAvailXML",
                "http://127.0.0.1:8080/webapp",//未修改
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("设备与人员关系接口调用", str, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("设备与人员关系接口调用", str, "失败");
            } else {
                getInterfaceService.insMesLogs("设备与人员关系接口调用", "调用主数据接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }
}
