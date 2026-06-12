package com.example.demo.afterservice.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.afterservice.model.AttendanceModel;
import com.example.demo.afterservice.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/afterservice/Attendance")
public class AttendanceController {
    @Autowired
    private AttendanceService attendanceService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        AttendanceModel searchModel = JSONObject.parseObject(search,AttendanceModel.class);

        Page<AttendanceModel> page = new Page<>(current, size);
        IPage<AttendanceModel> pageList = attendanceService.queryAttendanceList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        AttendanceModel searchModel = JSONObject.parseObject(search,AttendanceModel.class);

        List<AttendanceModel> pageList = attendanceService.getAlltoExcel(searchModel);
        for (int i = 0; i < pageList.size(); i++) {
            if (pageList.get(i).getAttendanceType().equals("VALID")){
                pageList.get(i).setAttendanceType("有效卡");
            }else if (pageList.get(i).getAttendanceType().equals("INVALID")){
                pageList.get(i).setAttendanceType("无效卡");
            }
        }
        return R.ok().put("page", pageList);
    }
}
