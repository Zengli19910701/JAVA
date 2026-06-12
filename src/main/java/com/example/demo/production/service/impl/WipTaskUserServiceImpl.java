package com.example.demo.production.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.WipTaskUser;
import com.example.demo.production.mapper.WipTaskUserMapper;
import com.example.demo.production.service.WipTaskUserService;
import org.springframework.stereotype.Service;

@Service
public class WipTaskUserServiceImpl extends BaseServiceImpl<WipTaskUserMapper, WipTaskUser> implements WipTaskUserService {
}