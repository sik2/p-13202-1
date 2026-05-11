package com.spring_mission_v2.article.repository;

import com.spring_mission_v2.article.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByContentContainingOrAuthorContaining(String contentKeyword, String authorKeyword);
}
