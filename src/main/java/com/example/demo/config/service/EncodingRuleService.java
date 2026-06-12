package com.example.demo.config.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.config.entity.EncodingRule;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface EncodingRuleService extends IBaseService<EncodingRule> {
    //通过编码规则返回编码
    String getEncodingByRules(String id);

    String getCodeByIdAndType(String id, String type);

    void addEncodingRule(String id, String prefix, String timeFormat, String ruleName, String type, Integer numDigit, Integer numStep, Integer nowNum, Integer hideFlag);
}