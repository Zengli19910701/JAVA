package com.example.demo.station.util;

import com.example.demo.station.model.ProductCategoryIdModel;
import com.example.demo.station.model.ProductModel;
import com.example.demo.station.model.ProductTreeModel;

import java.util.ArrayList;
import java.util.List;

public class FindProductChildrenUtil {
    public static List<ProductTreeModel> wrapTreeDataToTreeList(List<ProductModel> recordList){
        List<ProductCategoryIdModel> idList=new ArrayList<>();
        List<ProductTreeModel> records=new ArrayList<>();
        for(int i=0;i<recordList.size();i++){
            ProductModel productModel=recordList.get(i);
            records.add(new ProductTreeModel(productModel));
        }
        List<ProductTreeModel> tree=findChildren(records,idList);
        setEmptyChildrenAsNull(tree);
        return tree;
    }

    private static List<ProductTreeModel> findChildren(List<ProductTreeModel> recordList,List<ProductCategoryIdModel> departIdList){
        List<ProductTreeModel> treeList=new ArrayList<>();
        for(int i=0;i<recordList.size();i++){
            ProductTreeModel branch=recordList.get(i);
            if("0".equals(branch.getParentId())){
                treeList.add(branch);
                ProductCategoryIdModel departIdModel=new ProductCategoryIdModel().convert(branch);
                departIdList.add(departIdModel);
                departIdList.add(departIdModel);
            }
        }
        getGrandChildren(treeList,recordList,departIdList);
        return treeList;
    }

    private static void getGrandChildren(List<ProductTreeModel> treeList,List<ProductTreeModel> recordList,List<ProductCategoryIdModel> idList){
        for (int i = 0; i < treeList.size(); i++) {
            ProductTreeModel model = treeList.get(i);
            ProductCategoryIdModel idModel = idList.get(i);
            for (int i1 = 0; i1 < recordList.size(); i1++) {
                ProductTreeModel m = recordList.get(i1);
                if (m.getParentId() != null && m.getParentId().equals(model.getId())) {
                    model.getChildren().add(m);
                    ProductCategoryIdModel dim = new ProductCategoryIdModel().convert(m);
                    idModel.getChildren().add(dim);
                }
            }
            getGrandChildren(treeList.get(i).getChildren(), recordList, idList.get(i).getChildren());
        }
    }

    private static void setEmptyChildrenAsNull(List<ProductTreeModel> treeList) {

        for (int i = 0; i < treeList.size(); i++) {
            ProductTreeModel model = treeList.get(i);
            if (model.getChildren().size() == 0) {
                model.setChildren(null);
                model.setLeaf(true);
            } else {
                setEmptyChildrenAsNull(model.getChildren());
                model.setLeaf(false);
            }
        }
    }
}
