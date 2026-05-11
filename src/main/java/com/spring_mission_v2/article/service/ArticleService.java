package com.spring_mission_v2.article.service;

import com.spring_mission_v2.article.entity.Article;
import com.spring_mission_v2.article.repository.ArticleRepository;
import com.spring_mission_v2.member.entity.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;


    public void create(String content, String author, Member member) {
        Article article = new Article(content, author, member);
        articleRepository.save(article);
    }

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article findById(long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 명언을 찾을 수 없습니다."));
    }

    public void update(Article article, String content, String author, Member loginUser) {

        if(!loginUser.getId().equals(article.getMember().getId())) {
            throw new AccessDeniedException("작성자만 수정 할 수 있습니다.");
        }

        article.modify(content, author);
        articleRepository.save(article);
    }

    public void delete(Article article, Member loginUser) {

        if(!loginUser.getId().equals(article.getMember().getId())) {
            throw new AccessDeniedException("작성자만 삭제할 수 있습니다.");
        }

        articleRepository.delete(article);
    }

    public long count() {
        return articleRepository.count();
    }

    public List<Article> findByKeyword(String keyword) {
        return articleRepository.findByContentContainingOrAuthorContaining(keyword, keyword);
    }
}
