package com.spring_mission_v2.member.entity;

import com.spring_mission_v2.article.entity.Article;
import com.spring_mission_v2.global.baseEntity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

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

    @OneToMany(mappedBy="member")
    private List<Article> articles = new ArrayList<>();

    public Member(String username, String password, String nickname, String role) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.role = role;
    }

}
