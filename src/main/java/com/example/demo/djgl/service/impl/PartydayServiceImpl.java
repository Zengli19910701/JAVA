package com.example.demo.djgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.djgl.entity.Partyday;
import com.example.demo.djgl.entity.PartydayContent;
import com.example.demo.djgl.entity.PartydayMonth;
import com.example.demo.djgl.mapper.PartydayMapper;
import com.example.demo.djgl.model.PartydayModel;
import com.example.demo.djgl.service.PartydayService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class PartydayServiceImpl extends BaseServiceImpl<PartydayMapper, Partyday> implements PartydayService {
    //  党日活动文件列表
    public IPage<PartydayModel> queryFileList(Page<PartydayModel> page, PartydayModel searchModel){
        return baseMapper.queryFileList(page, searchModel);
    }

    //添加党日活动日期
    public void insertPartyday(long year, long month, String remark){
        baseMapper.insertPartyday(year, month, remark);
    }
    //添加党日活动内容
    public void insertPartydaycontent(long partydayId, long fileId){
        baseMapper.insertPartydaycontent(partydayId, fileId);
    }

    //删除党日活动日期
    public void deletePartyday(long partydayId){
        baseMapper.deletePartyday(partydayId);
    }
    //删除党日活动内容
    public void deletePartydaycontent(long fileId){
        baseMapper.deletePartydaycontent(fileId);
    }

    //查询党日活动日期
    public PartydayMonth queryPartydayMonth(long partydayId){
        return baseMapper.queryPartydayMonth(partydayId);
    }
    //查询党日活动日期与内容的联系
    public PartydayContent queryPartydayContent(long fileId){
        return baseMapper.queryPartydayContent(fileId);
    }
    //查询党日活动日期与内容的联系,按党日活动日期id
    public List<PartydayContent> queryPartydayContentBypID(long partydayId){
        return baseMapper.queryPartydayContentBypID(partydayId);
    }
    //按日期查询党日活动日期
    public PartydayMonth queryPartydayMonthBymonth(long year,long month){
        return baseMapper.queryPartydayMonthBymonth(year, month);
    }

    //  党日活动-学习资料文件列表
    public IPage<PartydayModel> queryChildrenList(Page<PartydayModel> page,PartydayModel searchModel){
        return baseMapper.queryChildrenList(page, searchModel);
    }
    //添加党日活动-学习资料文件
    public Boolean insertPartydayChildren(PartydayModel partydayModel){
        baseMapper.insertPartydayChildren(partydayModel);
        return true;
    }
    //删除党日活动-学习资料文件
    public Boolean deletePartydayChildren(long fileId){
        baseMapper.deletePartydayChildren(fileId);
        return true;
    }
}
