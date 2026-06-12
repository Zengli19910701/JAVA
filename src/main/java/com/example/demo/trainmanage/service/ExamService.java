package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.Exam;
import com.example.demo.trainmanage.model.ExamModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ExamService extends IBaseService<Exam> {
    //  试题清单
    IPage<ExamModel> queryExam(Page<ExamModel> page,ExamModel search);
    //  导出按条件搜索的所有数据
    List<ExamModel> getAlltoExcel(ExamModel searchModel);
    //  获取题目主题列表
    List<ExamModel> getTopicList();
}
