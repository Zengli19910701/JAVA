package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.entity.BasMaterial;
import com.example.demo.basic.model.BasMaterialModel;
import com.example.demo.basic.service.BasKniftoolsTypeService;
import com.example.demo.basic.service.BasMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/material")
public class BasMaterialController extends BaseController {
    //物料分类信息（包含工装工具、零部件分类）
    @Autowired
    private BasKniftoolsTypeService basKniftoolsTypeService;
    //物料信息（主数据）
    @Autowired
    private BasMaterialService basMaterialService;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "search", required = false) String search) {
        Page<BasMaterialModel> page = new Page<>(current, size);
        IPage<BasMaterialModel> pageList = basMaterialService.queryMaterialList(page ,firstDataId, search);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("根据物料分类名称获取物料信息列表并分页")
    @RequestMapping(value = "/getMaterial",method = RequestMethod.GET)
    public R getlist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,//物料分类名称
                  @RequestParam(value = "search", required = false) String search) {
        BasKniftoolsType basKniftoolsType = basKniftoolsTypeService.getOne(new QueryWrapper<BasKniftoolsType>().eq("mt_name", firstDataId));
        String flid=basKniftoolsType.getMtCodice();//物料分类编码

        Page<BasMaterial> page = new Page<>(current, size);
        //物料信息
        IPage<BasMaterial> pageList = basMaterialService.page(page,
                new QueryWrapper<BasMaterial>()
                        .likeRight("MATERIALGROUP", flid)//编码以flid开头的零部件
                        .and(i->i.like("oldnumber",search).or().like("newnumber",search).or().like("name",search)) );
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasMaterial basMaterial = basMaterialService.getById(id);
        return R.ok().put("instance", basMaterial);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasMaterial instance) {
        List<Object> basMaterial = basMaterialService.listObjs(new QueryWrapper<BasMaterial>().eq("newnumber", instance.getNewnumber()));
        if (basMaterial.size() > 0) {
            return R.error("物料编码已存在 不可重复使用");
        } else {
            if (basMaterialService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasMaterial instance) {
        if (basMaterialService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasMaterial> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasMaterial basMaterial = new BasMaterial();
        basMaterialService.remove(wrapper);
        if (basMaterialService.update(basMaterial, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}
