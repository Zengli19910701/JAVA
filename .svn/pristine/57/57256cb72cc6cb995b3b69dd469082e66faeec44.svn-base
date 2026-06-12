package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDepartment;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasDOORService extends IBaseService<BasDepartment> {
    //查询部门信息是否存在
    int querydeptByid(String id);
    //通过部门编码获取id
    String queryDeptidBycode(String code);
    //查询用户是否存在
    String queryUseridBycode(String code);
    //查询人员档案id是否存在
    String queryPersonDocId(String code);

    //添加部门_v信息
    void insertDepartV(String id,String parentId,String groupId,String organzationId,String name,String code,String createUser,String sortIndex);
    //添加部门信息
    void insertDepart(String id,int deptstatus,String parentId,String groupId,String versionId,String organzationId,String name,String code,String createUser,String sortIndex,String sortPath );
    //更新 部门信息_版本 表信息
    void updateDepartV(String id,String parentId);
    //更新 部门信息
    void updateDepart(String id,String name,String parentId,int deptstatus);

    //添加用户信息
    void insertUser(String id,String code,String name,String phoneNumber,String userstatus,String password,String personDocId,String pinYin,String createUser,String organzationId,String groupId);
    //更新用户信息
    void updateUser(String code,String name,String phoneNumber,String password,String userstatus);
    //更新人员信息
    void updatePerson(String PdocId,String username,String useraccount,String mobile,int gender,String pinYin);
    //更新部门、职务信息
    void updateJob(String PdocId,String deptId,String code);
}
