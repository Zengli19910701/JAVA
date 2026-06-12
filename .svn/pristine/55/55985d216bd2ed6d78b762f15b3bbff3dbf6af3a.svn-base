package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.TecVersion;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Transactional
public interface TecVersionService extends IBaseService<TecVersion> {
    //版本复制
    boolean versionCopy(String versionId, String newVersionId, String newVersionNo);

    //工艺文件导入
    List<String> impTec(MultipartFile file,String versionId) throws IOException;
}