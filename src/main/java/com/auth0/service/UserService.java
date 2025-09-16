package com.auth0.service;

import com.auth0.dto.UserDto;

import java.util.Optional;

//로그인 정보 확인(DB)
public interface UserService {
    Optional<UserDto> login(UserDto userDto);
}
