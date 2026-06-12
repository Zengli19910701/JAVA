package com.example.demo.production.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.entity.WorkHour;
import com.example.demo.production.service.WorkHourService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/workHour")
public class WorkHourController extends BaseController {
    @Autowired
    private WorkHourService workHourService;


    @RequestMapping(value = "queryWeekWorkHourByYear", method = RequestMethod.GET)
    public R queryWeekWorkHourByYear(@RequestParam Map<String, Object> params) {
        String year = params.get("year").toString();

        List<WorkHour> list = workHourService.queryWeekWorkHourByYear(year);
        List<String> xList = new ArrayList<>();
        List<Integer> yList = new ArrayList<>();

        for (int i = 1; i <= 53; i++) {
            Integer workHour = -1;
            for (WorkHour dou : list) {
                if (Integer.valueOf(dou.getCoordinateX()) == i) {
                    workHour = dou.getCoordinateY();
                }
            }
            if (workHour != -1) {
                xList.add("第" + i + "周");
                yList.add(workHour);
            } else {
                xList.add("第" + i + "周");
                yList.add(0);
            }
        }
        return R.ok().put("xList", xList).put("yList", yList);
    }

    @RequestMapping(value = "queryQuarterWorkHourByYear", method = RequestMethod.GET)
    public R queryQuarterWorkHourByYear(@RequestParam Map<String, Object> params) {
        String year = params.get("year").toString();
        List<WorkHour> list = workHourService.queryQuarterWorkHourByYear(year);
        List<String> xList = new ArrayList<>();
        List<Integer> yList = new ArrayList<>();

        for (int i = 1; i <= 4; i++) {
            Integer workHour = -1;
            for (WorkHour dou : list) {
                if (Integer.valueOf(dou.getCoordinateX()) == i) {
                    workHour = dou.getCoordinateY();
                }
            }
            if (workHour != -1) {
                xList.add("第" + i + "季度");
                yList.add(workHour);
            } else {
                xList.add("第" + i + "季度");
                yList.add(0);
            }
        }
        return R.ok().put("xList", xList).put("yList", yList);
    }

    @RequestMapping(value = "queryMonthWorkHourByYear", method = RequestMethod.GET)
    public R queryMonthWorkHourByYear(@RequestParam Map<String, Object> params) {
        String year = params.get("year").toString();

        List<WorkHour> list = workHourService.queryMonthWorkHourByYear(year);
        List<String> xList = new ArrayList<>();
        List<Integer> yList = new ArrayList<>();

        for (int i = 1; i <= 12; i++) {
            Integer workHour = -1;
            for (WorkHour dou : list) {
                if (Integer.valueOf(dou.getCoordinateX()) == i) {
                    workHour = dou.getCoordinateY();
                }
            }
            if (workHour != -1) {
                xList.add("第" + i + "月");
                yList.add(workHour);
            } else {
                xList.add("第" + i + "月");
                yList.add(0);
            }
        }
        return R.ok().put("xList", xList).put("yList", yList);
    }


    @RequestMapping(value = "queryWorkHourByErpOrder", method = RequestMethod.GET)
    public R queryWorkHourByErpOrder(@RequestParam Map<String, Object> params) {
        String year = params.get("year").toString();

        List<WorkHour> list = workHourService.queryWorkHourByErpOrder(year);
        List<String> xList = new ArrayList<>();
        List<Integer> yList = new ArrayList<>();
        for (WorkHour dou : list) {
            xList.add(dou.getCoordinateX());
            yList.add(dou.getCoordinateY());
        }
        return R.ok().put("xList", xList).put("yList", yList);
    }
}
