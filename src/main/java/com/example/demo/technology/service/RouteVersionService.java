package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.RouteVersion;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RouteVersionService extends IBaseService<RouteVersion> {
}