package com.example.demo.system.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.system.entity.SysCategory;
import com.example.demo.system.service.SysCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sys/category")
public class SysCategoryController extends BaseController {
  @Autowired
  private SysCategoryService sysCategoryService;


  public R addSysCategory(@RequestBody SysCategory instance) {
//    if (sysCategoryService.addSysCategory(instance)) {
//      return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//    }
    return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
  }

}