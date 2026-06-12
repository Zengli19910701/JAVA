package com.example.demo.djgl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.djgl.entity.Standardmanual;
import com.example.demo.djgl.model.StandardmanualModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StandardmanualMapper extends BaseMapper<Standardmanual> {
    //  标准化手册文件列表
    IPage<StandardmanualModel> queryFileList(Page<StandardmanualModel> page, @Param("searchModel") StandardmanualModel searchModel);
    //添加标准化手册文件类别
    void insertFilelb(@Param("remark") String remark,@Param("fileId") long fileId,@Param("manualCategory") String manualCategory);
    //删除标准化手册文件类别
    void deleteFilelb(@Param("fileId") long fileId);
}
