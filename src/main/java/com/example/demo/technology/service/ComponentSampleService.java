package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.ComponentSample;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ComponentSampleService extends IBaseService<ComponentSample> {
    boolean addComponentSample(ComponentSample componentSample);
}
