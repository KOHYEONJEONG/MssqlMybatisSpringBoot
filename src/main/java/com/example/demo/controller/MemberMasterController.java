package com.example.demo.controller;

import com.example.demo.domain.MemberMasterDTO;
import com.example.demo.domain.TbUserInfoDTO;
import com.example.demo.mapper.MemberMasterMapper;
import com.example.demo.mapper.TbUserInfoMapper;
import com.example.demo.mapper.UserSessionLogMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/member")
public class MemberMasterController {

    @Autowired
    private MemberMasterMapper mapper;

    @Autowired
    private TbUserInfoMapper tbUserInfoMapper;
    @GetMapping("/main")
    public ResponseEntity<String> home(HttpServletRequest request) {
        //한번만..
        //메인화면
        return ResponseEntity.ok( "main");
    }

    @GetMapping("/select")
    public ResponseEntity<MemberMasterDTO> select(MemberMasterDTO memberMasterDTO) {

        TbUserInfoDTO tbUserInfoDTO = new TbUserInfoDTO();
        tbUserInfoDTO.setUser_id(memberMasterDTO.getId());
        tbUserInfoMapper.selectJoin(tbUserInfoDTO);
        return ResponseEntity.ok( mapper.select(memberMasterDTO));
    }
}
