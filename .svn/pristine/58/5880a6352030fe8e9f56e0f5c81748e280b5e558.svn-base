package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.equipmentmanage.service.mainService;
import com.example.demo.trainmanage.entity.*;
import com.example.demo.trainmanage.model.CourseModel;
import com.example.demo.trainmanage.model.PlateModel;
import com.example.demo.trainmanage.model.StudentModel;
import com.example.demo.trainmanage.service.*;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/trainmanage/course")
public class CourseController extends BaseController {
    //    课程
    @Autowired
    private CourseService courseService;
    //    角色
    @Autowired
    private StudentService studentService;
    //    角色人员
    @Autowired
    private StudentRoleService studentRoleService;
    //    培训人员
    @Autowired
    private TrainerService trainerService;
    //    文件
    @Autowired
    private PictureService pictureService;

    //    课程
    @Autowired
    private CourseLzwService courseLzwService;
    //    课程
    @Autowired
    private CourseLzwRefService courseLzwRefService;
    //    课件
    @Autowired
    private CourseuserstateService courseuserstateService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        CourseModel searchModel = JSONObject.parseObject(search,CourseModel.class);

        Page<CourseModel> page = new Page<>(current, size);
        IPage<CourseModel> pageList = courseService.queryCourseList(page, searchModel);
        return R.ok().put("page", pageList);
    }
    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search") String search) {
        CourseModel searchModel = JSONObject.parseObject(search,CourseModel.class);

        List<CourseModel> pageList = courseService.getAlltoExcel(searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取签到表信息")
    @RequestMapping(value = "signInHandle/{id}", method = RequestMethod.GET)
    public R getsignIn(@PathVariable("id") String id) {
        ArrayList get = new ArrayList();
        Course getOne = courseService.getOne(new QueryWrapper<Course>().eq("course_number", id));
        get.add(0,getOne);
        List<CourseModel> getsignIn = courseService.querysignInList(id);
        get.add(1,getsignIn);
        return R.ok().put("instance", get);
    }
    //@AceAuth("获取考试表信息")
    @RequestMapping(value = "scoreHandle/{id}", method = RequestMethod.GET)
    public R getscore(@PathVariable("id") String id) {
        ArrayList get = new ArrayList();
        Course getOne = courseService.getOne(new QueryWrapper<Course>().eq("course_number", id));
        get.add(0,getOne);
        List<CourseModel> getsignIn = courseService.queryscoreList(id);
        get.add(1,getsignIn);
        return R.ok().put("instance", get);
    }
    //@AceAuth("修改分数")
    @RequestMapping(value = "setScore", method = RequestMethod.PUT)
    public R setScore(@RequestParam(value = "scoreid", defaultValue = "0") Integer scoreid,
                      @RequestParam(value = "score", defaultValue = "0") Integer score) {
        if(courseService.setScoreByid(scoreid,score)>0){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //@AceAuth("获取评估表信息")
    @RequestMapping(value = "evaluateHandle/{id}", method = RequestMethod.GET)
    public R getevaluate(@PathVariable("id") String id) {
        ArrayList get = new ArrayList();
        Course getOne = courseService.getOne(new QueryWrapper<Course>().eq("course_number", id));
        get.add(0,getOne);
        List<CourseModel> getsignIn = courseService.queryevaluateList(id);
        get.add(1,getsignIn);
        return R.ok().put("instance", get);
    }

    //@AceAuth("获取教师信息")
    @RequestMapping(value = "/getTeacher", method = RequestMethod.GET)
    public R getTeacher() {
        List<Teacher> get = courseService.queryTeacher();
        return R.ok().put("instance", get);
    }
    //@AceAuth("获取课程类别信息")
    @RequestMapping(value = "/getplateoptions", method = RequestMethod.GET)
    public R getplateoptions() {
        List<PlateModel> get = courseService.queryPlate();
        return R.ok().put("instance", get);
    }
    //@AceAuth("获取角色类别信息")
    @RequestMapping(value = "/getroleoptions", method = RequestMethod.GET)
    public R getroleoptions() {
        StudentModel searchModel = new StudentModel();
        Page<StudentModel> page1 = new Page<>(1, 10);
        IPage<StudentModel> pageList1 = studentService.queryRoleList(page1, searchModel);
        Page<StudentModel> page = new Page<>(1, pageList1.getTotal());
        IPage<StudentModel> pageList = studentService.queryRoleList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    @RequestMapping("/b")
    public R get(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        System.out.println("file = " + file);
        return R.ok().put("stat", "文件上传成功");
    }
    //上传文件支持多文件上传
    @RequestMapping(value = "/update",method = RequestMethod.POST)
    public R fileUpload(@RequestParam(value = "currentFile", required = true) MultipartFile[] files,
                        @RequestParam(value = "fileNum", required = true) String fileNum,
                        @RequestParam(value = "trainroleIdList",required = true) String[] trainroleIdList,
                        @RequestParam(value = "fileAaa",required = true) String fileAaa,
                        HttpServletRequest req) {
        String Pathmain = "D:\\nginx-1.22.1\\html\\uploadFiles\\trainmanage\\";
        String Path = Pathmain + fileNum +"\\";
        File folder = new File(Path);
        if (!folder.isDirectory()){
            boolean created = folder.mkdirs();
            if (created) {
                System.out.println("文件夹已创建：" + Path);
            } else {
                System.out.println("文件夹创建失败：" + Path);
            }
        }
        for (MultipartFile f : files){
            System.out.println("正在存储" + f.getOriginalFilename() + "文件");
            String filename = f.getOriginalFilename();
            long size1 = f.getSize();
            String size = String.valueOf(new BigDecimal(size1)
                    .divide(new BigDecimal("1024"),2, RoundingMode.HALF_UP)
                    .divide(new BigDecimal("1024"),2, RoundingMode.HALF_UP)) + "M";
//            String fileType = filename.substring(filename.lastIndexOf("."));
            String fileType = filename.substring(filename.lastIndexOf(".") + 1).toUpperCase();
            String filename1 = filename.substring(0,filename.lastIndexOf("."));
//            String filePath = realPath + replace + "\\" + id + filename;
            Picture t = new Picture();
            t.setPictureName(filename1);
            t.setPictureurl("http://47.98.242.158/uploadFiles/trainmanage/"+fileNum+"/"+filename);
            t.setRemark(Path + "\\" + filename);
            t.setFileType(fileType);
            t.setCreatTime(new Date());
            pictureService.save(t);

            for(int j=0;j<trainroleIdList.length;j++) {
                List<StudentRole> studentRoleList = studentRoleService.list(new QueryWrapper<StudentRole>()
                        .eq("trainrole_id", trainroleIdList[j])
                );
                for (int i = 0; i < studentRoleList.size(); i++) {
                    Courseuserstate courseuserstate = new Courseuserstate();
                    Course course = courseService.getOne(new QueryWrapper<Course>()
                            .eq("course_number", fileNum));
                    Trainer YXtrainer = trainerService.getOne(new QueryWrapper<Trainer>()
                            .eq("course_id", course.getCourseId())
                            .eq("trainuser_id", studentRoleList.get(i).getUserId()));
                    courseuserstate.setTrainerId(YXtrainer.getTrainerId());
//                    long fileId = courseService.getpictureIdByUrl();
                    Picture picture = pictureService.getOne(new QueryWrapper<Picture>()
                            .eq("pictureurl", "http://47.98.242.158/uploadFiles/trainmanage/"+fileNum+"/"+filename)
                    );
                    courseuserstate.setFileId(picture.getPictureId());
                    courseuserstate.setLearningProgress(0F);
                    courseuserstate.setLearnDuration(0F);
                    courseuserstateService.save(courseuserstate);
                }
            }
            try {
                f.transferTo(new File(folder,filename));
            }catch (IOException e){
                return R.error().put("msg","文件上传失败" );
            }
        }
        System.out.println("正在存储=======================================文件");
        return R.ok().put("stat","文件上传成功" );
    }

    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Course getOne = courseService.getById(id);
        return R.ok().put("instance", getOne);
    }
    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody CourseModel ins) {
        ins.setCreateDate(new Date());

        Course instance = new Course();
        try {
            // 将CourseModel对象的属性值复制到Course对象中
            BeanUtils.copyProperties(instance, ins);
        } catch (Exception e) {
            // 处理异常
            return R.error(String.valueOf(e));
        }

        List<Object> basProject = courseService.listObjs(new QueryWrapper<Course>().eq("course_name", instance.getCourseName()));
        if (basProject.size() > 0){
            return R.error("课程名称已存在 不可重复添加");
        }else{
//            // 获取当前时间
//            LocalDateTime now = LocalDateTime.now();
//            // 定义日期时间格式
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
//            // 将当前时间格式化为指定的格式
//            String formattedDateTime = now.format(formatter);
//            String coursenumber = "CR"+formattedDateTime+"001";
//            instance.setCourseNumber(coursenumber);
            if (instance.getTeacherId() == 0){
                instance.setTeacherId(null);
            }
            if (courseService.save(instance))
            {
                Course course = courseService.getOne(new QueryWrapper<Course>()
                        .eq("course_name", instance.getCourseName())
                        .orderByDesc("course_id"));

                for(int j=0;j<ins.getTrainroleIdList().length;j++) {
                    List<StudentRole> studentRoleList = studentRoleService.list(new QueryWrapper<StudentRole>()
                            .eq("trainrole_id",  ins.getTrainroleIdList()[j])
                    );
                    for (int i = 0; i < studentRoleList.size(); i++) {
                        Trainer trainer = new Trainer();
                        trainer.setCourseId(course.getCourseId());
                        trainer.setTrainuserId(studentRoleList.get(i).getUserId());
                        List<Trainer> YXtrainer = trainerService.list(new QueryWrapper<Trainer>()
                                .eq("course_id", course.getCourseId())
                                .eq("trainuser_id", studentRoleList.get(i).getUserId()));

                        if (YXtrainer.size()==0){
                            trainerService.save(trainer);
                        }
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Course instance) {
        if (courseService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Course> wrapper = new QueryWrapper<>();
        wrapper.in("course_id", idList);
        courseService.remove(wrapper);
        if (courseService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
