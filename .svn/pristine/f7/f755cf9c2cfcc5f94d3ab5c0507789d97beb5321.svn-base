package com.example.demo.djgl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.djgl.entity.Partyday;
import com.example.demo.djgl.entity.PartydayContent;
import com.example.demo.djgl.entity.PartydayMonth;
import com.example.demo.djgl.model.PartydayModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface PartydayService extends IBaseService<Partyday> {
    //  党日活动文件列表
    IPage<PartydayModel> queryFileList(Page<PartydayModel> page, PartydayModel searchModel);

    //添加党日活动日期
    void insertPartyday(long year, long month, String remark);
    //添加党日活动内容
    void insertPartydaycontent(long partydayId, long fileId);

    //删除党日活动日期
    void deletePartyday(long partydayId);
    //删除党日活动内容
    void deletePartydaycontent(long fileId);

    //查询党日活动日期
    PartydayMonth queryPartydayMonth(long partydayId);
    //查询党日活动日期与内容的联系
    PartydayContent queryPartydayContent(long fileId);
    //查询党日活动日期与内容的联系,按党日活动日期id
    List<PartydayContent> queryPartydayContentBypID(long partydayId);
    //按日期查询党日活动日期
    PartydayMonth queryPartydayMonthBymonth(long year,long month);

    //  党日活动-学习资料文件列表
    IPage<PartydayModel> queryChildrenList(Page<PartydayModel> page,PartydayModel searchModel);
    //添加党日活动-学习资料文件
    Boolean insertPartydayChildren(PartydayModel partydayModel);
    //删除党日活动-学习资料文件
    Boolean deletePartydayChildren(long fileId);
}
