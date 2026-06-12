package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.Trainer;
import com.example.demo.trainmanage.mapper.TrainerMapper;
import com.example.demo.trainmanage.model.TrainerModel;
import com.example.demo.trainmanage.service.TrainerService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class TrainerServiceImpl extends BaseServiceImpl<TrainerMapper, Trainer> implements TrainerService {
    //  培训人员清单
    public IPage<TrainerModel> queryTrainerList(Page<TrainerModel> page, TrainerModel search){
        return baseMapper.queryTrainerList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<TrainerModel> getAlltoExcel(TrainerModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
