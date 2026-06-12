package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.mapper.BasMDMMapper;
import com.example.demo.basic.service.BasMDMService;
import org.springframework.stereotype.Service;

@Service
public class BasMDMServiceImpl extends BaseServiceImpl<BasMDMMapper, BasDepartment> implements BasMDMService {
    //获取岗位id
    public String getPostId(String name,String deptid){
        return baseMapper.getPostId(name,deptid);
    }
    //获取职务id
    public String getJobId(String name){
        return baseMapper.getJobId(name);
    }
    //获取部门id
    public String getDeptId(String code){
        return baseMapper.getDeptId(code);
    }
    //获取人员id
    public String getDocId(String code){
        return baseMapper.getDocId(code);
    }
    //获取人员职务岗位联系id
    public String getPerJobId(String PdocId){
        return baseMapper.getPerJobId(PdocId);
    }
    //获取人员名称
    public String getDocName(String code){
        return baseMapper.getDocName(code);
    }
    //获取部门名称
    public String getDeptName(String code){
        return  baseMapper.getDeptName(code);
    }


    //按人员编码查询人员是否已存在
    public int selectPersonbyCode(String code){
        return baseMapper.selectPersonbyCode(code);
    }
    //添加人员信息
    public void insertPerson(String PdocId,String groupId,String organzationId,String name,String code,String pinYin,String createUser){
        baseMapper.insertPerson(PdocId,groupId,organzationId,name,code,pinYin,createUser);
    }
    //添加人员职务岗位关联信息
    public void insertJob(String PdocId,String PjobId,String groupId,String organzationId,String code,String postId,String  jobId,String deptId,String jobName,String createUser){
        baseMapper.insertJob(PdocId,PjobId,groupId,organzationId,code,postId, jobId,deptId,jobName,createUser);
    }

    //更新人员信息
    public void updatePerson(String userno){
        baseMapper.updatePerson(userno);
    }
    //更新人员职务岗位关联信息
    public void updateJob(String PdocId,String code,String postId, String  jobId,String deptId, String jobName){
        baseMapper.updateJob(PdocId,code,postId,jobId,deptId,jobName);
    }

    //查询岗位是否重复
    public int selectPostsbyCode(String positioncode){
        return baseMapper.selectPostsbyCode(positioncode);
    }
    //添加岗位信息
    public void insertPosts(String id,String name,String groupId, String organzationId,String deptId,String typeId){
        baseMapper.insertPosts(id, name, groupId, organzationId, deptId, typeId);
    }
    //同步岗位信息
    public void updatePosts(String id,String name,String deptId){
        baseMapper.updatePosts(id, name, deptId);
    }

    //添加职务信息
    public void insertZW(String id, String name, String groupId){
        baseMapper.insertZW(id, name, groupId);
    }
}
