package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRouteMaterial;
import com.example.demo.basic.model.BasRouteMaterialModel;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Transactional
public interface BasRouteMaterialService extends IBaseService<BasRouteMaterial>
{
    //增加工序下的备料
    boolean addRouteMaterial(@RequestBody Map<String, Object> params);

    //删除工序小的备料
    boolean deleteProcessMaterial(String[] ids);

    //根据工艺路线ID和工序ID查询备料清单
    List<BasRouteMaterialModel> queryBasRouteMaterialList(String routeid,String gxid);

}
