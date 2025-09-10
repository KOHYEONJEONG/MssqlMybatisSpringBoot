package com.exam0_aop_jwt.mapper;

import org.example.springsecurity.exam0_aop_jwt.dto.RefreshTokenDTO;

public interface RefreshTokenMapper {
    void insertOrReplace(RefreshTokenDTO rt);        // 단일 세션 정책이면 user_id로 upsert
    RefreshTokenDTO findByToken(String token);       // /auth/refresh 때 역조회
    void deleteByUserId(String userId);          // 로그아웃/재로그인 시 무효화
}
