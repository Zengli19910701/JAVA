package com.example.demo.afterservice.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.afterservice.entity.Attendance;
import com.example.demo.afterservice.model.AttendanceModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface AttendanceService extends IBaseService<Attendance> {
    //  考勤查看
    IPage<AttendanceModel> queryAttendanceList(Page<AttendanceModel> page,AttendanceModel search);
    //  导出按条件搜索的所有数据
    List<AttendanceModel> getAlltoExcel(AttendanceModel search);
}
