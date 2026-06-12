package com.example.demo.aiControl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.mapper.getInterfaceMapper;
import com.example.demo.aiControl.model.getInterfaceModel;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.aiControl.util.DateUtil;
import org.springframework.stereotype.Service;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@Service
//@DS("slave1")
public class getInterfaceServiceImpl extends BaseServiceImpl<getInterfaceMapper, getInterface> implements getInterfaceService
{
    @Override
    public IPage<getInterfaceModel> queryInterfaceDataList(Page<getInterfaceModel> page, String stime, String etime, String title) {
        //获取当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE,1);
        //赋值给默认查询结束时间
        Date d_etime = calendar.getTime();
        //赋值给默认查询开始时间（7天前）
        calendar.add(Calendar.DATE,-8);
        Date d_stime=calendar.getTime();

        if(!stime.isEmpty()&&stime!=null)
        {
            //特殊字符处理 2022-09-06T11:20:01 210
            stime = stime.replace("T"," ");
        }
        else
        {
            stime = DateUtil.rendersdf("yyyy-MM-dd").format(d_stime);
        }

        if(!etime.isEmpty()&&etime!=null)
        {
            etime = etime.replace("T"," ");
        }
        else
        {
            etime =DateUtil.rendersdf("yyyy-MM-dd").format(d_etime);
        }

        return baseMapper.queryInterfaceDataList(page,stime,etime,title);
    }


    @Override
    public int insMesLogs(String title,String text,String note)
    {
        return baseMapper.insMesLogs(title,text,note);
    }
}
