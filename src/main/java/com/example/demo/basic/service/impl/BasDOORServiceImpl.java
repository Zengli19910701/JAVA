package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.mapper.BasDOORMapper;
import com.example.demo.basic.service.BasDOORService;
import org.springframework.stereotype.Service;

@Service
public class BasDOORServiceImpl extends BaseServiceImpl<BasDOORMapper, BasDepartment> implements  BasDOORService {
    //查询部门信息是否存在
    public int querydeptByid(String id){
        return baseMapper.querydeptByid(id);
    }
    //通过部门编码获取id
    public String queryDeptidBycode(String code){
        return baseMapper.queryDeptidBycode(code);
    }
    //查询用户是否存在
    public String queryUseridBycode(String code){
        return baseMapper.queryUseridBycode(code);
    }
    //查询人员档案id是否存在
    public String queryPersonDocId(String code){
        return baseMapper.queryPersonDocId(code);
    }

    //添加部门_v信息
    public void insertDepartV(String id,String parentId,String groupId,String organzationId,String name,String code,String createUser,String sortIndex){
        baseMapper.insertDepartV(id,parentId,groupId,organzationId,name,code,createUser,sortIndex);
    }
    //添加部门信息
    public void insertDepart(String id,int deptstatus,String parentId,String groupId,String versionId,String organzationId,String name,String code,String createUser,String sortIndex,String sortPath ){
        baseMapper.insertDepart(id,deptstatus,parentId,groupId,versionId,organzationId,name,code,createUser,sortIndex,sortPath);
    }
    //更新 部门信息_版本 表信息
    public void updateDepartV(String id,String parentId){
        baseMapper.updateDepartV(id,parentId);
    }
    //更新 部门信息
    public void updateDepart(String id,String name,String parentId,int deptstatus){
        baseMapper.updateDepart(id,name,parentId,deptstatus);
    }

    //添加用户信息
    public void insertUser(String id,String code,String name,String phoneNumber,String userstatus,String password,String personDocId,String pinYin,String createUser,String organzationId,String groupId){
        baseMapper.insertUser(id,code,name,phoneNumber,userstatus,password,personDocId,pinYin,createUser,organzationId,groupId);
    }
    //更新用户信息
    public void updateUser(String code,String name,String phoneNumber,String password,String userstatus){
        baseMapper.updateUser(code,name,phoneNumber,password,userstatus);
    }
    //更新人员信息
    public void updatePerson(String PdocId,String username,String useraccount,String mobile,int gender,String pinYin){
        baseMapper.updatePerson(PdocId,username,useraccount,mobile,gender,pinYin);
    }
    //更新部门、职务信息
    public void updateJob(String PdocId,String deptId,String code){
        baseMapper.updateJob(PdocId, deptId, code);
    }

}
