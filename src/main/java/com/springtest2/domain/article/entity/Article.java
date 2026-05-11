package com.springtest2.domain.article.entity;

import com.springtest2.global.jpa.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Article extends BaseEntity{
    @Column(nullable = false, length = 50)
    private String title;
    @Column(nullable = false)
    private String content;
}
