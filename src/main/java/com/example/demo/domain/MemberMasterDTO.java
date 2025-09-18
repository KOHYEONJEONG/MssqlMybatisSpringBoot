package com.example.demo.domain;

public class MemberMasterDTO {

    public  String id = "";
    public  String Password = "";
    public  String Name = "";
    public  String Email = "";
    public  String PermissionCode = "";
    public  Boolean isDeleted ;
    public  Boolean isAcceptEmail ;
    public  String RegUser = "";
    public  String isCompany = "";
    public  String ConfirmStr = "";
    public  String RegDate = "";
    public  String LastPwdChange = "";
    public  String leaveYN = "";

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPermissionCode() {
        return PermissionCode;
    }

    public void setPermissionCode(String permissionCode) {
        PermissionCode = permissionCode;
    }

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }

    public Boolean getAcceptEmail() {
        return isAcceptEmail;
    }

    public void setAcceptEmail(Boolean acceptEmail) {
        isAcceptEmail = acceptEmail;
    }

    public String getRegUser() {
        return RegUser;
    }

    public void setRegUser(String regUser) {
        RegUser = regUser;
    }

    public String getIsCompany() {
        return isCompany;
    }

    public void setIsCompany(String isCompany) {
        this.isCompany = isCompany;
    }

    public String getConfirmStr() {
        return ConfirmStr;
    }

    public void setConfirmStr(String confirmStr) {
        ConfirmStr = confirmStr;
    }

    public String getRegDate() {
        return RegDate;
    }

    public void setRegDate(String regDate) {
        RegDate = regDate;
    }

    public String getLastPwdChange() {
        return LastPwdChange;
    }

    public void setLastPwdChange(String lastPwdChange) {
        LastPwdChange = lastPwdChange;
    }

    public String getLeaveYN() {
        return leaveYN;
    }

    public void setLeaveYN(String leaveYN) {
        this.leaveYN = leaveYN;
    }
}
