package com.example.demo.BC7500.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.BC7500.entity.Bc7500DevOpsPlan;
import com.example.demo.BC7500.model.Bc7500DevOpsPlanModel;

import javax.transaction.Transactional;

@Transactional
public interface Bc7500DevOpsPlanService extends IService<Bc7500DevOpsPlan> {

    IPage<Bc7500DevOpsPlanModel> getList(Page<Bc7500DevOpsPlanModel> page, String stime, String etime);
}
