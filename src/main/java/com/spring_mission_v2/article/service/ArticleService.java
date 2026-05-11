package com.spring_mission_v2.article.service;

import com.spring_mission_v2.article.entity.Article;
import com.spring_mission_v2.article.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;


    public void create(String content, String author) {
        Article article = new Article(content, author);
        articleRepository.save(article);
    }

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article findById(long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 명언을 찾을 수 없습니다."));
    }

    public void update(Article article, String content, String author) {
        article.modify(content, author);
        articleRepository.save(article);
    }

    public void delete(Article article) {
        articleRepository.delete(article);
    }

    public long count() {
        return articleRepository.count();
    }
}
