package com.example.demo.config.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.config.entity.EncodingRule;
import com.example.demo.config.mapper.EncodingRuleMapper;
import com.example.demo.config.service.EncodingRuleService;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;


@Service
public class EncodingRuleServiceImpl extends BaseServiceImpl<EncodingRuleMapper, EncodingRule> implements EncodingRuleService {

    public String getEncodingByRules(String id) {
        System.out.println(id);
        EncodingRule encodingRule = this.getById(id);
        String prefix = encodingRule.getPrefix();
        String timeFormat = encodingRule.getTimeFormat();
        Integer numDigit = encodingRule.getNumDigit();
        Integer numStep = encodingRule.getNumStep();
        Integer nowNum = encodingRule.getNowNum();

        String code = "";
        if (StringUtils.isNotEmpty(prefix)) {
            code += prefix;
        }
        if (StringUtils.isNotEmpty(timeFormat)) {
            Date dNow = new Date();
            SimpleDateFormat ft = new SimpleDateFormat(timeFormat);
            code += ft.format(dNow);
            ;//获取String类型的时间
        }
        if (numDigit > 0) {
            code += String.format("%0" + numDigit + "d", nowNum + numStep);
        }

        EncodingRule rules = new EncodingRule();
        rules.setId(id);
        rules.setNowNum(nowNum + numStep);
        this.updateById(rules);
        return code;
    }

    public String getCodeByIdAndType(String id,String type) {
        QueryWrapper<EncodingRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id)
                .eq("type", type);
        EncodingRule encodingRule = this.getOne(queryWrapper);
        if(encodingRule==null)
            return "";
        String prefix = encodingRule.getPrefix();
        String timeFormat = encodingRule.getTimeFormat();
        Integer numDigit = encodingRule.getNumDigit();
        Integer numStep = encodingRule.getNumStep();
        Integer nowNum = encodingRule.getNowNum();

        String code = "";
        if (StringUtils.isNotEmpty(prefix)) {
            code += prefix;
        }
        if (StringUtils.isNotEmpty(timeFormat)) {
            Date dNow = new Date();
            SimpleDateFormat ft = new SimpleDateFormat(timeFormat);
            code += ft.format(dNow);
            ;//获取String类型的时间
        }
        if (numDigit > 0) {
            code += String.format("%0" + numDigit + "d", nowNum + numStep);
        }

        EncodingRule rules = new EncodingRule();
        rules.setId(id);
        rules.setNowNum(nowNum + numStep);
        this.updateById(rules);
        return code;

    }

    public void addEncodingRule(String id,String prefix,String timeFormat,String ruleName,String type,Integer numDigit,Integer numStep,Integer nowNum,Integer hideFlag){
        EncodingRule encodingRule = new EncodingRule();
        encodingRule.setId(id);
        encodingRule.setPrefix(prefix);
        encodingRule.setTimeFormat(timeFormat);
        encodingRule.setRuleName(ruleName);
        encodingRule.setType(type);
        encodingRule.setNumDigit(numDigit);
        encodingRule.setNumStep(numStep);
        encodingRule.setNowNum(nowNum);
        encodingRule.setHideFlag(hideFlag);
        this.save(encodingRule);
    }

}