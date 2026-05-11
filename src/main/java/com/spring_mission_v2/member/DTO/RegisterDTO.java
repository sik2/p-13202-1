package com.spring_mission_v2.member.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegisterDTO {

    @NotBlank(message="유저 ID는 필수입니다.")
    private String username;

    @NotBlank(message="비밀번호는 필수입니다.")
    private String password;

    @NotBlank(message="비밀번호 확인은 필수입니다.")
    private String password_confirm;

    @NotBlank(message="닉네임은 필수입니다.")
    private String nickname;

}
