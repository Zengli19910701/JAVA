package com.example.demo.djgl.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.djgl.entity.djFile;
import com.example.demo.djgl.service.djFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class djFileController extends BaseController {
    private final static String realPath = "D:\\fileupload";
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

    @Autowired
    private djFileService fileService;

    //    @AceAuth("获取所有文件")
    @RequestMapping(value = "/getFileList",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "searchModel") String searchModel) {
        djFile file = JSONObject.parseObject(searchModel,djFile.class);
        String fileName = file.getFileName();
        String fjMainid = file.getFjMainid();
        Page<djFile> page = new Page<>(current, size);
        IPage<djFile> pageList = fileService.page(page, new QueryWrapper<djFile>()
                .like(StringUtils.isNotBlank(fileName),"FILE_NAME",fileName )
                .like(StringUtils.isNotBlank(fjMainid),"FJ_MAINID",fjMainid )

        );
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
        String format = sdf.format(new Date());
        String replace = format.replace("/","\\" );
//        File folder = new File(realPath + replace);
        String Path = "D:\\";
        Path = Path + fileAaa;
        File folder = new File(Path + "\\" + replace);
        if (!folder.isDirectory()){
            boolean created = folder.mkdirs();
            if (created) {
                System.out.println("文件夹已创建：" + Path + "\\" + replace);
            } else {
                System.out.println("文件夹创建失败：" + Path + "\\" + replace);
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
            String filePath = Path + "\\" +replace + "\\" + filename;
            djFile t = new djFile();
            t.setFileName(filename1);
            t.setFjMainid(fileAaa);
            t.setFileType(fileType);
            t.setFileDate(new Date());
            t.setFilePath(filePath);
            t.setFileAaa(fileAaa);
            t.setUserName(userId);
            t.setFileSize(size);
            t.setId(id);
//            boolean save = fileService.save(t);
            try {
                f.transferTo(new File(folder,filename));
                fileService.save(t);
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
        djFile file = fileService.getOne(new QueryWrapper<djFile>().eq("id", ids[0]));
        Path directory = Paths.get(file.getFilePath());
        try {
            Files.delete(directory);
            if (fileService.removeByIds(Arrays.asList(ids))){
                return R.ok(directory+",文件已成功删除");
            }else {
                return R.ok("文件删除失败");
            }
        } catch (IOException e) {
            return R.ok("无法删除文件：" + e.getMessage());
        }
    }

}
