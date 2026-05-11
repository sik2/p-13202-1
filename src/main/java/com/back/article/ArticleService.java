package com.back.article;

import com.back.user.SiteUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    // 전체 목록 조회 (검색어 없을 때)
    public List<Article> getList() {
        return articleRepository.findAll();
    }

    // 단건 조회
    public Article getArticle(Integer id) {
        Optional<Article> oa = articleRepository.findById(id);
        if (oa.isPresent()) {
            return oa.get();
        } else {
            throw new RuntimeException("게시글을 찾을 수 없습니다: " + id);
        }
    }

    // author 파라미터 추가 (1차의 create 메서드를 이것으로 교체)
    public void create(String title, String content, SiteUser author) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setCreatedDate(LocalDateTime.now());
        article.setAuthor(author);  // 작성자 설정
        articleRepository.save(article);
    }

    // 게시글 수정
    public void modify(Article article, String title, String content) {
        article.setTitle(title);
        article.setContent(content);
        // createdDate는 수정하지 않음 (원본 작성일 유지)
        articleRepository.save(article);
        // article.id가 있으므로 UPDATE 실행
    }

    // 게시글 삭제
    public void delete(Article article) {
        articleRepository.delete(article);
        // SQL: DELETE FROM article WHERE id = ?
    }

    // 검색 (키워드가 있으면 검색, 없으면 전체 목록)
    public List<Article> getList(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return articleRepository.findAll();  // 검색어 없음 → 전체
        }
        return articleRepository.findAllByKeyword(keyword);  // 검색어 있음 → 검색 결과
    }
}