package com.example.demo.safaproduction.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.safaproduction.entity.yhd;
import com.example.demo.safaproduction.model.yhdModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface yhdService extends IBaseService<yhd> {
    //  月度隐患点信息表
    IPage<yhdModel> queryYhdList(Page<yhdModel> page,yhdModel searchModel);
    //  导出按条件搜索的所有数据
    List<yhdModel> getAlltoExcel(yhdModel searchModel);
    //  导出按条件搜索的无照片的所有数据
    List<yhdModel> getWZPtoExcel(yhdModel searchModel);
}
