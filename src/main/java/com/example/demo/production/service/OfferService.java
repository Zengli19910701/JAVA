package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.Offer;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface OfferService extends IBaseService<Offer> {
}