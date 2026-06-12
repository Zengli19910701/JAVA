package com.example.demo.technology.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.TecTempChanGxzb;
import com.example.demo.technology.entity.TecTempChanged;
import com.example.demo.technology.model.TecTempChanGxzbModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface TecTempChanGxzbService extends IBaseService<TecTempChanGxzb> {

    IPage<TecTempChanGxzbModel> getTempChangeGxzbList(Page<TecTempChanGxzbModel> page,String search,String parentid);

}
