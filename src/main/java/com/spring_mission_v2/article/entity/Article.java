package com.spring_mission_v2.article.entity;

import com.spring_mission_v2.global.baseEntity.BaseEntity;
import com.spring_mission_v2.member.entity.Member;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Article extends BaseEntity {

    @Column
    private String content;

    @Column
    private String author;

    @ManyToOne
    private Member member;

    public Article(String content, String author, Member member) {
        this.content = content;
        this.author = author;
        this.member = member;
    }

    public void modify(String content, String author) {
        this.content = content;
        this.author = author;
    }

}
