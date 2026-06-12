package com.example.demo.config.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.config.entity.EncodingRule;
import com.example.demo.config.service.EncodingRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/encodingRules")
public class EncodingRuleController extends BaseController {
    @Autowired
    private EncodingRuleService encodingRuleService;

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        EncodingRule encodingRule = encodingRuleService.getById(id);
        return R.ok().put("instance", encodingRule);
    }


    @RequestMapping(value = "/getCode",method = RequestMethod.GET)
    public R getCode() {
//        String code = iAceCode.getNextNum("znzz-tot", "suziFlag001");
//        System.out.println(code);
        String code  = encodingRuleService.getEncodingByRules("2");
        return R.ok().put("code", code);
    }


    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        List<EncodingRule> list = encodingRuleService.list(new QueryWrapper<EncodingRule>().eq("hide_flag",0));
        return R.ok().put("page", list);
    }
//
//
//    @AceAuth("保存学生对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody EncodingRule instance) {
        if (encodingRuleService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }
//
//

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody EncodingRule instance) {
        String prefix = instance.getPrefix();
        String timeFormat = instance.getTimeFormat();
        Integer numDigit = instance.getNumDigit();
        Integer numStep = instance.getNumStep();
        Integer nowNum = instance.getNowNum();
        String numCode = String.format("%0" + numDigit + "d",1);



        try {
            String code = "";
            if (StringUtils.isNotEmpty(prefix)) {
                code += prefix;
            }
            if (StringUtils.isNotEmpty(timeFormat)) {
                Date dNow = new Date();
                SimpleDateFormat ft = new SimpleDateFormat(timeFormat);
                code += ft.format(dNow);;//获取String类型的时间
            }
            if (numDigit > 0) {
                code += String.format("%0" + numDigit + "d", 1);
            }
            instance.setExample(code);
            instance.setFormat(prefix+timeFormat+numCode);
            encodingRuleService.updateById(instance);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } catch (Exception e) {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
//
//
////    @AceAuth("删除学生对象")
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (encodingRulesService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}