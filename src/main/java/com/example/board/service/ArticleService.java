package com.example.board.service;

import com.example.board.entity.Article;
import com.example.board.entity.SiteUser;
import com.example.board.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;

    // 전체 조회
    @Transactional(readOnly = true)
    public List<Article> findAll() {
        return articleRepository.findAllByOrderByCreatedAtDesc();
    }

    // 단건 조회
    @Transactional(readOnly = true)
    public Article findById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. id=" + id));
    }

    // 저장
    @Transactional
    public Article save(String title, String content, SiteUser author) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setAuthor(author);
        return articleRepository.save(article);
    }

    // 수정
    @Transactional
    public Article update(Long id, String title, String content) {
        Article article = findById(id);
        article.setTitle(title);
        article.setContent(content);
        return articleRepository.save(article);
    }

    // 삭제
    @Transactional
    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    // 검색
    @Transactional(readOnly = true)
    public List<Article> search(String keyword) {
        return articleRepository.findAllByKeyword(keyword);
    }
}