package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasRouteMaterial;
import com.example.demo.basic.mapper.BasRouteMaterialMapper;
import com.example.demo.basic.model.BasInventoryModel;
import com.example.demo.basic.model.BasRouteMaterialModel;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.basic.service.BasRoueteProcessService;
import com.example.demo.basic.service.BasRouteMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class BasRouteMaterialServiceImpl  extends BaseServiceImpl<BasRouteMaterialMapper, BasRouteMaterial>
        implements BasRouteMaterialService
{
    @Autowired
    BasInventoryService basInventoryService;

    @Autowired
    BasRouteMaterialService basRouteMaterialService;

    @Autowired
    BasRoueteProcessService basRoueteProcessService;

    @Autowired
    BasRouteMaterialMapper basRouteMaterialMapper;

    public  boolean addRouteMaterial(@RequestBody Map<String, Object> params)
    {
        String basRouteId = params.get("routeId").toString();
        String gxId = params.get("gxId").toString();
        String materialIds = params.get("materialIds").toString();
//        String materialNames = params.get("materialName").toString();
//        String materialStds = params.get("materialStd").toString();
//        String materialBselfs = params.get("materialBself").toString();

        List<String> listId = Arrays.asList(materialIds.split(","));
//        List<String> listName = Arrays.asList(materialNames.split(","));
//        List<String> listStd = Arrays.asList(materialStds.split(","));
//        List<String> listBself = Arrays.asList(materialBselfs.split(","));

        try {
            for ( int i=0;i< listId.size();i++)
            {
                String id = listId.get(i);
                BasRouteMaterial instance = new BasRouteMaterial();

//                BasInventoryModel basInventoryModel = basInventoryService.queryInventoryBycode(id);
//
//                instance.setRouteId(basRouteId);
//                instance.setGxId(gxId);
//                instance.setCinvcode(id);
//                instance.setCinvname(basInventoryModel.getCInvName());
//                instance.setCinvstd(basInventoryModel.getCInvStd());
//                instance.setBself(basInventoryModel.getBself());
                basRouteMaterialService.save(instance);
            }

            basRoueteProcessService.markMaterial(basRouteId,gxId,"1");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

    public boolean deleteProcessMaterial(String[] ids){
        try
        {
            List<String> list = Arrays.asList(ids);

            String routeId = "";
            String gxId = "";
            BasRouteMaterial basRouteMaterial=basRouteMaterialMapper.selectById(list.get(0));
            if(basRouteMaterial!=null)
            {
                routeId = basRouteMaterial.getRouteId();
                gxId = basRouteMaterial.getGxId();
            }

            for (String dou : list)
            {
                basRouteMaterialService.removeById(dou);
            }
            basRoueteProcessService.markMaterial(routeId,gxId,"0");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

    public List<BasRouteMaterialModel> queryBasRouteMaterialList(String routeid,String gxid)
    {
        return baseMapper.queryBasRouteMaterialList(routeid,gxid);
    }
}
