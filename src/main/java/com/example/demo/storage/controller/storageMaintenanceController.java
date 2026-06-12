package com.example.demo.storage.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.service.BaseDeptService;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.storageMaintenanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/storageMaintenance")
@Slf4j
public class storageMaintenanceController extends BaseController {

    @Autowired
    private storageMaintenanceService smSvr;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private BaseDeptService basDeptsvr;

    //查询列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        //获取当前登录人的部门信息
        //Id
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        //所在二级部门
        BasDepartment basdept = basDeptsvr.getDeptInfoByCode(docid);
        //部门编号
        String deptCode = basdept.getCode();

        //查询对象
        materialSerchModel fsearchModel = JSONObject.parseObject(searchModel1, materialSerchModel.class);
        //fsearchModel.setWHUSER(userNUM);
        fsearchModel.setDEPARTMENT(deptCode);

        Page<storageMaintenanceModel> page = new Page<>(current, size);
        IPage<storageMaintenanceModel> pageList = smSvr.getKWList(page, fsearchModel);
        return R.ok().put("map", pageList);
    }

    //新增或修改库位信息
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody storageMaintenance instance) {
        if (instance != null) {
            if (instance.getId() != null && (!instance.getId().equals(""))) {//修改
                smSvr.updateById(instance);
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            } else {
                //判断库位编码是否重复
                List<Object> kwList = smSvr.listObjs(new QueryWrapper<storageMaintenance>()
                        .eq("ps_name", instance.getPsName()));
                if (kwList.size() > 0) {
                    return R.error("生产订单编码已存在 不可重复使用");
                } else {
                    //获取当前登录人的部门信息
                    //Id
                    String docid = securityUtils.getCurrentUser().getPersonDocId();
                    //所在二级部门
                    BasDepartment basdept = basDeptsvr.getDeptInfoByCode(docid);
                    //部门编号
                    String deptCode = basdept.getCode();
                    instance.setDepartment(deptCode);
                    instance.setDeptname(basdept.getName());
                    instance.setCreateDate(new Date());

                    if (smSvr.save(instance)) {
                        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
                    } else {
                        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                    }
                }
            }
        }
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }

    }


    //删除库位信息
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String ids) {
        QueryWrapper<storageMaintenance> wrapper = new QueryWrapper<>();
        wrapper.in("id", ids);
        smSvr.remove(wrapper);
        if (smSvr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    //库位模板下载
    @RequestMapping(value = "/download")
    public void downloads(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //文件路径
        String path = "E:\\mesfiles\\model";
        String fileName = "kwModel.xlsx";

        //1.设置response响应头
        //设置页面不缓存，清空buffer
        resp.reset();
        //设置字符编码
        resp.setCharacterEncoding("UTF-8");
        //设置二进制传输数据
        resp.setContentType("multipart/form-data");
        //设置要求不预览，直接下载，如果没设定，浏览器会尝试预览（图片）
        resp.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));

        //生成文件对象
        File file = new File(path, fileName);

        //2.读文件 输入流
        try (InputStream input = new FileInputStream(file)) {
            //3.写文件 输出流
            OutputStream out = resp.getOutputStream();

            byte[] bytes = new byte[1024];
            int index = 0;

            //4.执行
            while ((index = input.read(bytes)) != -1) {
                out.write(bytes, 0, index);
                out.flush();
            }
            out.close();
        }
    }

    //库位模板下载
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public R uploads(@RequestBody String dataList) {
        JSONArray dtlist = JSONObject.parseArray(dataList);
        int total = 0;
        int done = 0;
        if (dtlist != null) {
            total = dtlist.size();
            for (int i = 0; i < dtlist.size(); i++) {
                JSONObject dt = dtlist.getJSONObject(i);
                if (dt != null) {
                    storageMaintenance sm = new storageMaintenance();
                    //获取当前登录人的部门信息
                    //Id
                    String docid = securityUtils.getCurrentUser().getPersonDocId();
                    String user = securityUtils.getCurrentUser().getUserName();
                    //所在二级部门
                    BasDepartment basdept = basDeptsvr.getDeptInfoByCode(docid);
                    //部门编号
                    String deptCode = basdept.getCode();
                    sm.setDepartment(deptCode);
                    sm.setDeptname(basdept.getName());
                    sm.setCreateman(user);
                    sm.setCreateDate(new Date());

                    sm.setWhId(dt.getString("whId"));
                    sm.setPsName(dt.getString("psName"));
                    sm.setPsDesc(dt.getString("psDesc"));
                    sm.setPsNote(dt.getString("psNote"));
                    sm.setMaxQty(dt.getFloat("maxQty"));
                    sm.setKType(dt.getString("ktype"));
                    sm.setAgvLocation(dt.getString("agvLocation"));
                    if (smSvr.save(sm)) {
                        done++;
                    } else {
                        return R.error().put("msg", "部分导入失败：共" + total + "条数据，成功导入" + done + "条数据。");
                    }
                }
            }
            return R.ok().put("msg", "导入成功：共" + total + "条数据，成功导入" + done + "条数据。");
        }
        return R.error().put("msg", "Excel数据识别失败，请检查数据格式或联系系统管理员");
    }
}

