package com.example.demo.station.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.WipPurchase;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface IWipPurchaseService extends IService<WipPurchase> {

    Page<WipPurchase> getWipPurchases(Page<WipPurchase> page, String userId);

    boolean addWipPurchase(WipPurchase wipPurchase);

    WipPurchase getDetail(String id);
}
