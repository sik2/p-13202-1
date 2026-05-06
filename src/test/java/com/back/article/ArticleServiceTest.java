package com.back.article;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
// 스프링 전체를 띄워서 테스트 → Service, Repository, DB 연동까지 모두 실제와 동일하게 테스트
@ActiveProfiles("test")
// application-test.yaml 사용 → H2 인메모리 DB로 테스트 (MySQL 불필요)
@Transactional
// 각 @Test 메서드가 끝나면 DB를 테스트 전 상태로 자동 롤백
// → 테스트 순서에 상관없이 항상 깨끗한 DB 상태로 시작
class ArticleServiceTest {

    @Autowired
    ArticleService articleService;

    @Autowired
    ArticleRepository articleRepository;

    @Test
    @DisplayName("게시글을 저장하면 DB에 저장된다")
    void createArticle_savedSuccessfully() {
        // 메서드명은 영어로 (Non-ASCII 경고 방지), 설명은 @DisplayName에 한글로 작성
        // given
        String title = "test title";
        String content = "test content";

        // when
        articleService.create(title, content);

        // then
        List<Article> list = articleRepository.findAll();
        assertThat(list).hasSize(1);
        // hasSize(1): 전체 게시글이 1개인지 확인

        assertThat(list.get(0).getTitle()).isEqualTo(title);
        // isEqualTo: 저장된 제목이 입력한 제목과 같은지 확인

        assertThat(list.get(0).getContent()).isEqualTo(content);
        assertThat(list.get(0).getCreatedDate()).isNotNull();
        // isNotNull: 작성일시가 null이 아닌지 확인 (자동 저장 확인)
    }

    @Test
    @DisplayName("게시글 여러 개를 저장하면 전체 목록에 모두 나온다")
    void getList_returnsAllArticles() {
        // given
        articleService.create("title 1", "content 1");
        articleService.create("title 2", "content 2");
        articleService.create("title 3", "content 3");

        // when
        List<Article> list = articleService.getList();

        // then
        assertThat(list).hasSize(3);
        // @Transactional 덕분에 이전 테스트 데이터가 없어서 정확히 3개
    }

    @Test
    @DisplayName("저장된 게시글을 id로 조회할 수 있다")
    void getArticle_byId_returnsArticle() {
        // given
        articleService.create("find me", "find content");
        Article saved = articleRepository.findAll().get(0);
        // 저장 후 DB에서 실제 id를 꺼냄 (AUTO_INCREMENT이므로 직접 알 수 없음)

        // when
        Article found = articleService.getArticle(saved.getId());

        // then
        assertThat(found.getTitle()).isEqualTo("find me");
        assertThat(found.getContent()).isEqualTo("find content");
    }

    @Test
    @DisplayName("존재하지 않는 id로 조회하면 예외가 발생한다")
    void getArticle_notFound_throwsException() {
        // given: 아무 게시글도 없는 상태 (H2 인메모리 DB는 항상 빈 상태로 시작)

        // when & then: id=9999로 조회하면 RuntimeException이 발생하는지 확인
        assertThatThrownBy(() -> articleService.getArticle(9999))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("9999");
        // hasMessageContaining: 예외 메시지에 "9999"가 포함되는지 확인
    }
}
