package com.example.demo.check.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.Military;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface MilitaryService extends IBaseService<Military> {

    IPage<Military> queryMilitaryList(Page<Military> page, List<String> idList, String search);

    Military getMilitaryInfo(String id);

}