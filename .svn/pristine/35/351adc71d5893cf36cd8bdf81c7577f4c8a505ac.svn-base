package com.example.demo.technology.util;

import com.example.demo.technology.model.BOMModel;
import com.example.demo.technology.model.BOMTreeModel;
import com.example.demo.technology.model.BomMiddleModel;
import com.example.demo.technology.model.BomMiddleTreeModel;
import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class FindsBomMiddleChildrenUtil {

    public static List<String> temp = new ArrayList<>();

    /**
     *  queryTree的子方法====1=====
     * 该方法是将entity类型的list集合转换成Model类型的集合
     */
    public static List<BomMiddleTreeModel> wrapTreeDataToTreeList(List<BomMiddleModel> recordList) {
        // 在该方法每请求一次,都要对全局list集合进行一次清理
        List<BomMiddleTreeModel> records = new ArrayList<>();
        for (BomMiddleModel bomMiddleModel : recordList) {
            records.add(new BomMiddleTreeModel(bomMiddleModel));
        }
        List<BomMiddleTreeModel> tree = findChildren(records);
        setEmptyChildrenAsNull(tree);
        return tree;
    }


    /**
     *  queryTree的子方法====2=====
     * 该方法是找到并封装顶级父类的节点到TreeList集合
     */
    private static List<BomMiddleTreeModel> findChildren(List<BomMiddleTreeModel> recordList) {
        List<BomMiddleTreeModel> treeList = new ArrayList<>();
        for (BomMiddleTreeModel branch : recordList) {
            if (branch.getFparentid().equals("0")) {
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
    private static void getGrandChildren(List<BomMiddleTreeModel> treeList,List<BomMiddleTreeModel> recordList) {
        for (BomMiddleTreeModel model : treeList) {
            for (BomMiddleTreeModel m : recordList) {
                if (!m.getFparentid().equals("0") && m.getFparentid().equals(model.getFid())) {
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
    private static void setEmptyChildrenAsNull(List<BomMiddleTreeModel> treeList) {
        for (BomMiddleTreeModel model : treeList) {
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setFisleaf(1);
            } else {
                setEmptyChildrenAsNull(model.getChildren());
                model.setFisleaf(0);
            }

        }
    }


//    /**
//     * 重写树方法 通过重置树，查找叶子结点  返回list============================================================================1
//     */
//    public static List<String> deepDataIdList(List<BOMModel> recordList,String selectId) {
//        List<BOMTreeModel> records = new ArrayList<>();
//        for (BOMModel bomModel : recordList) {
//            records.add(new BOMTreeModel(bomModel));
//        }
//        List<BOMTreeModel> tree = findDeepChildren(records,selectId);
//        List<String> list = new ArrayList<>(deepIds(tree));
////        清除静态数组里面的数据
//        temp.clear();
//        if (list.size() == 0) {
//            list.add(selectId);
//            System.out.println("根节点ID:"+list);
//            return list;
//        } else {
//            System.out.println(list);
//            return list;
//        }
//    }
//
//    /**
//     * treeDataIdList字方法 ====2=============================================================================================2
//     * 该方法是找到并封装顶级父类的节点到TreeList集合
//     */
//    private static List<BOMTreeModel> findDeepChildren(List<BOMTreeModel> recordList,String selectId) {
//        List<BOMTreeModel> treeList = new ArrayList<>();
//        for (BOMTreeModel branch : recordList) {
//            if (selectId == null) {
//                if (branch.getParentId().equals("0")) {
//                    treeList.add(branch);
//                }
//            }
//            if (selectId != null) {
//                if (StringUtils.isNotBlank(branch.getParentId())) {
//                    if (branch.getParentId().equals(selectId)) {
//                        treeList.add(branch);
//                    }
//                }
//            }
//        }
//        getAllChildren(treeList,recordList);
//        return treeList;
//    }
//
//    /**
//     *  回调函数================================================================================================================3
//     *  该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
//     */
//    private static void getAllChildren(List<BOMTreeModel> treeList,List<BOMTreeModel> recordList) {
//        for (BOMTreeModel model : treeList) {
//            for (BOMTreeModel m : recordList) {
//                if (!m.getParentId().equals("0") && m.getParentId().equals(model.getId())) {
//                    model.getChildren().add(m);
//                }
//            }
//            getAllChildren(model.getChildren(), recordList);
//        }
//    }
//
//    /**
//     *  返回最底层叶子结点id集合======================================================================================================4
//     */
//    private static List<String > deepIds(List<BOMTreeModel> treeList) {
//        for (BOMTreeModel model : treeList) {
//            if (model.getChildren().size() == 0) {
//                model.setChildren(null);
//                model.setLeaf(true);
//                String s = model.getId();
//                temp.add(s);
//            } else {
//                deepIds(model.getChildren());
//                model.setLeaf(false);
//            }
//        }
//        return temp;
//    }
//
//
//
//    /**
//     * 重写树方法 通过重置树，查找叶子结点  返回所有节点的ID++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++1
//     */
//    public static List<String> findChildIdList(List<BOMModel> recordList,String selectId) {
//        List<BOMTreeModel> records = new ArrayList<>();
//        for (BOMModel bomModel : recordList) {
//            records.add(new BOMTreeModel(bomModel));
//        }
//        List<BOMTreeModel> tree = findAllChildren(records,selectId);
//        List<String> list = new ArrayList<>(getChildIds(tree));
//        list.add(selectId);
////        清除静态数组里面的数据
//        temp.clear();
//        System.out.println("子节点ID:"+list);
//        return list;
//    }
//
//    /**
//     * treeDataIdList字方法 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++2
//     * 该方法是找到并封装顶级父类的节点到TreeList集合
//     */
//    private static List<BOMTreeModel> findAllChildren(List<BOMTreeModel> recordList,String selectId) {
//        List<BOMTreeModel> treeList = new ArrayList<>();
//        for (BOMTreeModel branch : recordList) {
//            if (selectId == null) {
//                if (branch.getParentId().equals("0")) {
//                    treeList.add(branch);
//                }
//            }
//            if (selectId != null) {
//                if (StringUtils.isNotBlank(branch.getParentId())) {
//                    if (branch.getParentId().equals(selectId)) {
//                        treeList.add(branch);
//                    }
//                }
//            }
//        }
//        queryAllChildren(treeList,recordList);
//        return treeList;
//    }
//
//    /**
//     *  回调函数+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++3
//     *  该方法是找到顶级父类下的所有子节点集合并封装到TreeList集合
//     */
//    private static void queryAllChildren(List<BOMTreeModel> treeList,List<BOMTreeModel> recordList) {
//        for (BOMTreeModel model : treeList) {
//            for (BOMTreeModel m : recordList) {
//                if (!m.getParentId().equals("0") && m.getParentId().equals(model.getId())) {
//                    model.getChildren().add(m);
//                }
//            }
//            queryAllChildren(model.getChildren(), recordList);
//        }
//    }
//
//    /**
//     *  返回最底层叶子结点id集合++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++4
//     */
//    private static List<String > getChildIds(List<BOMTreeModel> treeList) {
//        for (BOMTreeModel bomTreeModel : treeList) {
//            String s = bomTreeModel.getId();
//            temp.add(s);
//            if (bomTreeModel.getChildren().size() == 0) {
//                bomTreeModel.setChildren(null);
//                bomTreeModel.setLeaf(true);
//            } else {
//                getChildIds(bomTreeModel.getChildren());
//                bomTreeModel.setLeaf(false);
//            }
//        }
//        return temp;
//    }
}