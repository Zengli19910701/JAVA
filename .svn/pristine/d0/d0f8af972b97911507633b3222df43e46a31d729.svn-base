package com.example.demo.afterservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.afterservice.entity.Attendance;
import com.example.demo.afterservice.model.AttendanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AttendanceMapper extends BaseMapper<Attendance> {
    //  考勤查看
    IPage<AttendanceModel> queryAttendanceList(Page<AttendanceModel> page, @Param("searchModel") AttendanceModel search);
    //  导出按条件搜索的所有数据
    List<AttendanceModel> getAlltoExcel(@Param("searchModel") AttendanceModel search);
}
