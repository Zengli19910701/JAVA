package com.example.demo.storage_a.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage_a.entity.A_StorageOLReport;
import com.example.demo.storage_a.model.A_StorageOLReportDetailModel;
import com.example.demo.storage_a.model.A_StorageOLReportModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface A_StorageOLReportMapper extends BaseMapper<A_StorageOLReport> {
    //  入库单列表
    List<A_StorageOLReportModel> queryStorageOLReportList(Map<String, Object> map);
    int totalStorageOLReport(Map<String, Object> map);

    //通过入库单ID 查询出 入库单详情
    List<A_StorageOLReportDetailModel> queryStorageOLReportDetailByStorageOLReportId(Map<String, Object> map);
    int totalStorageOLReportDetail(Map<String, Object> map);
}
