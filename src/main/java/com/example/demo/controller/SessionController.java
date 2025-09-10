package com.example.demo.controller;

import com.example.demo.domain.UserSessionLogDTO;
import com.example.demo.service.SessionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Slf4j
@RestController
@RequestMapping("/api/sessions")
public class SessionController {
    private final SessionService service;

    public SessionController(SessionService service) {
        this.service = service;
    }

    /**
     * 순서1. a브라우저에서 login
     *      http://localhost:8081/api/sessions?accountId=kohj00
     *
     * 순서2. b브라우저에서 login (accountId의 세션은 update한다)
     *      http://localhost:8081/api/sessions?accountId=kohj00
     *
     * 순서3. a브라우저는 중복로그인을 감지한 후 세션 무효화 후 main으로 이동(원하는 곳으로 이동하면 됨)
     *      http://localhost:8081/api/sessions/main 
     */

    @GetMapping
    public String create(@RequestParam String accountId, HttpServletRequest request) {

        HttpSession session = request.getSession(true); // true → 없으면 새로 생성
        String sessionId = session.getId();
        UserSessionLogDTO resultDto = service.select(new UserSessionLogDTO(accountId));//값은 변경해도 됨.

        if(resultDto != null){
            service.update(accountId, sessionId, 60);//로그인이 될경우 update
        }else{
            service.write(accountId, sessionId, 60);//로그인이 될경우 insert
        }

        session.setAttribute("loginId", accountId);     // 세션에 값 저장
        log.debug("SessionController :: 세션 생성 : accountId={}", accountId);
        return "login";
    }

    @GetMapping("/logout")
    public void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null){
            log.debug("세션 종료 ={}", session.getId());
            session.invalidate();      // ★ 로그아웃 시 세션 무효화

        }

        response.sendRedirect("/api/sessions/main"); // 여기서 끝
    }

    @GetMapping("/main")
    public ResponseEntity<String> home(HttpServletRequest request) {
        //한번만..
        //메인화면
        return ResponseEntity.ok( "main");
    }

    @GetMapping("/second")
    public ResponseEntity<String> second(HttpServletRequest request) {
        //메인화면
        return ResponseEntity.ok( "second");
    }

}
