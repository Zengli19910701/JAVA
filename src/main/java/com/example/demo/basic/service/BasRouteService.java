package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRoute;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Transactional
public interface BasRouteService extends IBaseService<BasRoute> {

    List<InventoryCategoryTreeModel> queryTree();

    boolean processMove(Map<String, Object> map);

    List<BasRoute> queryBasRouteList(Map<String, Object> map);

    boolean addRouteProcess(@RequestBody Map<String, Object> params);

    boolean deleteProcess(String[] ids);
}
