package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasDepartment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasMDMMapper extends BaseMapper<BasDepartment> {
    //获取岗位id
    String getPostId(@Param("name") String name,@Param("deptid") String deptid);
    //获取职务id
    String getJobId(@Param("name") String name);
    //获取部门id
    String getDeptId(@Param("code") String code);
    //获取人员id
    String getDocId(@Param("code") String code);
    //获取人员职务岗位联系id
    String getPerJobId(@Param("PdocId") String PdocId);
    //获取人员名称
    String getDocName(@Param("code") String code);
    //获取部门名称
    String getDeptName(@Param("code") String code);

    //按人员编码查询人员是否已存在
    int selectPersonbyCode(@Param("code") String code);
    //添加人员信息
    void insertPerson(@Param("PdocId") String PdocId,@Param("groupId") String groupId,@Param("organzationId") String organzationId,
                      @Param("name") String name,@Param("code") String code,@Param("pinYin") String pinYin,@Param("createUser") String createUser);
    //添加人员职务岗位关联信息
    void insertJob(@Param("PdocId") String PdocId,@Param("PjobId") String PjobId,@Param("groupId") String groupId,@Param("organzationId") String organzationId,@Param("code") String code,
                   @Param("postId") String postId,@Param("jobId") String  jobId,@Param("deptId") String deptId,@Param("jobName") String jobName,@Param("createUser") String createUser);

    //更新人员信息
    void updatePerson(@Param("userno") String userno);
    //更新人员职务岗位关联信息
    void updateJob(@Param("PdocId") String PdocId,@Param("code") String code,@Param("postId") String postId,@Param("jobId") String  jobId,@Param("deptId") String deptId,@Param("jobName") String jobName);

    //按岗位编码查询岗位是否已存在
    int selectPostsbyCode(@Param("positioncode") String positioncode);
    //添加岗位信息
    void insertPosts(@Param("id") String id,@Param("name") String name,@Param("groupId") String groupId,@Param("organzationId") String organzationId,@Param("deptId") String deptId,@Param("typeId") String typeId);
    //同步岗位信息
    void updatePosts(@Param("id") String id,@Param("name") String name,@Param("deptId") String deptId);

    //添加职务信息
    void insertZW(@Param("id") String id,@Param("name") String name,@Param("groupId") String groupId);
}
