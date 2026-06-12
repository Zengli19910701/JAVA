package com.example.demo.aps.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aps.model.*;
import com.example.demo.aps.service.ApsManuOrderService;
import com.example.demo.aps.service.ApsManuProcessService;
import com.example.demo.aps.service.impl.ApsBomServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ApsBom")
public class ApsBomController extends BaseController {
    @Autowired
    private ApsBomServiceImpl apsbomServiceImpl;
    @Autowired
    private ApsManuOrderService apsmanuOrderSvr;
    @Autowired
    private ApsManuProcessService apsmanuProcessSvr;
    /**
     * 返回BOM树 （包括自制件和非自制件）
     * @param params
     * @return
     */
    @RequestMapping(value = "queryApsBomTreeList",method = RequestMethod.GET)
    public R queryBOMTreeList(@RequestParam Map<String, Object> params) {
//        List<String> Projectlist= apsbomServiceImpl.QueryDistProject();
//        apsmanuOrderSvr.QueryDistProject();
//        //封装工号根节点
//        List<ApsBomTreeModel> top = new ArrayList<>();
//        for(int i=0;i<Projectlist.size();i++){
//            List<ApsBomModel> ist = apsbomServiceImpl.queryBomMiddleTreeList(Projectlist.get(i));
//            List<ApsBomTreeModel> list = FindsApsBomChildrenUtil.wrapTreeDataToTreeList(ist);
//            ApsBomTreeModel  borTree = new ApsBomTreeModel();
//            borTree.setFname(Projectlist.get(i));
//            borTree.setChildren(list);
//            top.add(borTree);
//        }
//        return R.ok().put("list", top);
        List<String> Projectlist= apsmanuOrderSvr.QueryDistProject();
        //封装工号根节点
        List<ApsManuOrderTreeModel> top = new ArrayList<>();
        for(int i=0;i<Projectlist.size();i++){
//            List<ApsBomModel> ist = apsbomServiceImpl.queryBomMiddleTreeList(Projectlist.get(i));
            List<ApsManuOrderModel> ist=apsmanuOrderSvr.queryBomTreeList(Projectlist.get(i));
            List<ApsManuOrderTreeModel> list = wrapTreeDataToTreeList(ist,Projectlist.get(i));
            ApsManuOrderTreeModel  borTree = new ApsManuOrderTreeModel();
            borTree.setFname(Projectlist.get(i));
            borTree.setChildren(list);
            top.add(borTree);
        }
        return R.ok().put("list", top);
    }
    public  List<ApsManuOrderTreeModel> wrapTreeDataToTreeList(List<ApsManuOrderModel> recordList,String ProjectId) {
        // 在该方法每请求一次,都要对全局list集合进行一次清理
        List<ApsManuOrderTreeModel> records = new ArrayList<>();
        for (ApsManuOrderModel apsManuOrderModel : recordList) {
            records.add(new ApsManuOrderTreeModel(apsManuOrderModel));
        }
        List<ApsManuOrderTreeModel> tree = findChildren(records,ProjectId);
        setEmptyChildrenAsNull(tree);
        return tree;
    }

    public  List<ApsManuOrderTreeModel> findChildren(List<ApsManuOrderTreeModel> recordList,String ProjectId) {
        List<ApsManuOrderTreeModel> treeList = new ArrayList<>();
        Optional<Integer> min=recordList.stream().map(model->model.getFbompath().length()).reduce(Integer::min);
        Integer max=treeList.stream().map(model->model.getFbompath().length()).reduce(2,Integer::max);
        for (ApsManuOrderTreeModel branch : recordList) {
            List<ApsManuOrderModel> apsManuOrderModel= apsmanuOrderSvr.getManuOrderByBomseq(branch.getFbompath().substring(0,branch.getFbompath().length()-3),ProjectId);
            if ((apsManuOrderModel==null)|| branch.getFbompath().length()==min.get()){
                treeList.add(branch);
            }
        }
        getGrandChildren(treeList,recordList);
        return treeList;
    }

    /**
     *  queryTree的子方法====3====
     *该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    public  void getGrandChildren(List<ApsManuOrderTreeModel> treeList, List<ApsManuOrderTreeModel> recordList) {
        for (ApsManuOrderTreeModel model : treeList) {
            for (ApsManuOrderTreeModel m : recordList) {
                if ( m.getFbompath().substring(0,m.getFbompath().length()-3).equals(model.getFbompath())&&(m.getFbompath().length()==model.getFbompath().length()+3)) {
                    model.getChildren().add(m);
                }
            }
            // getGrandChildren(treeList.get(i).getChildren(), recordList, idList.get(i).getChildren());
            getGrandChildren(model.getChildren(), recordList);
        }

    }

    /**
     * queryTree的子方法 ====4====
     * 该方法是将子节点为空的List集合设置为Null值
     */
    public  void setEmptyChildrenAsNull(List<ApsManuOrderTreeModel> treeList) {
        for (ApsManuOrderTreeModel model : treeList) {
            if(model.getChildren()==null){
                continue;
            }
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
            } else {
                setEmptyChildrenAsNull(model.getChildren());
            }

        }
    }
    //获取BOM子项清单列表
    @RequestMapping(value = "/childApsbom",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "fid") String fid) {

        //解析查询框输入内容，智能查询
        if(search.contains("自制"))
        {
            search="10030";
        }else if(search.contains("外购"))
        {
            search="10040";
        }else if(search.contains("委外"))
        {
            search="10050";
        }
        else if(search.contains("规划"))
        {
            search="10010";
        }else if(search.contains("虚拟"))
        {
            search="10020";
        }else if(search.contains("其他"))
        {
            search="10060";
        }

        Page<ApsManuOrderModel> page = new Page<>(current, size);
        IPage<ApsManuOrderModel> pageList=null;
        ApsManuOrderModel CurrentApsManuOrderModel =apsmanuOrderSvr.getManuOrderByID(fid);
        if(CurrentApsManuOrderModel!=null){
        String ChildBomorder=CurrentApsManuOrderModel.getBomorder();
        String ProjectId=CurrentApsManuOrderModel.getProjectname();
        pageList=apsmanuOrderSvr.getManuBOMChildList(page,search,ChildBomorder,ProjectId);
//        pageList = apsbomServiceImpl.getBOMChildList(page,search,fid);/
        return R.ok().put("page", pageList);
        }
        return R.error("error");
    }

    //获取BOM工艺信息
    @RequestMapping(value = "/ApsbomProcess",method = RequestMethod.GET)
    public R getbomProcesslist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "fid") String fid) {
        Page<ApsManuProcessModel> page = new Page<>(current, size);
        IPage<ApsManuProcessModel> pageList=null;
        ApsManuOrderModel NowApsManuOrderModel =apsmanuOrderSvr.getManuOrderByID(fid);
        String olCodice=NowApsManuOrderModel.getOlCodice();
        pageList = apsmanuProcessSvr.getManuBomProcessList(page,search,olCodice);
//        pageList = apsbomServiceImpl.getBOMPorcessList(page,search,fid);
        return R.ok().put("page", pageList);
    }
}