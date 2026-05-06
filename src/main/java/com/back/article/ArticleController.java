package com.back.article;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/article")
// 이 컨트롤러의 모든 URL 앞에 "/article"이 자동으로 붙음
// 예: @GetMapping("/list") → 실제 URL은 /article/list

@RequiredArgsConstructor
@Controller
public class ArticleController {

    private final ArticleService articleService;

    // GET /article/list — 게시글 목록 화면
    @GetMapping("/list")
    public String list(Model model) {
        List<Article> articleList = articleService.getList();
        model.addAttribute("articleList", articleList);
        // "articleList"라는 이름으로 HTML에 전달
        // HTML에서 ${articleList}로 접근 가능
        return "article_list";
        // templates/article_list.html 파일을 렌더링
    }

    // GET /article/detail/{id} — 게시글 상세 화면
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable Integer id) {
        // @PathVariable: URL의 {id} 부분 값을 파라미터로 받음
        // 예) /article/detail/3 → id = 3
        Article article = articleService.getArticle(id);
        model.addAttribute("article", article);
        return "article_detail";
    }

    // GET /article/create — 게시글 등록 폼 화면
    @GetMapping("/create")
    public String create(ArticleForm articleForm) {
        // ArticleForm을 파라미터로 받아야 Thymeleaf th:object 바인딩이 가능
        return "article_create";
    }

    // POST /article/create — 게시글 등록 처리
    @PostMapping("/create")
    public String createArticle(@Valid ArticleForm articleForm,
                                BindingResult bindingResult) {
        // @Valid: ArticleForm의 @NotEmpty 등 검증 어노테이션을 실행
        // BindingResult: 검증 결과를 담는 객체 (@Valid 바로 뒤에 위치해야 함)
        if (bindingResult.hasErrors()) {
            return "article_create";
            // 검증 실패 → 폼으로 돌아옴 (200 OK)
        }
        articleService.create(articleForm.getTitle(), articleForm.getContent());
        return "redirect:/article/list";
        // 저장 완료 후 목록 페이지로 리다이렉트 (PRG 패턴: 새로고침 시 중복 저장 방지)
    }
}