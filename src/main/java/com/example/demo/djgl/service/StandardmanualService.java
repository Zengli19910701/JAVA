package com.example.demo.djgl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.djgl.entity.Standardmanual;
import com.example.demo.djgl.model.StandardmanualModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface StandardmanualService extends IBaseService<Standardmanual> {
    //  标准化手册文件列表
    IPage<StandardmanualModel> queryFileList(Page<StandardmanualModel> page, StandardmanualModel searchModel);
    //添加标准化手册文件类别
    void insertFilelb(String remark,long fileId,String manualCategory);
    //删除标准化手册文件类别
    void deleteFilelb(long fileId);
}
