package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.MotoSeriCode;
import com.example.demo.production.entity.ProcCheck;
import com.example.demo.production.model.MotoSeriCodeModel;
import com.example.demo.production.model.ProcCheckModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface MotoSeriCodeService extends IBaseService<MotoSeriCode> {

    IPage<MotoSeriCodeModel> getMotoSeriCodeList(Page<MotoSeriCodeModel> page, String search);
}