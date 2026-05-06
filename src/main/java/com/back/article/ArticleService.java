package com.back.article;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
// final 필드(articleRepository)를 파라미터로 받는 생성자를 Lombok이 자동 생성
// → 스프링이 ArticleRepository Bean을 자동으로 주입해줌 (의존성 주입)
@Service
// 이 클래스를 스프링 서비스 Bean으로 등록
public class ArticleService {
    private final ArticleRepository articleRepository;

    // 전체 게시글 목록 조회
    public List<Article> getList() {
        return articleRepository.findAll();
        // SQL: SELECT * FROM article
    }

    // 특정 게시글 1개 조회
    public Article getArticle(Integer id) {
        Optional<Article> oa = articleRepository.findById(id);
        // findById()는 값이 있을 수도 없을 수도 있으므로 Optional로 반환

        if (oa.isPresent()) {
            return oa.get();
        } else {
            throw new RuntimeException("게시글을 찾을 수 없습니다: " + id);
        }
    }

    // 게시글 저장
    public void create(String title, String content) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setCreatedDate(LocalDateTime.now()); // 현재 시간 자동 저장
        articleRepository.save(article);
        // SQL: INSERT INTO article (title, content, created_date) VALUES (?, ?, ?)
    }
}
