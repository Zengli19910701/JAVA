package com.example.demo.technology.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.model.BOMModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BOMService extends IBaseService<BOM> {

    boolean addTechnologyVersion(TecVersion tecVersion);

    //  产品的BOM树 数据
    List<BOMModel> queryBOMTreeList(String versionId);

    //  产品的BOM中的自制件树 数据
    List<BOMModel> queryBOMSelfMadeTreeList(String versionId);

    //通过parentId 和 versionId 查询自制件
    List<BOMModel> queryBomChildList(String parentId, String versionId,List<Integer> isSelfMade);

    //获取工号名称
    List<String> queryProjectList(String queryString);
}