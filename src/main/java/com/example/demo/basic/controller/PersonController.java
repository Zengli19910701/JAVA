package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.Person;
import com.example.demo.basic.model.PersonModel;
import com.example.demo.basic.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/Person")
public class PersonController {
    @Autowired
    private PersonService personService;


    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds = java.net.URLDecoder.decode(search,"UTF-8");

        Page<PersonModel> page = new Page<>(current, size);
        IPage<PersonModel> pageList = personService.queryPerList(page, ds);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        PersonModel basProject = personService.getPerBydocid(id);
        return R.ok().put("instance", basProject);
    }

//    @AceAuth("新增项目信息")
//    @RequestMapping(method = RequestMethod.POST)
//    public R save(@RequestBody Person instance) {
//        List<Object> basProject = personService.listObjs(new QueryWrapper<Person>().eq("project_no", instance.getProjectNo()));
//        if (basProject.size() > 0) {
//            return R.error("项目编码已存在 不可重复使用");
//        } else {
//            if (personService.save(instance)) {
//                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//            }
//            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//        }
//    }


//    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody PersonModel instance)
    {
        personService.updatePerCard(instance.getId(),instance.getUsedName());
//        if () {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        } else {
//            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//        }
    }


//    @AceAuth("删除项目信息")
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        List<String> idList = Arrays.asList(ids);
//        QueryWrapper<Person> wrapper = new QueryWrapper<>();
//        wrapper.in("id", idList);
//        if (personService.remove(wrapper)) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}
