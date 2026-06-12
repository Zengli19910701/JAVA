package com.example.demo.station.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.MapWrapper;
import com.example.demo.station.entity.WipProblem;
import com.example.demo.station.model.MesUserInfoModel;
import com.example.demo.station.service.IProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/problem")
public class ProblemController extends BaseController {
    @Autowired
    private IProblemService problemService;

    @GetMapping(value = "/{id}")
    public R get(@PathVariable("id")String id){
        WipProblem instance=problemService.getById(id);
        return R.ok().put("instance",instance);
    }

    @GetMapping()
    public R list(@RequestParam Map<String,Object> params){
        int current = (Integer) params.get("current");
        int size = (Integer) params.get("size");
        Page<WipProblem> page=new Page<>(current,size);
        IPage list=problemService.page(page, MapWrapper.getEqualInstance(params));
        return R.ok().put("page",list);
    }

    @PostMapping(value = "/list/paramJson")
    public R listByParamJson(@RequestBody Map<String,Object> params){
        int current = (Integer) params.get("current");
        int size = (Integer) params.get("size");
        Page<WipProblem> page=new Page<>(current,size);
        IPage list=problemService.page(page,MapWrapper.getInstanceByParamJson(params));
        return R.ok().put("page",list);
    }

    @PostMapping()
    public R save(@RequestBody WipProblem wipProblem) {
        if (problemService.save(wipProblem)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

//    @RequestMapping(method = RequestMethod.POST)
//    public R list(@RequestBody Map<String, Object> params) {
//        int current = Integer.parseInt(params.get("current").toString());
//        int size = Integer.parseInt(params.get("size").toString());
//        IPage<WipProblem> pageList = problemService
//                .page(new Page<>(current, size),
//                        new QueryWrapper<WipProblem>()
//                                .eq(StringUtils.isNotBlank(params.get("reporterId").toString()),
//                                        "reporter_id",
//                                        params.get("reporterId").toString()));
//        return R.ok().put("page", pageList);
//    }

    @RequestMapping(value = "/getMesUserInfo/{id}", method = RequestMethod.GET)
    public R getMesUserInfo(@PathVariable("id") String staffId) {
        MesUserInfoModel mesUserInfoModel = problemService.getMesUserInfo(staffId);
        return R.ok().put("instance", mesUserInfoModel);
    }

    @PutMapping()
    public R update(@RequestBody WipProblem wipProblem) {
        wipProblem.setCloseFlag(1);
        if (problemService.updateById(wipProblem)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @DeleteMapping()
    public R delete(@RequestBody String[] ids){
        if(problemService.removeByIds(Arrays.asList(ids))){
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @PostMapping(value = "/add/addProblem")
    public R addProblem(@RequestBody WipProblem wipProblem){
        if(problemService.addProblem(wipProblem)){
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }
}
