package com.back.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    // GET /user/register — 회원가입 폼 화면
    @GetMapping("/register")
    public String register(UserCreateForm userCreateForm) {
        // UserCreateForm을 파라미터로 선언하면 Thymeleaf th:object와 자동 바인딩됨
        return "user_register";
    }

    // POST /user/register — 회원가입 처리
    @PostMapping("/register")
    public String register(@Valid UserCreateForm userCreateForm,
                           BindingResult bindingResult) {
        // @Valid: UserCreateForm의 @NotEmpty, @Size 등 검증 실행
        // BindingResult: 검증 결과 (에러 목록)를 담고 있음

        // 1단계: 입력값 검증 실패 시 폼으로 돌아감
        if (bindingResult.hasErrors()) {
            return "user_register";
        }

        // 2단계: 비밀번호 확인 체크
        if (!userCreateForm.getPassword1().equals(userCreateForm.getPassword2())) {
            bindingResult.rejectValue("password2", "passwordInCorrect",
                    "비밀번호가 일치하지 않습니다.");
            // rejectValue(필드명, 에러코드, 에러메시지)
            // → BindingResult에 수동으로 에러 추가 → HTML에서 에러 메시지 표시
            return "user_register";
        }

        // 3단계: 중복 username 처리
        try {
            userService.create(
                    userCreateForm.getUsername(),
                    userCreateForm.getNickname(),
                    userCreateForm.getPassword1()
            );
        } catch (DataIntegrityViolationException e) {
            // DataIntegrityViolationException: DB UNIQUE 제약 위반 시 발생
            // username이 이미 존재할 때 발생
            bindingResult.reject("signupFailed", "이미 존재하는 아이디입니다.");
            // reject(): 특정 필드가 아닌 폼 전체에 에러 추가
            return "user_register";
        }

        return "redirect:/user/login";
        // 회원가입 성공 후 로그인 페이지로 이동
    }

    // GET /user/login — 로그인 폼 화면
    @GetMapping("/login")
    public String login() {
        return "user_login";
        // 실제 로그인 처리(POST /user/login)는 Spring Security가 자동 처리
        // Controller에 POST 메서드를 만들 필요 없음!
    }
}
