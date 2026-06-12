package com.example.demo.aiControl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.model.getInterfaceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

@Mapper
public interface getInterfaceMapper extends BaseMapper<getInterface>
{
    //接口信息列表
    IPage<getInterfaceModel> queryInterfaceDataList(Page<getInterfaceModel> page, @Param("stime") String stime,
                                                    @Param("etime") String etime,@Param("title") String title);

    //添加日志记录
    int insMesLogs(@Param("title") String title,@Param("text") String text,@Param("note") String note);
}
