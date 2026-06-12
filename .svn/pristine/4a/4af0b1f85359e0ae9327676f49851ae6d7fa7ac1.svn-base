package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.mapper.ERPbackingMapper;
import com.example.demo.storage.model.ERPPreModel;
import com.example.demo.storage.model.ERPSerchModel;
import com.example.demo.storage.model.materialInModel;
import com.example.demo.storage.model.materialOutPreModel;
import com.example.demo.storage.service.ERPbackingService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class ERPbackingServiceImpl extends BaseServiceImpl<ERPbackingMapper, pickingList> implements ERPbackingService {

    @Override
    public List<ERPPreModel> getTList(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.getTList(fsearchModel);
    }

    @Override
    public int totalTList(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalTList(fsearchModel);
    }

    @Override
    public List<ERPPreModel> getPList(@Param("userId") String userId) {
        return baseMapper.getPList(userId);
    }

    @Override
    public String selectTLNO(@Param("nowno") String nowno) {
        return baseMapper.selectTLNO(nowno);
    }

    @Override
    public int instl(@Param("tl") String tl, @Param("arfiglio") String arfiglio,
                     @Param("replacename") String replacename, @Param("replaceqty") String replaceqty,
                     @Param("tlqty") String tlqty, @Param("userId") String userId,
                     @Param("nowdate") String nowdate, @Param("id") String id,
                     @Param("plid") String plid) {
        return baseMapper.instl(tl, arfiglio, replacename, replaceqty, tlqty, userId, nowdate, id, plid);
    }

    @Override
    public int count1(@Param("backingno") String backingno, @Param("id") String id) {
        return baseMapper.count1(backingno, id);
    }

    @Override
    public int uptl(@Param("tlqty") String tlqty, @Param("backingno") String backingno, @Param("id") String id) {
        return baseMapper.uptl(tlqty, backingno, id);
    }

    @Override
    public Map<String, Object> xml1(@Param("backingno") String backingno) {
        return baseMapper.xml1(backingno);
    }

    @Override
    public int getxml1(@Param("backingno") String backingno) {
        return baseMapper.getxml1(backingno);
    }

    @Override
    public List<Map<String, Object>> xml2(@Param("backingno") String backingno) {
        return baseMapper.xml2(backingno);
    }

    @Override
    public int upsuccess1(@Param("backingno") String backingno) {
        return baseMapper.upsuccess1(backingno);
    }

    @Override
    public int upsuccess2(@Param("backingno") String backingno) {
        return baseMapper.upsuccess2(backingno);
    }

    @Override
    public int deltl(@Param("id") String id, @Param("blid") String blid) {
        return baseMapper.deltl(id, blid);
    }

    @Override
    public List<ERPPreModel> selectbackinglist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.selectbackinglist(fsearchModel);
    }

    @Override
    public int totalbackinglist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalbackinglist(fsearchModel);
    }

    @Override
    public List<ERPPreModel> changelist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.changelist(fsearchModel);
    }

    @Override
    public int totalchangelist(@Param("fsearchModel") ERPSerchModel fsearchModel) {
        return baseMapper.totalchangelist(fsearchModel);
    }

    @Override
    public List<Map<String, Object>> selectFSUsern() {
        return baseMapper.selectFSUsern();
    }

    @Override
    public int countr(@Param("backingNo") String backingNo) {
        return baseMapper.countr(backingNo);
    }

    @Override
    public int upresult(@Param("bStatus") String bStatus, @Param("backingNo") String backingNo) {
        return baseMapper.upresult(bStatus, backingNo);
    }

    @Override
    public int upresult2(@Param("backingNo") String backingNo) {
        return baseMapper.upresult2(backingNo);
    }

    @Override
    public int upresult3(@Param("backingNo") String backingNo) {
        return baseMapper.upresult3(backingNo);
    }


}