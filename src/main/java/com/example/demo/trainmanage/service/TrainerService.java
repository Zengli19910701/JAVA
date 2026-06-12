package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.Trainer;
import com.example.demo.trainmanage.model.TrainerModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface TrainerService extends IBaseService<Trainer> {
    //  培训人员清单
    IPage<TrainerModel> queryTrainerList(Page<TrainerModel> page,TrainerModel search);
    //  导出按条件搜索的所有数据
    List<TrainerModel> getAlltoExcel(TrainerModel searchModel);
}
