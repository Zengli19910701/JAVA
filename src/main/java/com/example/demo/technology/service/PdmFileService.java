package com.example.demo.technology.service;


import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.PdmFileinfo;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PdmFileService extends IBaseService<PdmFileinfo> {

}
