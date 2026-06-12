package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.NowStorage;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface NowStorageMapper extends BaseMapper<NowStorage> {
    IPage<NowStorageModel> queryNowStorageList(Page<NowStorageModel> page, @Param("search") String search);

    int totalNowStorage(Map<String, Object> map);

    List<NowStorageDetailModel> findNowStorageDetailListByInventoryId(Map<String, Object> map);

    int updateNo(@Param("amount_of_stock")Integer amountOfStock,@Param("instorage_detail_id") String instorageDetailId);

    int selectStock(String instorageDetailId);
}
