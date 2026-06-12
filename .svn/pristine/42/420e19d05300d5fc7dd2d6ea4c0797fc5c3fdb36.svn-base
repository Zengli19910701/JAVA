package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.csicit.ace.common.pojo.domain.SysJobCalendarDO;
import com.example.demo.storage.entity.SysJobCalendarDO;
import com.csicit.ace.common.utils.UuidUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.mapper.SysJobCalendarMapper;
//import com.csicit.ace.data.persistent.mapper.SysJobCalendarMapper;
//import com.csicit.ace.data.persistent.service.impl.BaseServiceImpl;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.service.SysJobCalendarService;
//import com.csicit.ace.platform.core.service.SysJobCalendarService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

//import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
//import com.example.demo.storage.entity.OutStorage;
//import com.example.demo.storage.mapper.OutStorageMapper;
//import com.example.demo.storage.model.NowStorageDetailModel;
//import com.example.demo.storage.model.OutStorageDetailModel;
//import com.example.demo.storage.service.OutStorageService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;

@Service("sysJobCalendarService")
public class SysJobCalendarServiceImpl extends BaseServiceImpl<SysJobCalendarMapper, SysJobCalendarDO> implements SysJobCalendarService {
    public  List<String>  getHasWorkYearList(String orgId) {
        List<String> years = new ArrayList<>(16);
        List<SysJobCalendarDO> aa = (List) list((Wrapper) (new QueryWrapper())
                .eq("organization_id", orgId));
//        aa.stream().map(SysJobCalendarDO->SysJobCalendarDO.getYear).collect(
//                Collectors.toList()).stream().distinct().forEach(year -> years.add(year.toString()));
        return years;
    }

