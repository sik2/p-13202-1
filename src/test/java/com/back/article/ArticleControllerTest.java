package com.back.article;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

// ※ 1차 테스트: Spring Security 미적용 상태
// Security 관련 테스트(@WithMockUser, csrf 등)는 2차 테스트에서 진행합니다.
@SpringBootTest
@AutoConfigureMockMvc
// MockMvc를 자동으로 설정 → 실제 HTTP 요청처럼 Controller를 테스트할 수 있게 함
@ActiveProfiles("test")
@Transactional
class ArticleControllerTest {

    @Autowired
    MockMvc mockMvc;
    // MockMvc: 실제 서버 없이 HTTP 요청을 시뮬레이션하는 도구

    @Test
    @DisplayName("게시글 목록 페이지에 접속하면 200 OK와 article_list 뷰가 반환된다")
    void getArticleList_returns200AndListView() throws Exception {
        // 메서드명은 영어로 (Non-ASCII 경고 방지), 설명은 @DisplayName에 한글로 작성
        mockMvc.perform(get("/article/list"))
                .andExpect(status().isOk())
                // 응답 상태 코드가 200인지 확인
                .andExpect(view().name("article_list"));
        // 반환된 뷰 이름이 "article_list"인지 확인
    }

    @Test
    @DisplayName("존재하지 않는 게시글 id로 접근하면 예외가 발생한다")
    void getArticleDetail_notFound_throwsException() {
        // Spring Boot 4.x: MockMvc가 컨트롤러 예외를 500으로 반환하지 않고 직접 rethrow함
        // 따라서 assertThrows로 예외 발생 여부를 검증
        assertThrows(Exception.class, () ->
                mockMvc.perform(get("/article/detail/9999"))
        );
    }

    @Test
    @DisplayName("등록 폼에 접근하면 article_create 뷰가 반환된다")
    void getCreateForm_returnsCreateView() throws Exception {
        mockMvc.perform(get("/article/create"))
                .andExpect(status().isOk())
                .andExpect(view().name("article_create"));
    }

    @Test
    @DisplayName("게시글을 등록하면 목록 페이지로 리다이렉트된다")
    void postCreateArticle_redirectsToList() throws Exception {
        mockMvc.perform(post("/article/create")
                        .param("title", "test title")
                        .param("content", "test content"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/article/list"));
    }

    @Test
    @DisplayName("제목 없이 등록하면 검증 실패로 등록 폼으로 돌아온다")
    void postCreateArticle_emptyTitle_returnsCreateView() throws Exception {
        mockMvc.perform(post("/article/create")
                        .param("title", "")   // 빈 제목 → @NotEmpty 검증 실패
                        .param("content", "test content"))
                .andExpect(status().isOk())
                .andExpect(view().name("article_create"));
        // 검증 실패 → 폼으로 돌아옴 (200 OK + article_create 뷰)
    }
}