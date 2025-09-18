package com.example.demo.mapper;

import com.example.demo.domain.MemberMasterDTO;
import com.example.demo.domain.UserSessionLogDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberMasterMapper {

    MemberMasterDTO select(MemberMasterDTO userSessionLogDTO);

    int insert(MemberMasterDTO dto);

    int update(UserSessionLogDTO userSessionLogDTO);

    int delete(UserSessionLogDTO userSessionLogDTO);
}