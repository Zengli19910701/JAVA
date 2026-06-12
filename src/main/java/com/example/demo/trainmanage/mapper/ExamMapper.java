package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.Exam;
import com.example.demo.trainmanage.model.ExamModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExamMapper extends BaseMapper<Exam> {
    //  试题清单
    IPage<ExamModel> queryExam(Page<ExamModel> page, @Param("searchModel") ExamModel search);
    //  导出按条件搜索的所有数据
    List<ExamModel> getAlltoExcel(@Param("searchModel") ExamModel searchModel);
    //  获取题目主题列表
    List<ExamModel> getTopicList();
}
