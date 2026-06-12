package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.Papers;
import com.example.demo.trainmanage.model.PapersModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Transactional
public interface PapersService extends IBaseService<Papers> {
    //  试卷清单
    IPage<PapersModel> queryPapers(Page<PapersModel> page, PapersModel search);
    //  导出按条件搜索的所有数据
    List<PapersModel> getAlltoExcel(PapersModel searchModel);

    //新增考试人员范围
    void insertRanges(String ranges,int plimit);
    //修改考试分数
    void insertScore(String pid, Date effecttime, Date invalidtime, String ranges, String pname);
    //修改考试分数
    void updateScore(String pid,Date effecttime,Date invalidtime);
    //删除考试分数
    void deleteScore(String pid);
}
