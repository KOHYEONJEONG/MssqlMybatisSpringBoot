package com.auth0.dto;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

//비즈니스 로직 중 '로그인'에 사용되는 DTO
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserDto {

    private int userSq;

    private String userId;

    private String userPw;

    private String userNm;

    private String userSt;


    @Builder //파라미터가 4개이상일때 사용하면 펴남
    UserDto(int userSq, String userId, String userPw, String userNm, String userSt) {
        this.userSq = userSq;
        this.userId = userId;
        this.userPw = userPw;
        this.userNm = userNm;
        this.userSt = userSt;

        //사용법
//        UserDto user = UserDto.builder()
//                .userSq(1)
//                .userId("msun")
//                .userPw("1234")
//                .userNm("머순")
//                .userSt("ACTIVE")
//                .build();
    }
}
