package com.auth0.service.impl;

import com.auth0.dto.UserDetailsDto;
import com.auth0.dto.UserDto;
import com.auth0.service.UserService;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Collections;

//UserDetailsService : 스프링에서 제공, Spring Security 서비스를 사용하기 위해 구현된 인터페이스, 실제 구현체를 생성하고 사용해야 함.
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserService userService;

    public UserDetailsServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        UserDto userDto = UserDto
                .builder()
                .userId(userId)
                .build();

        //사용자 정보가 존재하지 않는 경우
        if (!StringUtils.hasText(userId)) { // null, "", "   " 전부 false → 즉 값 없음

            return  userService.login(userDto)
                    .map(user -> new UserDetailsDto(user, Collections.singleton(new SimpleGrantedAuthority(user.getUserId()))))
                    .orElseThrow(() -> new AuthenticationServiceException(userId));
        }else {
            //비밀번호 맞지 않는다면

            return userService.login(userDto)
                    .map(user -> new UserDetailsDto(user, Collections.singleton(new SimpleGrantedAuthority(user.getUserId()))))
                    .orElseThrow(() -> new BadCredentialsException(userId));
        }
    }
}
