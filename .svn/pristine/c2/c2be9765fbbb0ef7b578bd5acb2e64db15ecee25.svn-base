package com.example.demo.station.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.WipProblem;
import com.example.demo.station.model.MesUserInfoModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface IProblemService extends IService<WipProblem> {
    MesUserInfoModel getMesUserInfo(String staffId);

    boolean addProblem(WipProblem wipProblem);
}
