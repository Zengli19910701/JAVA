package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDepartment;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasMDMService extends IBaseService<BasDepartment> {
    //获取岗位id
    String getPostId(String name,String deptid);
    //获取职务id
    String getJobId(String name);
    //获取部门id
    String getDeptId(String code);
    //获取人员id
    String getDocId(String code);
    //获取人员职务岗位联系id
    String getPerJobId(String PdocId);
    //获取人员名称
    String getDocName(String code);
    //获取部门名称
    String getDeptName(String code);

    //按人员编码查询人员是否已存在
    int selectPersonbyCode(String code);
    //添加人员信息
    void insertPerson(String PdocId,String groupId,String organzationId,
                      String name,String code,String pinYin,String createUser);
    //添加人员职务岗位关联信息
    void insertJob(String PdocId,String PjobId,String groupId,String organzationId,String code,
                   String postId,String  jobId,String deptId,String jobName,String createUser);

    //更新人员信息
    void updatePerson(String userno);
    //更新人员职务岗位关联信息
    void updateJob(String PdocId,String code,String postId,String  jobId,String deptId,String jobName);

    //按岗位编码查询岗位是否已存在
    int selectPostsbyCode(String positioncode);
    //添加岗位信息
    void insertPosts(String id,String name,String groupId, String organzationId,String deptId,String typeId);
    //同步岗位信息
    void updatePosts(String id,String name,String deptId);

    //添加职务信息
    void insertZW(String id,String name,String groupId);
}
