package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.model.BasKniftoolsTypeModel;
import com.example.demo.basic.service.BasKniftoolsTypeService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/basKniftoolsType")
public class BasKniftoolsTypeController {
    @Autowired
    private BasKniftoolsTypeService basKniftoolsTypeService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<BasKniftoolsType> list = basKniftoolsTypeService.list(new QueryWrapper<BasKniftoolsType>().isNull("parent_mt_codice"));

        List<BasKniftoolsTypeModel> modelListlist =new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            BasKniftoolsTypeModel Type = new BasKniftoolsTypeModel(list.get(i));
            modelListlist.add(Type);
            List<BasKniftoolsType> listNext = basKniftoolsTypeService.list(new QueryWrapper<BasKniftoolsType>().eq("parent_mt_codice",list.get(i).getMtCodice()).orderByAsc("mt_codice"));
            if (listNext.size()>0){
                for (int j = 0; j < listNext.size(); j++){
                    BasKniftoolsTypeModel Next = new BasKniftoolsTypeModel(listNext.get(j));
                    modelListlist.add(Next);
                }
            }
        }
        return R.ok().put("list", modelListlist);
    }
    @RequestMapping(value = "/queryTreeFparentid", method = RequestMethod.GET)
    public R queryTreeFparentid(@Param("id") String id) {
        String fid=java.net.URLDecoder.decode(id);

        List<BasKniftoolsType> list = basKniftoolsTypeService.list(new QueryWrapper<BasKniftoolsType>().eq("parent_mt_codice",fid).orderByAsc("mt_codice"));

        List<BasKniftoolsTypeModel> modelListlist =new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            BasKniftoolsTypeModel Type = new BasKniftoolsTypeModel(list.get(i));
            modelListlist.add(Type);
            List<BasKniftoolsType> listNext = basKniftoolsTypeService.list(new QueryWrapper<BasKniftoolsType>().eq("parent_mt_codice",list.get(i).getMtCodice()).orderByAsc("mt_codice"));
            if (listNext.size()>0){
                for (int j = 0; j < listNext.size(); j++){
                    BasKniftoolsTypeModel Next = new BasKniftoolsTypeModel(listNext.get(j));
                    modelListlist.add(Next);
                }
            }
        }
        return R.ok().put("list", modelListlist);
    }
//    @RequestMapping(value = "/queryAllTree", method = RequestMethod.GET)
//    public R queryTree() {
//        List<BasKniftoolsType> list = basKniftoolsTypeService.list(new QueryWrapper<BasKniftoolsType>().isNotNull("MT_CODICE"));
//
//        List<BasKniftoolsTypeModel> modelListlist =new ArrayList<>();
//        for (int i = 0; i < list.size(); i++) {
//            BasKniftoolsTypeModel basKniftoolsTypeModel = new BasKniftoolsTypeModel(list.get(i));
//            modelListlist.add(basKniftoolsTypeModel);
//        }
//        return R.ok().put("list", modelListlist);
//    }

}
