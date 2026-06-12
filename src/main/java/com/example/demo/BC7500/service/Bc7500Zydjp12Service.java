package com.example.demo.BC7500.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.BC7500.entity.Bc7500Zydjp12;

import javax.transaction.Transactional;

@Transactional
public interface Bc7500Zydjp12Service extends IService<Bc7500Zydjp12> {

    IPage<Bc7500Zydjp12> getHistoryList(Page<Bc7500Zydjp12> page, String stime, String etime);
}
