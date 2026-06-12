package com.example.demo.abnormal.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.abnormal.entity.AbnReceive;
import com.example.demo.abnormal.entity.AbnReceive;
import com.example.demo.abnormal.model.AbnReceiveModel;
import com.example.demo.abnormal.model.AbnReceiveModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;


@Transactional
public interface AbnReceiveService extends IBaseService<AbnReceive>  {
    IPage<AbnReceiveModel> queryAbnReceiveList(Page<AbnReceiveModel> page, @Param("search")AbnReceiveModel search);
    Boolean updateExceById(Map<String,String> param);
}
