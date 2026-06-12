package com.example.demo.technology.util;



import com.example.demo.technology.model.ProductionSfBomModel;
import com.example.demo.technology.model.ProductionSfTreeBomModel;

import java.util.ArrayList;
import java.util.List;

public class FindsBomTreeChildrenUtil {
    public static List<String> temp = new ArrayList<>();

    //部门树信息-树结构
    //private static List<DeviceTreeModel> sysDepartTreeList = new ArrayList<DeviceTreeModel>();

    //部门树id-树结构
    //private static List<DevicedModel> idList = new ArrayList<>();


    /**
     * queryTreeList的子方法 ====1=====
     * 该方法是s将SysDepart类型的list集合转换成SysDepartTreeModel类型的集合
     */

    public static List<ProductionSfTreeBomModel> wrapTreeDataToTreeList2(List<ProductionSfBomModel> recordList) {
        // 在该方法每请求一次,都要对全局list集合f进行一次清理
        List<ProductionSfTreeBomModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ProductionSfBomModel productionBomModel = recordList.get(i);
            records.add(new ProductionSfTreeBomModel(productionBomModel));
        }
        List<ProductionSfTreeBomModel> tree = findChildren2(records);
        setEmptyChildrenAsNull2(tree);
        return tree;
    }

    /**
     * queryTreeList的子方法 ====2=====
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<ProductionSfTreeBomModel> findChildren2(List<ProductionSfTreeBomModel> recordList) {
        List<ProductionSfTreeBomModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ProductionSfTreeBomModel branch = recordList.get(i);
//            if (oConvertUtils.isEmpty(branch.getParentid())) {
            if (oConvertUtils.isNotEmpty(branch.getParentid())) {
                if (branch.getParentid().equals("0")) {
                    treeList.add(branch);
                }
            }

        }
        getGrandChildren(treeList,recordList);

        //idList = departIdList;
        return treeList;
    }







    /**
     * queryTreeList的子方法====3====
     *该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    private static void getGrandChildren(List<ProductionSfTreeBomModel> treeList,List<ProductionSfTreeBomModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            ProductionSfTreeBomModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                ProductionSfTreeBomModel m = recordList.get(i1);
                if (m.getParentid()!=null && m.getParentid().equals(model.getId())) {
                    model.getChildren().add(m);
                }
            }
            // getGrandChildren(treeList.get(i).getChildren(), recordList, idList.get(i).getChildren());
            getGrandChildren(treeList.get(i).getChildren(), recordList);
        }

    }



    private static void setEmptyChildrenAsNull2(List<ProductionSfTreeBomModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            ProductionSfTreeBomModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
            }else{
                setEmptyChildrenAsNull2(model.getChildren());
                model.setLeaf(false);
            }

        }
    }



}



