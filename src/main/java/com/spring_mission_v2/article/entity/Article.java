package com.spring_mission_v2.article.entity;

import com.spring_mission_v2.global.baseEntity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

    public Article(String content, String author) {
        this.content = content;
        this.author = author;
    }

    public void modify(String content, String author) {
        this.content = content;
        this.author = author;

    }

}
