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

}
