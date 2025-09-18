package com.auth0.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Delegate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;//로그인에 사용되는 객체에 대해서 관리하는 클래스이다.(시큐리티 의존성 주입해야 사용가능)

import java.util.Collection;
@Slf4j
@Getter
@AllArgsConstructor
public class UserDetailsDto implements UserDetails {
    
    //UserDetails : 스프링에서 제공, 로그인에 사용되는 객체에 대해서 관리하는 클래스

    @Delegate
    private UserDto userDto;
    private Collection<? extends GrantedAuthority> authorities; //GrantedAuthority 권한을 표현하는 객체

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return userDto.getUserPw();
    }

    @Override
    public String getUsername() {
        return userDto.getUserNm();
    }

    @Override
    public boolean isAccountNonExpired() {
        return false;
    }

    @Override
    public boolean isAccountNonLocked() {
        return false;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return false;
    }

    @Override
    public boolean isEnabled() {
        return false;
    }
}
