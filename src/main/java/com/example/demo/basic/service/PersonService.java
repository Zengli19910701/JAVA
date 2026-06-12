package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.Person;
import com.example.demo.basic.model.PersonModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PersonService extends IBaseService<Person> {
    //  人员及部门信息列表
    IPage<PersonModel> queryPerList(Page<PersonModel> page, String search);

    //  按人员id查找人员及部门信息列表
    PersonModel getPerBydocid(String id);

    //按人员id更新人员卡号信息
    void updatePerCard(String id,String card);
}
