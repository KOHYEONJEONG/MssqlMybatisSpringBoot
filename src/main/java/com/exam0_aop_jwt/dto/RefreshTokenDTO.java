package com.exam0_aop_jwt.dto;

public class RefreshTokenDTO {

    private String userId;
    private String token;   // 난수 문자열(서명된 JWT여도 되고, UUID여도 됨)
    private long expiresAt; // 만료
}
