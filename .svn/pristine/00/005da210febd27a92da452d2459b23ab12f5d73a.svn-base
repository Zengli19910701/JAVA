package com.example.demo.production.util;

import com.example.demo.production.model.ScBOMModel;
import com.example.demo.production.model.ScBOMTreeModel;
import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class FindsScBOMChildrenUtil {

    public static List<String> temp = new ArrayList<>();

    /**
     *  queryTree的子方法====1=====
     * 该方法是将entity类型的list集合转换成Model类型的集合
     */
    public static List<ScBOMTreeModel> wrapTreeDataToTreeList(List<ScBOMModel> recordList) {
        // 在该方法每请求一次,都要对全局list集合进行一次清理
        List<ScBOMTreeModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMModel scBomModel = recordList.get(i);
            records.add(new ScBOMTreeModel(scBomModel));
        }
        List<ScBOMTreeModel> tree = findChildren(records);
        setEmptyChildrenAsNull(tree);
        return tree;
    }


    /**
     *  queryTree的子方法====2=====
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<ScBOMTreeModel> findChildren(List<ScBOMTreeModel> recordList) {
        List<ScBOMTreeModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMTreeModel branch = recordList.get(i);
            if (branch.getParentId().equals("0")) {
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
    private static void getGrandChildren(List<ScBOMTreeModel> treeList,List<ScBOMTreeModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            ScBOMTreeModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                ScBOMTreeModel m = recordList.get(i1);
                if (m.getParentId().equals(model.getTecBomId())) {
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
    private static void setEmptyChildrenAsNull(List<ScBOMTreeModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            ScBOMTreeModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
            }else{
                setEmptyChildrenAsNull(model.getChildren());
                model.setLeaf(false);
            }

        }
    }


    /**
     * 重写树方法 通过重置树，查找叶子结点  返回list============================================================================1
     */
    public static List<String> deepDataIdList(List<ScBOMModel> recordList,String selectId) {
        List<ScBOMTreeModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMModel scBomModel = recordList.get(i);
            records.add(new ScBOMTreeModel(scBomModel));
        }
        List<ScBOMTreeModel> tree = findDeepChildren(records,selectId);
        List<String> list = new ArrayList<>();
        list.addAll(deepIds(tree));
//        清除静态数组里面的数据
        temp.clear();
        if (list.size() == 0) {
            list.add(selectId);
            System.out.println("根节点ID:"+list);
            return list;
        } else {
            System.out.println(list);
            return list;
        }
    }

    /**
     * treeDataIdList字方法 ====2=============================================================================================2
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<ScBOMTreeModel> findDeepChildren(List<ScBOMTreeModel> recordList,String selectId) {
        List<ScBOMTreeModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMTreeModel branch = recordList.get(i);
            if (StringUtils.isEmpty(selectId)) {
                if (branch.getParentId().equals("0")) {
                    treeList.add(branch);
                }
            }else {
                if(!branch.getParentId().equals("0")){
                    if (branch.getParentId().equals(selectId)) {
                        treeList.add(branch);
                    }
                }
            }
        }
        getAllChildren(treeList,recordList);
        return treeList;
    }

    /**
     *  回调函数================================================================================================================3
     *  该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    private static void getAllChildren(List<ScBOMTreeModel> treeList,List<ScBOMTreeModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            ScBOMTreeModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                ScBOMTreeModel m = recordList.get(i1);
                if (m.getParentId().equals(model.getTecBomId())) {
                    model.getChildren().add(m);
                }
            }
            getAllChildren(treeList.get(i).getChildren(), recordList);
        }
    }

    /**
     *  返回最底层叶子结点id集合======================================================================================================4
     */
    private static List<String > deepIds(List<ScBOMTreeModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            ScBOMTreeModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
                String s = treeList.get(i).getId();
                temp.add(s);
            } else {
                deepIds(model.getChildren());
                model.setLeaf(false);
            }
        }
        return temp;
    }



    /**
     * 重写树方法 通过重置树，查找叶子结点  返回所有节点的ID++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++1
     */
    public static List<String> findChildIdList(List<ScBOMModel> recordList,String selectId) {
        List<ScBOMTreeModel> records = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMModel scBomModel = recordList.get(i);
            records.add(new ScBOMTreeModel(scBomModel));
        }
        List<ScBOMTreeModel> tree = findAllChildren(records,selectId);
        List<String> list = new ArrayList<>();
        list.addAll(getChildIds(tree));
        list.add(selectId);
//        清除静态数组里面的数据
        temp.clear();
        System.out.println("子节点ID:"+list);
        return list;
    }

    /**
     * treeDataIdList字方法 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++2
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<ScBOMTreeModel> findAllChildren(List<ScBOMTreeModel> recordList,String selectId) {
        List<ScBOMTreeModel> treeList = new ArrayList<>();
        for (int i = 0; i < recordList.size(); i++) {
            ScBOMTreeModel branch = recordList.get(i);
            if (StringUtils.isEmpty(selectId)) {
                if (branch.getParentId().equals("0")) {
                    treeList.add(branch);
                }
            }else {
                if(!branch.getParentId().equals("0")){
                    if (branch.getParentId().equals(selectId)) {
                        treeList.add(branch);
                    }
                }
            }
        }
        queryAllChildren(treeList,recordList);
        return treeList;
    }

    /**
     *  回调函数+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++3
     *  该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
     */
    private static void queryAllChildren(List<ScBOMTreeModel> treeList,List<ScBOMTreeModel> recordList) {
        for (int i = 0; i < treeList.size(); i++) {
            ScBOMTreeModel model = treeList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                ScBOMTreeModel m = recordList.get(i1);
                if (m.getParentId().equals(model.getTecBomId())) {
                    model.getChildren().add(m);
                }
            }
            queryAllChildren(treeList.get(i).getChildren(), recordList);
        }
    }

    /**
     *  返回最底层叶子结点id集合++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++4
     */
    private static List<String > getChildIds(List<ScBOMTreeModel> treeList) {
        for (int i = 0; i < treeList.size(); i++) {
            String s = treeList.get(i).getId();
            temp.add(s);
            ScBOMTreeModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
            } else {
                getChildIds(model.getChildren());
                model.setLeaf(false);
            }
        }
        return temp;
    }
}