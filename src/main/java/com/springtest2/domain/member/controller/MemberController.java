package com.springtest2.domain.member.controller;

import com.springtest2.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@RequiredArgsConstructor
@Controller
public class MemberController  {
    private final MemberService memberService;
}
