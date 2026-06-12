package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.afterservice.service.PlanService;
import com.example.demo.trainmanage.entity.Student;
import com.example.demo.trainmanage.entity.StudentRole;
import com.example.demo.trainmanage.model.StudentModel;
import com.example.demo.trainmanage.service.StudentRoleService;
import com.example.demo.trainmanage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/trainmanage/student")
public class StudentController {
//    角色
    @Autowired
    private StudentService studentService;
//    角色人员
    @Autowired
    private StudentRoleService studentRoleService;

    @Autowired
    private PlanService planService;

    //    @AceAuth("获取角色信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        StudentModel searchModel = JSONObject.parseObject(search,StudentModel.class);

        Page<StudentModel> page = new Page<>(current, size);
        IPage<StudentModel> pageList = studentService.queryRoleList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        StudentModel searchModel = JSONObject.parseObject(search,StudentModel.class);

        List<StudentModel> pageList = studentService.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("获取角色学生信息列表并分页")
    @RequestMapping(value = "/studentRole",method = RequestMethod.GET)
    public R studentRolelist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "trainroleId") long trainroleId) {
        StudentModel searchModel = JSONObject.parseObject(search,StudentModel.class);

        Page<StudentModel> page = new Page<>(current, size);
        IPage<StudentModel> pageList = studentService.queryStudentRoleList(page,trainroleId, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("获取部门")
    @RequestMapping(value = "/Department",method = RequestMethod.GET)
    public R Departmentlist() {
        List<StudentModel> pageList = studentService.queryDeptList();
        return R.ok().put("dept", pageList);
    }
    //    @AceAuth("获取部门下人员")
    @RequestMapping(value = "/DeptStudent",method = RequestMethod.GET)
    public R DeptStudentList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "10") Integer size,
                             @RequestParam(value = "searchString") String searchString,
                             @RequestParam(value = "deptnum") String deptnum) {
        Page<StudentModel> page = new Page<>(current, size);

        IPage<StudentModel> pageList = studentService.DeptStudentList(page, searchString,deptnum);
        return R.ok().put("page", pageList);
    }

    //添加角色人员
    @RequestMapping(value = "/addStudentRole", method = RequestMethod.POST)
    public R addTeamStaff(@RequestBody JSONObject jsonObject) {
        long trainroleId = Long.parseLong(jsonObject.getString("trainroleId"));
        JSONArray jsonArray = JSONObject.parseArray(String.valueOf(jsonObject.getJSONObject("userList").getJSONArray("0")));

        List<StudentRole> addList = new ArrayList<>();

        for (Object dou : jsonArray) {
            StudentRole studentRole = new StudentRole();
            studentRole.setTrainroleId(trainroleId);
//            studentRole.setUserId(JSONObject.parseObject(dou.toString()).get("id"));
            studentRole.setUserId(Long.parseLong(JSONObject.parseObject(dou.toString()).getString("id")));

            List<StudentRole> studentRoleList = studentRoleService.list(new QueryWrapper<StudentRole>()
                    .eq("trainrole_id", studentRole.getTrainroleId())
                    .eq("user_id", studentRole.getUserId())
            );
            if (studentRoleList.size() > 0) {
                System.out.println("人员id: " + studentRole.getUserId() + " 已存在于"+ studentRole.getTrainroleId());
//                break;
            }else {
                addList.add(studentRole);
            }
        }

        if (addList.size() > 0) {
            studentRoleService.saveBatch(addList);
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }
    //按工号批量导入角色人员
    @RequestMapping(value = "/addALLStudentRole", method = RequestMethod.POST)
    public R addALLStudentRole(@RequestBody JSONObject jsonObject) {
        long trainroleId = Long.parseLong(jsonObject.getString("trainroleId"));
        String jsonArray = jsonObject.getString("userList");
        String[] usernumList = jsonArray.split(",");

        List<StudentRole> addList = new ArrayList<>();

        for (String usernum:usernumList) {
            StudentRole studentRole = new StudentRole();
            studentRole.setTrainroleId(trainroleId);
            long userId = planService.getUserIdByStaffNo(usernum);
            studentRole.setUserId(userId);

            List<StudentRole> studentRoleList = studentRoleService.list(new QueryWrapper<StudentRole>()
                    .eq("trainrole_id", studentRole.getTrainroleId())
                    .eq("user_id", studentRole.getUserId())
            );
            if (studentRoleList.size() > 0) {
                System.out.println("人员id: " + studentRole.getUserId() + " 已存在于"+ studentRole.getTrainroleId());
//                break;
            }else {
                addList.add(studentRole);
            }
        }

        if (addList.size() > 0) {
            studentRoleService.saveBatch(addList);
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }
    //删除角色人员
    @RequestMapping(value = "/staffDelete/{id}", method = RequestMethod.DELETE)
    public R staffDelete(@RequestBody String[] ids,@PathVariable("id") String id) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<StudentRole> wrapper = new QueryWrapper<>();
        wrapper.eq("trainrole_id",id)
                .in("user_id", idList);
        if (studentRoleService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Student getOne = studentService.getById(id);
        return R.ok().put("instance", getOne);
    }
    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Student instance) {

        List<Object> basProject = studentService.listObjs(new QueryWrapper<Student>().eq("train_role_name", instance.getTrainRoleName()));
        if (basProject.size() > 0)
        {
            return R.error("培训角色名称已存在 不可重复添加");
        }
        else
        {
            if (studentService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Student instance) {
        if (studentService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.in("trainrole_id", idList);
        studentService.remove(wrapper);
        QueryWrapper<StudentRole> wrapper1 = new QueryWrapper<>();
        wrapper1.in("trainrole_id", idList);
        studentRoleService.remove(wrapper1);
        if (studentService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
