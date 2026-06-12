package com.example.demo.afterservice.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.afterservice.entity.Attendance;
import com.example.demo.afterservice.mapper.AttendanceMapper;
import com.example.demo.afterservice.model.AttendanceModel;
import com.example.demo.afterservice.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class AttendanceServiceImpl extends BaseServiceImpl<AttendanceMapper, Attendance> implements AttendanceService {
    //  考勤查看
    public IPage<AttendanceModel> queryAttendanceList(Page<AttendanceModel> page, AttendanceModel search){
        return baseMapper.queryAttendanceList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<AttendanceModel> getAlltoExcel(AttendanceModel search){
        return baseMapper.getAlltoExcel(search);
    }
}
