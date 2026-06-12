package com.example.demo.station.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface IWipTaskReceiveMaterialService extends IBaseService<WipTaskReceiveMaterial> {
}
