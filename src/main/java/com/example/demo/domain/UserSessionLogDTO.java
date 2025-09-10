package com.example.demo.domain;

import java.time.LocalDateTime;

public class UserSessionLogDTO {
    private Long no;
    private String accountId;
    private String sessionId;
    private LocalDateTime lastLoginDate;

    public UserSessionLogDTO(){}
    public UserSessionLogDTO(String accountId) {
        this.accountId = accountId;
    }

    public Long getNo() { return no; }
    public void setNo(Long no) { this.no = no; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public LocalDateTime getLastLoginDate() { return lastLoginDate; }
    public void setLastLoginDate(LocalDateTime lastLoginDate) { this.lastLoginDate = lastLoginDate; }
}
