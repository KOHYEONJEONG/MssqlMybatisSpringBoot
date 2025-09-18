package com.auth0.service.impl;

import com.auth0.dto.UserDto;
import com.auth0.mapper.UserMapper;
import com.auth0.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final SqlSession sqlSession;

    public UserServiceImpl(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @Override
    public Optional<UserDto> login(UserDto userDto) {
        UserMapper userMapper =  sqlSession.getMapper(UserMapper.class);
        return userMapper.login(userDto);
    }
}
