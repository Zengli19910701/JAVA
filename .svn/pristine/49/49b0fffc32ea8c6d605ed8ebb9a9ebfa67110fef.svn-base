package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.model.WsProCheckModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Transactional
public interface WsProCheckService  extends IBaseService<WsProCheck> {
    //工序报检信息列表
    IPage<WsProCheckModel> getProCheckList(Page<WsProCheckModel> page,String search);

    //--获取该单件该工序的自检合格数
    int getHGCountByBsId(String bsid);

    //--获取该单件该工序的未检数
    int getUnCheckCountByBsId( String bsid);

    //首检界面数据
    List<Map<String, Object>> getFirstCheckList(String laid,String osid);
}
