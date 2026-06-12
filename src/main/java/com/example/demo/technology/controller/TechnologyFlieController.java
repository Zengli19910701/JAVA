package com.example.demo.technology.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.technology.entity.TechnologyFile;
import com.example.demo.technology.service.ITechnologyFileService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/technology")
public class TechnologyFlieController {

    private final static String realPath = "D:\\fileupload";
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

    @Autowired
    private ITechnologyFileService iTechnologyFileService;


    //获取所有文件
    @RequestMapping(value = "/getFileList", method = RequestMethod.GET)
    public R getFileList(@RequestParam(value = "searchModel", defaultValue = "") String searchModel,
                         @RequestParam(value = "current", defaultValue = "1") Integer current,
                         @RequestParam(value = "size", defaultValue = "10") Integer size) {
        TechnologyFile technologyFile = JSONObject.parseObject(searchModel, TechnologyFile.class);
        String fileName = technologyFile.getFileName();
        String fjMainid = technologyFile.getFjMainid();
        Page<TechnologyFile> page = new Page<>(current, size);
        IPage<TechnologyFile> pageList = iTechnologyFileService.page(page, new QueryWrapper<TechnologyFile>()
                        .like(StringUtils.isNotBlank(fileName), "FILE_NAME", fileName)
                        .like(StringUtils.isNotBlank(fjMainid), "FJ_MAINID", fjMainid)
        );

        return R.ok().put("page", pageList);
    }

    @RequestMapping("/b")
    public R a(@RequestParam("file") MultipartFile files,HttpServletRequest request) {
        System.out.println("files = " + files);
        return R.ok().put("stat", "文件上传成功");

    }

    @RequestMapping("/c")
    public void c(){
//        //wsdl文档地址
//        String wsdlUrl = "http://192.168.81.106:8080/mmc/soa/ws/EquiMissionService";
//        //创建soap客户端
//        SoapClient soapClient = SoapClient.create(wsdlUrl)
//                // 设置调用方法名称以及命名空间
//                .setMethod("EquiMission", "http://127.0.0.1:8080/webapp")
//                // 设置参数名称及参数值
//                .setParam("xml", "武汉")
//                // 设置超时时间
//                .setConnectionTimeout(15000).setReadTimeout(15000).timeout(15000);
//        // 还有其他可以配置，根据自己的需求配置
//        // 调用webservice接口
//        String result =StringEscapeUtils.unescapeXml(soapClient.send()) ;
//        // 打印
//        System.out.println("result = " + result);
        StringBuilder s = new StringBuilder();
        s.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        s.append("<TASKS>");
        s.append("<TASK>");
        s.append("<APPTASKID>待办唯一ID</APPTASKID>");
        s.append("<APPID>系统标识，如WMES</APPID><TASKNAME>待办名称</TASKNAME><TASKTYPEID>待办类型</TASKTYPEID><APPSENDUID>发送者姓名</APPSENDUID>");
        s.append("<APPRECEIVEUID>84551</APPRECEIVEUID>");
        s.append("<SENDTIME>发送时间，2022-12-28 16:44:40</SENDTIME>");
        s.append("<ENDTIME></ENDTIME>");
        s.append("<URL>待办处理地址</URL>");
        s.append("<TASKDESC>待办描述</TASKDESC>");
        s.append("<PRIORITYID>优先级</PRIORITYID></TASK></TASKS>");
        String result = WSSoapClient.SoapClientParam("http://192.168.7.15:7800/UnionTask/services/TaskMgrControl", "addTaskNew",
                "http://com/meritit/portal/uniontask/webservice", "in0", s.toString());
        System.out.println("result = " + result);

        //wsdl文档地址
//        String wsdlUrl = "http://192.168.7.15:7800/UnionTask/services/TaskMgrControl";
//        //创建soap客户端
//        SoapClient soapClient = SoapClient.create(wsdlUrl)
//                // 设置调用方法名称以及命名空间
//                .setMethod("addTaskNew", "http://com/meritit/portal/uniontask/webservice")
//                // 设置参数名称及参数值
//                .setParam("in0", "a")
//                // 设置超时时间
//                .setConnectionTimeout(15000).setReadTimeout(15000).timeout(15000).charset("UTF-8");
//        // 还有其他可以配置，根据自己的需求配置
//        // 调用webservice接口
//        String result = soapClient.send();
//        System.out.println("s = "+result );
    }

