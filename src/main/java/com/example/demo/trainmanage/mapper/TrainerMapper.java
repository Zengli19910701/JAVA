package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.Trainer;
import com.example.demo.trainmanage.model.TrainerModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TrainerMapper extends BaseMapper<Trainer> {
    //  培训人员清单
    IPage<TrainerModel> queryTrainerList(Page<TrainerModel> page, @Param("searchModel") TrainerModel search);
    //  导出按条件搜索的所有数据
    List<TrainerModel> getAlltoExcel(@Param("searchModel") TrainerModel searchModel);
}
