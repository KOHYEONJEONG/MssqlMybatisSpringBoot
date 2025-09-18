package com.example.demo.mapper;

import com.example.demo.domain.MemberMasterDTO;
import com.example.demo.domain.TbUserInfoDTO;
import com.example.demo.domain.UserSessionLogDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;

@Mapper
public interface TbUserInfoMapper {

    TbUserInfoDTO select(TbUserInfoDTO tbUserInfoDTO);
    ArrayList<TbUserInfoDTO> selectJoin(TbUserInfoDTO tbUserInfoDTO);

}