    //上传文件支持多文件上传
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public R fileUpload(@RequestParam(value = "currentFile", required = true) MultipartFile[] files,
                        @RequestParam(value = "userId", required = true) String userId,
                        @RequestParam(value = "fjmainid", required = true) String fjmainid,
                        @RequestParam(value = "gdzcbh", required = true) String gdzcbh,
                        HttpServletRequest rep) {
        // String realPath= rep.getSession().getServletContext().getRealPath("/uploaderFile/");
        String format = sdf.format(new Date());
        String replace = format.replace("/", "\\");
        File folder = new File(realPath + replace);
        if (!folder.isDirectory()) {
            folder.mkdirs();
        }
        for (MultipartFile f : files) {
            System.out.println("正在存储" + f.getOriginalFilename() + "文件");
            String filename = f.getOriginalFilename();
            long size1 = f.getSize();
            String size = String.valueOf(new BigDecimal(size1)
                    .divide(new BigDecimal("1024"), 2, RoundingMode.HALF_UP)
                    .divide(new BigDecimal("1024"), 2, RoundingMode.HALF_UP)) + "M";
            // String newName = UUID.randomUUID().toString()+oldName.substring(oldName.lastIndexOf("
            // .",oldName.length()));
            String id = UUID.randomUUID().toString();
            String fileType = filename.substring(filename.lastIndexOf("."));
            String filename1 = filename.substring(0, filename.lastIndexOf("."));
            String filePath = realPath + replace + "\\" + id +  filename;
            TechnologyFile t = new TechnologyFile();
            t.setFileName(filename1);
            t.setFjMainid(fjmainid);
            t.setFileType(fileType);
            t.setFileDate(new Date());
            t.setFilePath(filePath);
            t.setFileAaa("http://localhost:8081/technology/image/"+filename1);
            t.setUserName(userId);
            t.setFileSize(size);
            t.setId(id);
            boolean save = iTechnologyFileService.save(t);
            try {
                f.transferTo(new File(folder, id+filename));
                //  filePath= rep.getScheme()+"://"+rep.getServletPath()+"://"+rep.getServerPort()+"://uploaderFile"+format+newName;
            } catch (IOException e) {
                return R.error().put("msg", "文件上传失败");
            }
        }
        System.out.println("正在存储======================================文件");
        return R.ok().put("stat", "文件上传成功");
    }

    //下载
    @RequestMapping(value = "/download", method = RequestMethod.GET)
    public void download(@RequestParam(value = "filePath", required = true)String filePath,HttpServletResponse res) throws IOException {
       // String filePath = "D:\\fileupload2022\\11\\15\\aaa.txt";
       // String decode = URLDecoder.decode(filePath, "utf-8");

        String filePathReal = filePath.replace("%20", "+");
        File file = new File( filePathReal);
        String name = file.getName();
        //读到流中
       // FileInputStream fileInputStream =    new FileInputStream(filePathReal);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(filePathReal));
        byte[] b = new byte[bufferedInputStream.available()];
        bufferedInputStream.read(b);
        bufferedInputStream.close();
        //清空流
        res.reset();
        // res.setContentType("application/octet-stream");
        res.setHeader("Content-Disposition", "attachment;fileName=" + new String(name.getBytes()));
//        res.setHeader("Content-Disposition", "attachment;fileName=" + URLEncoder.encode(name,"UTF-8"));
        res.setContentType("application/octet-stream");
        //  res.setContentType("multipart/form-data");
       // ServletOutputStream outputStream = res.getOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(res.getOutputStream());
        bufferedOutputStream.write(b);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();

    }

    /**
     * 在线显示图片
     *
     * @param fileName
     * @return
     * @throws IOException
     */
    @GetMapping("/image/{fileName}")
    public void getImage(@PathVariable(value = "fileName", required = true)String fileName,HttpServletResponse res ) throws IOException {


        QueryWrapper<TechnologyFile> query = new QueryWrapper<TechnologyFile>();
        query.eq("FILE_NAME",fileName);
        TechnologyFile one = iTechnologyFileService.getOne(query);
        String filePath = one.getFilePath();
        File file = new File(filePath);
        FileInputStream fis;
        fis = new FileInputStream(file);
        long size= file.length();
        byte[] bytes = new byte[(int) size];
        fis.read(bytes,0,(int)size);
        fis.close();
        byte[] data = bytes;
        res.setContentType("image/png");
        ServletOutputStream out = res.getOutputStream();
        out.write(data);
        out.flush();
        out.close();

    }

    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (iTechnologyFileService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
}
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}
