package com.example.board.controller;

import com.example.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    // 로그인 폼
    @GetMapping("/login")
    public String login() {
        return "user/login";
    }

    // 회원가입 폼
    @GetMapping("/signup")
    public String signupForm() {
        return "user/signup";
    }

    // 회원가입 처리
    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String nickname,
                         @RequestParam String password,
                         @RequestParam String passwordConfirm,
                         Model model) {

        // 비밀번호 확인 검증
        if (!password.equals(passwordConfirm)) {
            model.addAttribute("error", "비밀번호가 일치하지 않습니다.");
            return "user/signup";
        }

        // 중복 아이디 검증
        try {
            userService.create(username, nickname, password);
        } catch (Exception e) {
            model.addAttribute("error", "이미 사용중인 아이디입니다.");
            return "user/signup";
        }

        return "redirect:/user/login";
    }
}