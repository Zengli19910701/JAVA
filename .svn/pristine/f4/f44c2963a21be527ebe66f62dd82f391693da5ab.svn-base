package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsManuProcess;
import com.example.demo.aps.model.ApsManuProcessModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApsManuProcessMapper extends BaseMapper<ApsManuProcess> {
    //获取派工任务列表
    IPage<ApsManuProcessModel> getManuProcessList(Page<ApsManuProcessModel> page,
                                               @Param("search") String search, @Param("deptcode") String deptcode);
    //获取单个派工任务信息
    ApsManuProcessModel getManuProcessByID(@Param("id") String id);

    //根据部门编码和用户编码查询派工任务
    IPage<ApsManuProcessModel> getManuProcListByNum(Page<ApsManuProcessModel> page,
                                                 @Param("search") String search,
                                                 @Param("deptcode") String deptcode,
                                                 @Param("usernum") String usernum);

    //获取manubom派工任务列表
    IPage<ApsManuProcessModel> getManuBomProcessList(Page<ApsManuProcessModel> page,
                                                  @Param("search") String search, @Param("olCodice") String olCodice);

}
