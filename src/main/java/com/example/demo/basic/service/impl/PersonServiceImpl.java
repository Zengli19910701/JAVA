package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.Person;
import com.example.demo.basic.mapper.PersonMapper;
import com.example.demo.basic.model.PersonModel;
import com.example.demo.basic.service.PersonService;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl  extends BaseServiceImpl<PersonMapper, Person> implements PersonService {
    //  人员及部门信息列表
    public IPage<PersonModel> queryPerList(Page<PersonModel> page, String search){
        return baseMapper.queryPerList(page, search);
    }
    //  按人员id查找人员及部门信息列表
    public PersonModel getPerBydocid(String id){
        return baseMapper.getPerBydocid(id);
    }
    //按人员id更新人员卡号信息
    public void updatePerCard(String id,String card){
        baseMapper.updatePerCard(id, card);
    }
}
