package com.example.demo.mapper;

import com.example.demo.domain.UserSessionLogDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserSessionLogMapper {
    int insert(UserSessionLogDTO dto);

    UserSessionLogDTO selectRecentByAccountId(UserSessionLogDTO userSessionLogDTO);

    long countByAccountIdAfter(UserSessionLogDTO userSessionLogDTO);

    int updateSessionId(UserSessionLogDTO userSessionLogDTO);

    int deleteOlderThan(UserSessionLogDTO userSessionLogDTO);
}