package com.example.demo.djgl.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.djgl.entity.Partyday;
import com.example.demo.djgl.entity.PartydayContent;
import com.example.demo.djgl.entity.PartydayMonth;
import com.example.demo.djgl.model.PartydayModel;
import com.example.demo.djgl.service.PartydayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Partyday")
public class PartydayController extends BaseController {
    private final static String realPath = "D:\\fileupload";
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

    @Autowired
    private PartydayService partydayService;

    //    @AceAuth("获取所有文件")
    @RequestMapping(value = "/getFileList",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "searchModel") String searchModel) {
        PartydayModel file = JSONObject.parseObject(searchModel,PartydayModel.class);
        Page<PartydayModel> page = new Page<>(current, size);
        IPage<PartydayModel> pageList = partydayService.queryFileList(page, file);
//        IPage<Standardmanual> pageList = fileService.page(page, new QueryWrapper<Standardmanual>()
//                .like(StringUtils.isNotBlank(fileName),"FILE_NAME",fileName )
//                .like(StringUtils.isNotBlank(fjMainid),"FJ_MAINID",fjMainid )
//        );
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
                        @RequestParam(value = "userId", required = true) String userId,
                        @RequestParam(value = "fjmainid",required = true) String fjmainid,
                        @RequestParam(value = "fileAaa",required = true) String fileAaa,
                        HttpServletRequest req) {
//        String format = sdf.format(new Date());
        String[] d = fileAaa.split("-");
        int year = Integer.parseInt(d[0]);
        int month =Integer.parseInt(d[1]);
//        http://47.114.96.228:8120/uploadFiles/partyaffair/partyday/11月份主题党日活动内容策划.pdf
//        String Path = "D:\\partyday\\";
//        String Path = "E:\\workerjob\\image\\partyaffair\\partyday";
        String Path = "D:\\nginx-1.22.1\\html\\uploadFiles\\partyaffair\\partyday";
//        String replace = fileAaa.replace("-","\\" );
//        Path = Path + replace;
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
            String id = UUID.randomUUID().toString();
            String fileType = filename.substring(filename.lastIndexOf("."));
            String filename1 = filename.substring(0,filename.lastIndexOf("."));
//            String filePath = realPath + replace + "\\" + id + filename;
            String filePath = Path + "\\" + filename;
            Partyday t = new Partyday();
            t.setFileName(filename1);
            t.setFileUrl(filePath);
            t.setFileType(fileType);
            t.setFileSize(size);
            t.setCreateTime(new Date());
//            boolean save = fileService.save(t);
            try {
                f.transferTo(new File(folder,filename));
                partydayService.save(t);

                Partyday partyday = partydayService.getOne(new QueryWrapper<Partyday>().eq("file_name", filename1).eq("file_url", filePath));
//                PartydayContent partydayContent = partydayService.queryPartydayContent(partyday.getFileId());
//                PartydayMonth partydayMonth = partydayService.queryPartydayMonth(partydayContent.getPartydayId());

                PartydayMonth getMonth = partydayService.queryPartydayMonthBymonth(year,month);
                if (getMonth==null){
                    partydayService.insertPartyday(year,month,"");
                    PartydayMonth getMonthid = partydayService.queryPartydayMonthBymonth(year,month);
                    partydayService.insertPartydaycontent(getMonthid.getPartydayId(), partyday.getFileId());
                }else {
                    partydayService.insertPartydaycontent(getMonth.getPartydayId(), partyday.getFileId());
                }
            }catch (IOException e){
                return R.error().put("msg","文件上传失败" );
            }
        }
        System.out.println("正在存储=======================================文件");
        return R.ok().put("stat","文件上传成功" );
    }
    //下载
    @RequestMapping(value = "/download",method = RequestMethod.GET)
    public void download(@RequestParam(value = "filePath", required = true)String filePath, HttpServletResponse res) throws IOException {
        String filePathReal = filePath.replace("%20","+" );
        File file = new File(filePathReal);
        String name = file.getName();
        //读到流中
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(filePathReal));
        byte[] b = new byte[bufferedInputStream.available()];
        bufferedInputStream.read(b);
        bufferedInputStream.close();
        //清空流
        res.reset();
        res.setHeader("Content-Disposition","attachment;fileName=" + new String(name.getBytes()));
        res.setContentType("application/octet-stream");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(res.getOutputStream());
        bufferedOutputStream.write(b);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    //删除单独文件或文件夹
    @RequestMapping(value = "/delete",method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids){
        Partyday file = partydayService.getOne(new QueryWrapper<Partyday>().eq("file_id", ids[0]));
        Path directory = Paths.get(file.getFileUrl());
        try {
            Files.delete(directory);
            if (partydayService.removeByIds(Arrays.asList(ids))){
                PartydayContent partydayContent = partydayService.queryPartydayContent(file.getFileId());
                List<PartydayContent> partydayContent1 = partydayService.queryPartydayContentBypID(partydayContent.getPartydayId());
                if(partydayContent1.size() == 1){
                    partydayService.deletePartyday(partydayContent.getPartydayId());
                }
                partydayService.deletePartydaycontent(file.getFileId());
                return R.ok(directory+",文件已成功删除");
            }else {
                return R.ok("文件删除失败");
            }
        } catch (IOException e) {
            return R.ok("无法删除文件：" + e.getMessage());
        }
    }
}
