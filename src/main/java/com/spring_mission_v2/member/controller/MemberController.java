package com.spring_mission_v2.member.controller;

import com.spring_mission_v2.member.DTO.RegisterDTO;
import com.spring_mission_v2.member.entity.Member;
import com.spring_mission_v2.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {

    private final MemberService memberService;

    //로그인 페이지 요청 (로그인 처리 Post 요청을 security가 가로채서 해결!)
    @GetMapping("/login")
    public String loginForm() {
        return "/member/member_login";
    }



    //회원가입 페이지 요청
    @GetMapping("/join")
    public String joinForm(@ModelAttribute("dto") RegisterDTO dto) {
        return "/member/member_join";
    }


    //회원가입 처리
    @PostMapping("/create")
    public String join(@Valid @ModelAttribute("dto") RegisterDTO dto, BindingResult bindingResult, Model model) {

        if(bindingResult.hasErrors()) {
            return "/member/member_join";
        }

        if(!dto.getPassword().equals(dto.getPassword_confirm())) {
            bindingResult.rejectValue("password_confirm", "passwordMissMatch", "비밀번호가 일치하지 않습니다.");
            return "/member/member_join";
        }

        Optional<Member> member = memberService.findByUsername(dto.getUsername());

        try {
            memberService.register(dto.getUsername(), dto.getPassword(), dto.getNickname());
        } catch(DataIntegrityViolationException e) {
            e.printStackTrace();
            bindingResult.rejectValue("username", "checkedMemberByUsername", "이미 존재하는 아이디입니다.");
            return "/member/member_join";
        } catch(RuntimeException e) {
            e.printStackTrace();
            bindingResult.reject("rejectError", e.getMessage());
            return "/member/member_join";
        }

        return "redirect:/member/login";
    }

}
