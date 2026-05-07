package com.back.user;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateForm {

    @NotEmpty(message = "아이디를 입력해주세요.")
    @Size(min = 3, max = 25, message = "아이디는 3~25자로 입력해주세요.")
    private String username;

    @NotEmpty(message = "닉네임을 입력해주세요.")
    private String nickname;

    @NotEmpty(message = "비밀번호를 입력해주세요.")
    @Size(min = 8, message = "비밀번호는 8자 이상이어야 합니다.")
    private String password1;  // 비밀번호 입력

    @NotEmpty(message = "비밀번호 확인을 입력해주세요.")
    private String password2;  // 비밀번호 확인 (password1과 같은지 Controller에서 비교)
}