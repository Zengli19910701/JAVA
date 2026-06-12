package com.example.demo.aps.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsManuProcess;
import com.example.demo.aps.model.ApsManuProcessModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ApsManuProcessService extends IBaseService<ApsManuProcess> {
    //获取派工任务列表
    IPage<ApsManuProcessModel> getManuProcessList(Page<ApsManuProcessModel> page, String search, String deptcode);

    //获取单个派工任务信息
    ApsManuProcessModel getManuProcessByID(String id);

    //根据部门编码和用户编码查询派工任务
    IPage<ApsManuProcessModel> getManuProcListByNum(Page<ApsManuProcessModel> page, String search,
                                                 String deptcode, String usernum);

    //获取ManuBom派工任务列表
    IPage<ApsManuProcessModel> getManuBomProcessList(Page<ApsManuProcessModel> page, String search, String olCodice);
}
