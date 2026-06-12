package com.example.demo.basic.utils;

import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class FindsInventoryCategoryChildrenUtil {

    public static List<String> temp = new ArrayList<>();

    /**
     * queryTree的子方法====1=====
     * 该方法是将entity类型的list集合转换成Model类型的集合
     */
    public static List<InventoryCategoryTreeModel> wrapTreeDataToTreeList(List<BasInventoryCategory> recordList) {
        // 在该方法每请求一次,都要对全局list集合进行一次清理
        List<InventoryCategoryTreeModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            BasInventoryCategory BasInventoryCategory = recordList.get(i);
            records.add(new InventoryCategoryTreeModel(BasInventoryCategory));
        }
        List<InventoryCategoryTreeModel> tree = findChildren(records);
        setEmptyChildrenAsNull(tree);
        return tree;
    }


    /**
     * queryTree的子方法====2=====
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<InventoryCategoryTreeModel> findChildren(List<InventoryCategoryTreeModel> recordList) {
        List<InventoryCategoryTreeModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            InventoryCategoryTreeModel branch = recordList.get(i);
            if (branch.getParentId().equals("0") ) {
                treeList.add(branch);
            }
        }
        getGrandChildren(treeList, recordList);
        return treeList;
    }

    /**
     * queryTree的子方法====3====
     * 该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    private static void getGrandChildren(List<InventoryCategoryTreeModel> treeList, List<InventoryCategoryTreeModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            InventoryCategoryTreeModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                InventoryCategoryTreeModel m = recordList.get(i1);
                if (m.getParentId() != null && m.getParentId().equals(model.getId())) {
                    model.getChildren().add(m);
                }
            }
            // getGrandChildren(treeList.get(i).getChildren(), recordList, idList.get(i).getChildren());
            getGrandChildren(treeList.get(i).getChildren(), recordList);
        }

    }


    /**
     * queryTree的子方法 ====4====
     * 该方法是将子节点为空的List集合设置为Null值
     */
    private static void setEmptyChildrenAsNull(List<InventoryCategoryTreeModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            InventoryCategoryTreeModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
            } else {
                setEmptyChildrenAsNull(model.getChildren());
                model.setLeaf(false);
            }

        }
    }


    /**
     * 重写树方法 通过重置树，查找叶子结点  返回list============================================================================1
     */
    public static List<String> deepDataIdList(List<BasInventoryCategory> recordList, String selectId) {
        List<InventoryCategoryTreeModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            BasInventoryCategory basInventoryCategory = recordList.get(i);
            records.add(new InventoryCategoryTreeModel(basInventoryCategory));
        }
        List<InventoryCategoryTreeModel> tree = findDeepChildren(records, selectId);
        List<String> list = new ArrayList<>();
        list.addAll(deepIds(tree));
//        清除静态数组里面的数据
        temp.clear();
//        if (list.size() == 0) {
            list.add(selectId);
            return list;
//        } else {
//            return list;
//        }
    }

    /**
     * treeDataIdList字方法 ====2=============================================================================================2
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<InventoryCategoryTreeModel> findDeepChildren(List<InventoryCategoryTreeModel> recordList, String selectId) {
        List<InventoryCategoryTreeModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            InventoryCategoryTreeModel branch = recordList.get(i);
            if (StringUtils.isBlank(selectId)) {
                if (branch.getParentId().equals("0")) {
                    treeList.add(branch);
                }
            }
            if (StringUtils.isNotBlank(selectId)) {
                if (StringUtils.isNotBlank(branch.getParentId())) {
                    if (branch.getParentId().equals(selectId)) {
                        treeList.add(branch);
                    }
                }
            }
        }
        getAllChildren(treeList, recordList);
        return treeList;
    }

    /**
     * 回调函数================================================================================================================3
     * 该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    private static void getAllChildren(List<InventoryCategoryTreeModel> treeList, List<InventoryCategoryTreeModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            InventoryCategoryTreeModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                InventoryCategoryTreeModel m = recordList.get(i1);
                if (m.getParentId() != null && m.getParentId().equals(model.getId())) {
                    model.getChildren().add(m);
                }
            }
            getAllChildren(treeList.get(i).getChildren(), recordList);
        }
    }

    /**
     * 返回最底层叶子结点id集合======================================================================================================4
     */
    private static List<String> deepIds(List<InventoryCategoryTreeModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            InventoryCategoryTreeModel model = treeList.get(i);
            String s = treeList.get(i).getId();
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
                temp.add(s);
            } else {
                temp.add(s);
                deepIds(model.getChildren());
                model.setLeaf(false);
            }
        }
        return temp;
    }
}