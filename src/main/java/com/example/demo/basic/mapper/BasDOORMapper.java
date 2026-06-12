package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasDepartment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasDOORMapper extends BaseMapper<BasDepartment> {
    //查询部门信息是否存在
    int querydeptByid(@Param("id")String id);
    //通过部门编码获取id
    String queryDeptidBycode(@Param("code")String code);
    //查询用户id
    String queryUseridBycode(@Param("code")String code);
    //查询人员档案id
    String queryPersonDocId(@Param("code")String code);

    //添加部门_v信息
    void insertDepartV(@Param("id")String id,@Param("parentId")String parentId,@Param("groupId")String groupId,@Param("organzationId")String organzationId,
                       @Param("name")String name,@Param("code")String code,@Param("createUser")String createUser,@Param("sortIndex")String sortIndex);
    //添加部门信息
    void insertDepart(@Param("id")String id,@Param("deptstatus")int deptstatus,@Param("parentId")String parentId,@Param("groupId")String groupId,@Param("versionId")String versionId,@Param("organzationId")String organzationId,
                      @Param("name")String name,@Param("code")String code,@Param("createUser")String createUser,@Param("sortIndex")String sortIndex,@Param("sortPath")String sortPath);
    //更新 部门信息_版本 表信息
    void updateDepartV(@Param("id")String id,@Param("parentId")String parentId);
    //更新 部门信息
    void updateDepart(@Param("id")String id,@Param("name")String name,@Param("parentId")String parentId,@Param("deptstatus")int deptstatus);

    //添加用户信息
    void insertUser(@Param("id")String id,@Param("code")String code,@Param("name")String name,@Param("phoneNumber")String phoneNumber,@Param("userstatus")String userstatus,
                    @Param("password")String password,@Param("personDocId")String personDocId,@Param("pinYin")String pinYin,@Param("createUser")String createUser,
                    @Param("organzationId")String organzationId,@Param("groupId")String groupId);
    //更新用户信息
    void updateUser(@Param("code")String code,@Param("name")String name,@Param("phoneNumber")String phoneNumber,@Param("password")String password,@Param("userstatus")String userstatus);
    //更新人员信息
    void updatePerson(@Param("PdocId")String PdocId, @Param("username")String username, @Param("useraccount")String useraccount, @Param("mobile")String mobile, @Param("gender")int gender, @Param("pinYin")String pinYin);
    //更新部门、职务信息
    void updateJob(@Param("PdocId")String PdocId,@Param("deptId")String deptId,@Param("code") String code);
}
