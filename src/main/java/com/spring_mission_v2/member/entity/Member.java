package com.spring_mission_v2.member.entity;

import com.spring_mission_v2.global.baseEntity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Member extends BaseEntity {

    @Column(nullable=false)
    private String username;

    @Column(nullable=false)
    private String password;

    private String nickname;

    private String role;

    public Member(String username, String password, String nickname, String role) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.role = role;
    }

}
