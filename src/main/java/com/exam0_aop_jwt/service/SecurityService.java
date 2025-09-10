package com.exam0_aop_jwt.service;

public interface SecurityService {

    String createToken(String subject, long ttlMillis);
    String getSubject(String token);
}
