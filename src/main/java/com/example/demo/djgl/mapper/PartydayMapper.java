package com.example.demo.djgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.djgl.entity.Partyday;
import com.example.demo.djgl.entity.PartydayContent;
import com.example.demo.djgl.entity.PartydayMonth;
import com.example.demo.djgl.model.PartydayModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PartydayMapper extends BaseMapper<Partyday> {
    //  党日活动文件列表
    IPage<PartydayModel> queryFileList(Page<PartydayModel> page, @Param("searchModel") PartydayModel searchModel);

    //添加党日活动日期
    void insertPartyday(@Param("year") long year,@Param("month") long month,@Param("remark") String remark);
    //添加党日活动内容
    void insertPartydaycontent(@Param("partydayId") long partydayId,@Param("fileId") long fileId);

    //删除党日活动日期
    void deletePartyday(@Param("partydayId") long partydayId);
    //删除党日活动内容
    void deletePartydaycontent(@Param("fileId") long fileId);

    //查询党日活动日期
    PartydayMonth queryPartydayMonth(@Param("partydayId") long partydayId);
    //查询党日活动日期与内容的联系
    PartydayContent queryPartydayContent(@Param("fileId") long fileId);
    //查询党日活动日期与内容的联系,按党日活动日期id
    List<PartydayContent> queryPartydayContentBypID(@Param("partydayId") long partydayId);
    //按日期查询党日活动日期
    PartydayMonth queryPartydayMonthBymonth(@Param("year") long year,@Param("month") long month);

    //  党日活动-学习资料文件列表
    IPage<PartydayModel> queryChildrenList(Page<PartydayModel> page, @Param("searchModel") PartydayModel searchModel);
    //添加党日活动-学习资料文件
    Boolean insertPartydayChildren(@Param("partydayModel") PartydayModel partydayModel);
    //删除党日活动-学习资料文件
    Boolean deletePartydayChildren(@Param("fileId") long fileId);
}
