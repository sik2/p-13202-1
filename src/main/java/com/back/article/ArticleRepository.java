package com.back.article;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    // JpaRepository<엔티티 타입, PK 타입>
    // Article의 PK인 id가 Integer 타입이므로 Integer 지정

    // 1차에서는 추가 메서드 없이 JpaRepository 기본 메서드만 사용:
    // findAll()    → 전체 조회  → SELECT * FROM article
    // findById(id) → 단건 조회  → SELECT * FROM article WHERE id = ?
    // save(article)→ 저장       → INSERT / UPDATE
}
