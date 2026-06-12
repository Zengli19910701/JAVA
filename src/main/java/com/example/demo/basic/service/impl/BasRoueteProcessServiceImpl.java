package com.example.demo.basic.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.entity.BasRoueteProcess;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.mapper.BasRoueteProcessMapper;
import com.example.demo.basic.model.BasRoueteProcessModel;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.basic.service.BasRoueteProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class BasRoueteProcessServiceImpl extends BaseServiceImpl<BasRoueteProcessMapper, BasRoueteProcess>
        implements BasRoueteProcessService
{
    @Autowired
    BasRoueteProcessService basRoueteProcessService;

    @Autowired
    BasRoueteProcessMapper basRoueteProcessMapper;

    @Autowired
    BasProcessService basProcessService;

    //工艺路线工序信息列表
    public IPage<BasRoueteProcessModel> queryBasRoueteProcessList(Page<BasRoueteProcessModel> page, String search, String routeId)
    {
        return baseMapper.queryBasRoueteProcessList(page, search,routeId);
    }

    //修改工序顺序
    public boolean processMove(Map<String, Object> map) {
        String moveFlag = map.get("moveFlag").toString();
        String routeProId = map.get("id").toString();
        BasRoueteProcess basRoueteProcess = basRoueteProcessService.getById(map.get("id").toString());
        String routeId = basRoueteProcess.getRouteId();
        String sequence = basRoueteProcess.getXh();
        //下移
        if (moveFlag.equals("-1"))
        {
            //后面工序号-1
            basRoueteProcessMapper.sideProcessXHReduceOne(routeId, sequence);
            //本工序号+1
            basRoueteProcessMapper.nowProcessXHPlusOne(routeProId);
            //重排末尾工序标识
            markEndProcess(routeId);
            return true;
        }
        else if (moveFlag.equals("1"))
        {//上移
            //后面工序号+1
            basRoueteProcessMapper.sideProcessXHPlusOne(routeId, sequence);
            //本工序号-1
            basRoueteProcessMapper.nowProcessXHReduceOne(routeProId);
            //重排末尾工序标识
            markEndProcess(routeId);
            return true;
        }
        else
        {
            return false;
        }
    }

    public boolean deleteProcess(String[] ids) {
        try {
            List<String> list = Arrays.asList(ids);
            String routeId="";
            for (String dou : list) {
                BasRoueteProcess basRoueteProcess = basRoueteProcessMapper.selectById(dou);
                routeId= basRoueteProcess.getRouteId();
                String sequence = basRoueteProcess.getXh();
                basRoueteProcessService.removeById(dou);
                largeProcessXHReduceOne(routeId, sequence);
            }
            //重排末尾工序标识
            markEndProcess(routeId);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

    public void largeProcessXHPlusN(String routeId, String sequence, String num)
    {
        baseMapper.largeProcessXHPlusN(routeId, sequence, num);
    }

    public void largeProcessXHReduceOne(String routeId, String sequence)
    {
        baseMapper.largeProcessXHReduceOne(routeId, sequence);
    }

    public boolean addRouteProcess(Map<String, Object> params)
    {
        String basRouteId = params.get("routeId").toString();
        String ids = params.get("gxId").toString();
        String isInsert = params.get("isInsert").toString();
        List<String> list = Arrays.asList(ids.split(","));
        String listNum = String.valueOf(list.size());
        Integer frontSequence;
        Integer maxSequence = findMaxXHByRouteId(basRouteId);
        if (isInsert.equals("1")) {
            frontSequence = Integer.parseInt(params.get("xh").toString());
            largeProcessXHPlusN(basRouteId, frontSequence.toString(), listNum);
        } else {
            frontSequence = maxSequence;
        }
        try {
            for ( int i=0;i< list.size();i++)
            {
                String dou = list.get(i);
                BasRoueteProcess instance = new BasRoueteProcess();
                BasProcess basProcess = basProcessService.getById(dou);
                if(basProcess!=null)
                {
                    instance.setGxNum(basProcess.getFnumber());
                    instance.setGxName(basProcess.getFname());
                    instance.setInspectionFlag("1");
                }
                instance.setRouteId(basRouteId);
                instance.setXh((++frontSequence).toString());
                instance.setGxId(dou);
                instance.setIsbl(0);
                if(i==list.size()-1)
                {
                    instance.setIsend(1);
                }
                else
                {
                    instance.setIsend(0);
                }
                basRoueteProcessService.save(instance);
            }
            markEndProcess(basRouteId);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

    public int findMaxXHByRouteId(String routeId) {
        return baseMapper.findMaxXHByRouteId(routeId);
    }

    public void markEndProcess(String routeId)
    {
        int xh = findMaxXHByRouteId(routeId);
        if(xh>1)
        {
            String maxXH = String.valueOf(xh);
            baseMapper.markEndProcess(routeId,maxXH);
            baseMapper.markNoEndProcess(routeId,maxXH);
        }
    }

    public void markMaterial(String routeId, String gxId,String bl)
    {
        baseMapper.markMaterial(routeId,gxId,bl);
    }

}
