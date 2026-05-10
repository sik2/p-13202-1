package com.spring_mission_v2.member.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/member")
public class MemberController {

    @GetMapping("/login")
    public String loginForm() {
        return "/member/member_login";
    }

    @GetMapping("/join")
    public String joinForm() {
        return "/member/member_join";
    }

    @PostMapping("/create")
    public String join() {

        return "redirect:/member/login";
    }

}