    public R getWorkDayDataList(Map<String, Object> params) {
        List<SysJobCalendarDO> currentMonthToDays = new ArrayList<>(16);
        List<SysJobCalendarDO> previousMonthToDays = new ArrayList<>(16);
        List<SysJobCalendarDO> nextMonthToDays = new ArrayList<>(16);
        String orgId = (String)params.get("orgId");
        Integer year = (Integer)params.get("currentYear");
        Integer month = (Integer)params.get("currentMonth");
        if (1 < month.intValue() && month.intValue() < 12) {
            previousMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", Integer.valueOf(month.intValue() - 1))));
            currentMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", month)));
            nextMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", Integer.valueOf(month.intValue() + 1))));
        } else if (month.intValue() == 1) {
            previousMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", Integer.valueOf(year.intValue() - 1)))
                    .eq("month", Integer.valueOf(12))));
            currentMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", month)));
            nextMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", Integer.valueOf(month.intValue() + 1))));
        } else if (month.intValue() == 12) {
            previousMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", Integer.valueOf(month.intValue() - 1))));
            currentMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", year))
                    .eq("month", month)));
            nextMonthToDays.addAll(list((Wrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId))
                    .eq("year", Integer.valueOf(year.intValue() + 1)))
                    .eq("month", Integer.valueOf(1))));
        }
        return R.ok().put("previousMonthToDays", previousMonthToDays).put("currentMonthToDays", currentMonthToDays)
                .put("nextMonthToDays", nextMonthToDays);
    }

    public boolean setWorkState(Map<String, Object> params) {
        String orgId = (String)params.get("orgId");
        Integer year = (Integer)params.get("currentYear");
        Integer month = (Integer)params.get("currentMonth");
        Integer clickDay = (Integer)params.get("clickDay");
        SysJobCalendarDO sysJobCalendarDO = (SysJobCalendarDO)getOne((Wrapper)((QueryWrapper)((QueryWrapper)((QueryWrapper)(new QueryWrapper())
                .eq("organization_id", orgId)).eq("year", year)).eq("month", month))
                .eq("day", clickDay));
        if (sysJobCalendarDO == null)
            return true;
        if (sysJobCalendarDO.getState().intValue() == 0) {
            sysJobCalendarDO.setState(Integer.valueOf(1));
        } else {
            sysJobCalendarDO.setState(Integer.valueOf(0));
        }
        if (!updateById(sysJobCalendarDO))
            return false;
        return true;
    }

    public boolean setWorkDay(Map<String, Object> params) {
        String orgId = (String)params.get("orgId");
        int year = ((Integer)params.get("year")).intValue();
        int count = count((Wrapper)((QueryWrapper)(new QueryWrapper())
                .eq("organization_id", orgId)).eq("year", Integer.valueOf(year)));
        if (count > 0)
            if (!remove((Wrapper)((QueryWrapper)(new QueryWrapper())
                    .eq("organization_id", orgId)).eq("year", Integer.valueOf(year))))
                return false;
        List<String> lDates = findDates(getYearFirst(year), getYearLast(year));
        List<String> restDateList = getRestDateList(params);
        List<SysJobCalendarDO> sysJobCalendarDOS = new ArrayList<>(16);
        lDates.stream().forEach(lDate -> {
            SysJobCalendarDO sysJobCalendarDO = new SysJobCalendarDO();
            sysJobCalendarDO.setId(UuidUtils.createUUID());
            sysJobCalendarDO.setOrganizationId(orgId);
            sysJobCalendarDO.setYear(lDate.substring(0, 4));
            sysJobCalendarDO.setMonth(lDate.substring(4, 6));
            sysJobCalendarDO.setDay(lDate.substring(6, 8));
            if (restDateList.contains(lDate)) {
                sysJobCalendarDO.setState(Integer.valueOf(1));
            } else {
                sysJobCalendarDO.setState(Integer.valueOf(0));
            }
            sysJobCalendarDOS.add(sysJobCalendarDO);
        });
        if (sysJobCalendarDOS.size() > 0 &&
                !saveBatch(sysJobCalendarDOS))
            return false;
        return true;
    }

    private List<String> getRestDateList(Map<String, Object> params) {
        List<String> restDateList = new ArrayList<>(16);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        int year = ((Integer)params.get("year")).intValue();
        List<String> type = (List<String>)params.get("type");
        List<String> restValue1 = (List<String>)params.get("restValue1");
        List<LinkedHashMap> dynamicItems = (List<LinkedHashMap>)params.get("dynamicItems");
        try {
            if (restValue1 != null && restValue1.size() > 0)
                restDateList.addAll(findDates(sdf.parse(restValue1.get(0)), sdf.parse(restValue1
                        .get(1))));
            if (dynamicItems != null && dynamicItems.size() > 0)
                dynamicItems.stream().forEach(dynamicItem -> {
                    try {
                        restDateList.addAll(findDates(sdf.parse((String)dynamicItem.get("key")), sdf.parse((String)dynamicItem.get("value"))));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                });
        } catch (ParseException e) {
            e.printStackTrace();
        }
        List<String> sundayList = new ArrayList<>(16);
        List<String> saturdayList = new ArrayList<>(16);
        Calendar calendar = new GregorianCalendar(year, 0, 1);
        int i = 1;
        while (calendar.get(1) < year + 1) {
            calendar.set(3, i++);
            calendar.set(7, 1);
            if (calendar.get(1) == year)
                sundayList.add(sdf.format(calendar.getTime()));
            calendar.set(7, 7);
            if (calendar.get(1) == year)
                saturdayList.add(sdf.format(calendar.getTime()));
        }
        if (type.contains("sunday"))
            restDateList.addAll(sundayList);
        if (type.contains("saturday"))
            restDateList.addAll(saturdayList);
        return restDateList;
    }

    private List<String> findDates(Date dBegin, Date dEnd) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        List<String> lDate = new ArrayList<>(16);
        lDate.add(sdf.format(dBegin));
        Calendar calBegin = Calendar.getInstance();
        calBegin.setTime(dBegin);
        Calendar calEnd = Calendar.getInstance();
        calEnd.setTime(dEnd);
        while (dEnd.after(calBegin.getTime())) {
            calBegin.add(5, 1);
            lDate.add(sdf.format(calBegin.getTime()));
        }
        return lDate;
    }

    private Date getYearFirst(int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, year);
        Date currYearFirst = calendar.getTime();
        return currYearFirst;
    }

    private Date getYearLast(int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, year);
        calendar.roll(6, -1);
        Date currYearLast = calendar.getTime();
        return currYearLast;
    }
}
//import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
//import com.example.demo.storage.entity.OutStorage;
//import com.example.demo.storage.mapper.OutStorageMapper;
//import com.example.demo.storage.model.NowStorageDetailModel;
//import com.example.demo.storage.model.OutStorageDetailModel;
//import com.example.demo.storage.service.OutStorageService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;
//
//@Service
//public class SysJobCalendarServiceImpl extends BaseServiceImpl<OutStorageMapper, OutStorage> implements OutStorageService {
//    //OutStorage 的列表
//    public List<OutStorage> queryOutStorageList(Map<String, Object> map) {
//        return baseMapper.queryOutStorageList(map);
//    }
//
//    public int totalOutStorage(Map<String, Object> map) {
//        return baseMapper.totalOutStorage(map);
//    }
//
//    public List<NowStorageDetailModel> queryNowStorageDetailList(Map<String, Object> map) {
//        return baseMapper.queryNowStorageDetailList(map);
//    }
//    public int totalNowStorageDetail(Map<String, Object> map) {
//        return baseMapper.totalNowStorageDetail(map);
//    }
//
//    public List<OutStorageDetailModel> queryOutStorageDetailByOutStorageId(String outStorageId) {
//        return baseMapper.queryOutStorageDetailByOutStorageId(outStorageId);
//    }
//
//}