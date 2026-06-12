package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.Papers;
import com.example.demo.trainmanage.model.PapersModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface PapersMapper extends BaseMapper<Papers> {
    //  试卷清单
    IPage<PapersModel> queryPapers(Page<PapersModel> page, @Param("searchModel") PapersModel search);
    //  导出按条件搜索的所有数据
    List<PapersModel> getAlltoExcel(@Param("searchModel") PapersModel searchModel);

    //新增考试人员范围
    void insertRanges(@Param("ranges") String ranges,@Param("plimit") int plimit);
    //新增考试分数
    void insertScore(@Param("pid") String pid,
                     @Param("effecttime") Date effecttime,
                     @Param("invalidtime") Date invalidtime,
                     @Param("ranges") String ranges,
                     @Param("pname") String pname);
    //修改考试分数
    void updateScore(@Param("pid") String pid,
                     @Param("effecttime") Date effecttime,
                     @Param("invalidtime") Date invalidtime);
    //删除考试分数
    void deleteScore(@Param("pid") String pid);
}
