package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.model.BasSingleinfoModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface BasSingleinfoService extends IBaseService<BasSingleinfo> {
    //  单件信息列表
    IPage<BasSingleinfoModel> querySingleinfoList(Page<BasSingleinfoModel> page,String search);

    //查询单件信息对应的报检数据
    List<Map<String, Object>> getCheckListByLaid(String laid);

    // 工序单件报检数量
    int getSingleCheckedCount(String laId);
}
