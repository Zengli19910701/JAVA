package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.Person;
import com.example.demo.basic.model.PersonModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PersonMapper extends BaseMapper<Person> {
    //  人员及部门信息列表
    IPage<PersonModel> queryPerList(Page<PersonModel> page, @Param("search") String search);

    //  按人员id查找人员及部门信息列表
    PersonModel getPerBydocid(@Param("id") String id);

    //按人员id更新人员卡号信息
    void updatePerCard(@Param("id") String id,@Param("card") String card);
}
