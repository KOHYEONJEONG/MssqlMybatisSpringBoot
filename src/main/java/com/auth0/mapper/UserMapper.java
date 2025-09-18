package com.auth0.mapper;

import com.auth0.dto.UserDto;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserMapper {

    Optional<UserDto> login(UserDto userDto);
}
