package com.example.demo.aps.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsManuOrder;
import com.example.demo.aps.mapper.ApsManuOrderMapper;
import com.example.demo.aps.model.ApsManuOrderModel;
import com.example.demo.aps.service.ApsManuOrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApsManuOrderServiceImpl extends BaseServiceImpl<ApsManuOrderMapper, ApsManuOrder> implements ApsManuOrderService {
    @Override
    public IPage<ApsManuOrderModel> getManuOrderList(Page<ApsManuOrderModel> page, String search) {
        return baseMapper.getManuOrderList(page,search);
    }

    @Override
    public ApsManuOrderModel getManuOrderByID(String id) {
        return baseMapper.getManuOrderByID(id);
    }
    @Override
    public List<ApsManuOrderModel> getManuOrderByBomseq(String bomseq,String ProjectId) {
        return baseMapper.getManuOrderByBomseq(bomseq,ProjectId);
    }

    @Override
    public void updateQTY(String id, int qty) {
        baseMapper.updateQTY(id,qty);
    }

    @Override
    public List<String> QueryDistProject(){
        return baseMapper.QueryDistProject();
    };
    @Override
    public List<ApsManuOrderModel> queryBomTreeList(String fprojectid) { return baseMapper.queryBomTreeList(fprojectid); }

    @Override
    public IPage<ApsManuOrderModel> getManuBOMChildList(Page<ApsManuOrderModel> page, String search, String ChildBomorder,String ProjectId) {
        return baseMapper.getManuBOMChildList(page,search,ChildBomorder,ProjectId);
    }
}
