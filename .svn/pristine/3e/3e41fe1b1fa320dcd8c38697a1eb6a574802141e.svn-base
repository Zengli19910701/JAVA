package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.WxjlList;
import com.example.demo.device.model.WxjlListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WxjlListService extends IBaseService<WxjlList> {

    IPage<WxjlListModel> queryWxjlList(Page<WxjlListModel> page, String gdzcbh, String search);

}