package com.back.article;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public void save(Article article) {
        articleRepository.save(article);
    }

    public void modify(Article article, String title, String content) {
        article.setTitle(title);
        article.setContent(content);
        articleRepository.save(article);
    }

    public void delete(int id) {
        articleRepository.deleteById(id);
    }

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public List<Article> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        return articleRepository.search(keyword.trim());
    }

    public Article findById(int id) {
        Optional<Article> article = articleRepository.findById(id);
        if (article.isPresent()) {
            return article.get();
        } else {
            throw new RuntimeException("Article not found by id : " + id);
        }
    }
}
