package com.example.demo.interceptor;

import com.example.demo.domain.UserSessionLogDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import com.example.demo.mapper.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ModelAndViewDefiningException;

import java.util.Objects;

@Slf4j
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private UserSessionLogMapper mapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        String currentSessionId = request.getRequestedSessionId();//HttpSessionListner로 세션 조작할 때 사용하려고 했음. 하지만 이중화에서는 그렇게 할 수 없음.

        HttpSession session = request.getSession(false);//없으면 null

        //여기도 뭔가 session!=null을 해줘야 할듯하네
        String loginId = session!= null ?(String) session.getAttribute("loginId") : null;//세션 조회
        
        log.debug("preHandle :: requestURI={}, session={}",requestURI, session);

        //순서1.
        //session != null (currentSessionId으로 하려다가 null이 뜨기도 하더라?)
        if(session != null && loginId != null){
            String getSessionId = session.getId();
            UserSessionLogDTO resultDto = mapper.selectRecentByAccountId(new UserSessionLogDTO(loginId));//값은 변경해도 됨.
            //순서2
            if(resultDto!=null &&  !Objects.equals(session.getId(), resultDto.getSessionId())) {
                //로그인을 a 브라우저에서 한 경우이지만, b 브라우저에서도 로그인을 했을경우 한쪽 로그인은 해제하기
                //브라우저가 다르거나, 시크릿창
                log.debug("preHandle :: 중복 로그인 loginId={}, getSessionId={}, dbSessionId={}", loginId, getSessionId, resultDto.getSessionId());

                session.invalidate();//세션 무효화

                response.sendRedirect("/api/sessions/main");//메인화면으로 이동
            }else{
                 log.debug("preHandle :: (로그인 O)화면 이동 : accountId={}, getSessionId={}", loginId, getSessionId);
            }
        }else{

                log.debug("preHandle :: (로그인 X)화면 이동 ");
//

        }
        return true; // 진행 허용
    }
}
