package com.back.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class SiteUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // Primary Key

    @Column(unique = true)
    private String username; // 로그인에 사용하는 아이디

    private String nickname; // 게시글 목록에 표시되는 이름

    private String password; // BCrypt로 암호화된 비밀번호
}
