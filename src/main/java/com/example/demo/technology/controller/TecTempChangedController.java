package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.MapWrapper;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.model.ManuProcessModel;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.technology.entity.TecTempChanGxzb;
import com.example.demo.technology.entity.TecTempChanged;
import com.example.demo.technology.entity.TechnologyFile;
import com.example.demo.technology.service.TecTempChanGxzbService;
import com.example.demo.technology.service.TecTempChangedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/tecTempChanged")
public class TecTempChangedController {

    @Autowired
    private TecTempChangedService tecTempChangedService;

    @Autowired
    private ManuProcessService manuProcessService;

    @Autowired
    private TecTempChanGxzbService tecTempChanGxzbService;

    @Autowired
    private IAceCode iAceCode;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String,Object> params){
        int current=Integer.parseInt((String)params.get("current"));
        int size=Integer.parseInt((String)params.get("size"));
        Page<TecTempChanged> page=new Page<>(current,size);
        IPage list=tecTempChangedService.page(page, MapWrapper.getEqualInstance(params));
        return R.ok().put("page",list);
    }

    @RequestMapping(value = "/list/paramJson",method = RequestMethod.POST)
    public R listByParamJson(@RequestBody Map<String,Object> params){
        int current=(Integer)params.get("current");
        int size=(Integer)params.get("size");
        String laId = (String)params.get("laid");
        String olCodice = (String)params.get("olcodice");
        Page<TecTempChanged> page=new Page<>(current,size);
        QueryWrapper<TecTempChanged> wrapper = new QueryWrapper<TecTempChanged>()
                .eq(StringUtils.isNotBlank(laId), "LAID", laId)
                .eq(StringUtils.isNotBlank(olCodice), "OLCODICE", olCodice).orderByDesc("APPLYTIME");
        IPage list=tecTempChangedService.page(page,wrapper);
        return R.ok().put("page",list);
    }

    @RequestMapping(value = "/{formId}",method = RequestMethod.GET)
    public R get(@PathVariable("formId") String formId){
        String id = formId;
        TecTempChanged instance=tecTempChangedService.getById(formId);
        return R.ok().put("instance",instance);
    }

    @RequestMapping(value = "getFirstDeptname/{id}",method = RequestMethod.GET)
    public R getFirstDeptname(@PathVariable("id")String id){
        List<Map<String, Object>> firstDeptname = tecTempChangedService.getFirstDeptname(id);
        return R.ok().put("dep",firstDeptname);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody TecTempChanged tecTempChanged){
        if(tecTempChangedService.save(tecTempChanged)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody TecTempChanged tecTempChanged){
        if(tecTempChangedService.updateById(tecTempChanged)){
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids){
        if(tecTempChangedService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "/add/tecTempChanged",method = RequestMethod.POST)
    public R addComponentSample(@RequestBody TecTempChanged tecTempChanged){
        String tecTempChangeCode = iAceCode.getNextNum("znzz-szf-a", "tecTempChangeNo");
        tecTempChanged.setChangeformno("LSBG"+tecTempChangeCode);
        if(tecTempChangedService.addTemporaryTecUpdate(tecTempChanged)){
            //主表保存成功之后,获取计划编号任务信息插入临时工艺变更工序子表中存档
            String olcodice = tecTempChanged.getOlcodice();
            QueryWrapper<ManuProcess> queryWrapper = new QueryWrapper<ManuProcess>()
                    .eq("ol_codice", olcodice)
                    .select("la_codseq", "la_id", "opname","LA_STATUS","CL_CODICE")
                    .orderByAsc("la_codseq");
            List<ManuProcess> list = manuProcessService.list(queryWrapper);
            //遍历存储
            TecTempChanGxzb tecTempChanGxzb = new TecTempChanGxzb();
            ManuProcess manuProcess = new ManuProcess();
            for(int i = 0;i<= list.size()-1;i++){
                tecTempChanGxzb.setCreatedBy(tecTempChanged.getUsername());//发起人
                tecTempChanGxzb.setCreatedTime(new Date());//创建时间
                tecTempChanGxzb.setId(UUID.randomUUID().toString());
                tecTempChanGxzb.setParentid(tecTempChanged.getId());
                manuProcess = list.get(i);
                tecTempChanGxzb.setWpseq(Integer.parseInt(manuProcess.getLaCodseq()));//工序号
                tecTempChanGxzb.setOprationname(manuProcess.getOpname());//工序名称
                tecTempChanGxzb.setLaid(manuProcess.getLaId());//任务ID
                tecTempChanGxzb.setCurrentflag(manuProcess.getLaStatus());//任务状态
                tecTempChanGxzb.setOldworkcenter(manuProcess.getClCodice());//旧工作中心
                tecTempChanGxzb.setEdittype("未变更");
                tecTempChanGxzbService.save(tecTempChanGxzb);
            }
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }
}
