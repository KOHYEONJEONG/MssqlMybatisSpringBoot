package com.example.demo.service;

import com.example.demo.domain.UserSessionLogDTO;
import com.example.demo.mapper.*;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SessionService {

    @Autowired
    private UserSessionLogMapper mapper;

    public UserSessionLogDTO select(UserSessionLogDTO userSessionLogDTO) {
        UserSessionLogDTO dto = new UserSessionLogDTO();
        dto.setAccountId(userSessionLogDTO.getAccountId());
        return mapper.selectRecentByAccountId(dto);
    }

    @Transactional
    public long write(String accountId, String sessionId, int minutes) {
        UserSessionLogDTO dto = new UserSessionLogDTO();
        dto.setAccountId(accountId);
        dto.setSessionId(sessionId);

        mapper.insert(dto);
        return mapper.countByAccountIdAfter(dto);
    }

    @Transactional
    public long update(String accountId, String sessionId, int i) {
        UserSessionLogDTO dto = new UserSessionLogDTO();
        dto.setAccountId(accountId);
        dto.setSessionId(sessionId);//변경할 session
        return mapper.updateSessionId(dto);
    }
}
