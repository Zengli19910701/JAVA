package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.Papers;
import com.example.demo.trainmanage.mapper.PapersMapper;
import com.example.demo.trainmanage.model.PapersModel;
import com.example.demo.trainmanage.service.PapersService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@DS("slave1")
@Service
public class PapersServiceImpl extends BaseServiceImpl<PapersMapper, Papers> implements PapersService {
    //  试卷清单
    public IPage<PapersModel> queryPapers(Page<PapersModel> page, PapersModel search){
        return baseMapper.queryPapers(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<PapersModel> getAlltoExcel(PapersModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }

    //新增考试人员范围
    public void insertRanges(String ranges,int plimit){
        baseMapper.insertRanges(ranges, plimit);
    }
    //修改考试分数
    public void insertScore(String pid, Date effecttime, Date invalidtime, String ranges, String pname){
        baseMapper.insertScore(pid, effecttime, invalidtime, ranges, pname);
    }
    //修改考试分数
    public void updateScore(String pid,Date effecttime,Date invalidtime){
        baseMapper.updateScore(pid, effecttime, invalidtime);
    }
    //删除考试分数
    public void deleteScore(String pid){
        baseMapper.deleteScore(pid);
    }
}
