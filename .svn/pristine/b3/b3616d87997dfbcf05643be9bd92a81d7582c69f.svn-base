package com.example.demo.technology.service.impl;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.mapper.BOMMapper;
import com.example.demo.technology.model.BOMModel;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BOMServiceImpl extends BaseServiceImpl<BOMMapper, BOM> implements BOMService {

    @Autowired
    BpmManager bpmManager;
    @Autowired
    TecVersionService tecVersionService;
    @Autowired
    BOMService bomService;

    public boolean addTechnologyVersion(TecVersion tecVersion) {
        tecVersion.setCreateTime(new Date());
        tecVersion.setCreateUserId(securityUtils.getCurrentUserId());
        tecVersion.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        BOM bom = new BOM();
        bom.setTecversionid(tecVersion.getId());
        bom.setInventoryid(tecVersion.getInventoryId());
        bom.setParentid("0");
        if (!tecVersionService.save(tecVersion) || !bomService.save(bom)) {
            return false;
        }
        // 创建流程实例
        bpmManager.createFlowInstanceByCode(tecVersion.getFlowCode(),tecVersion.getId());
        return true;
    }


    public List<BOMModel> queryBOMTreeList(String versionId) {
        return baseMapper.queryBOMTreeList(versionId);
    }

    public List<BOMModel> queryBOMSelfMadeTreeList(String versionId) {
        return baseMapper.queryBOMSelfMadeTreeList(versionId);
    }


    //通过parentId 和 versionId 查询自制件
    public List<BOMModel> queryBomChildList(String parentId, String versionId,List<Integer> isSelfMade){
        return baseMapper.queryBomChildList(parentId, versionId, isSelfMade);
    }

    public List<String> queryProjectList(String queryString){
        return baseMapper.queryProjectList(queryString);
    }


}