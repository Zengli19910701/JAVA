package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.Exam;
import com.example.demo.trainmanage.mapper.ExamMapper;
import com.example.demo.trainmanage.model.ExamModel;
import com.example.demo.trainmanage.service.ExamService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class ExamServiceImpl extends BaseServiceImpl<ExamMapper, Exam> implements ExamService {
    //  试题清单
    public IPage<ExamModel> queryExam(Page<ExamModel> page,ExamModel search){
        return baseMapper.queryExam(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<ExamModel> getAlltoExcel(ExamModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
    //  获取题目主题列表
    public List<ExamModel> getTopicList(){
        return baseMapper.getTopicList();
    }
}
