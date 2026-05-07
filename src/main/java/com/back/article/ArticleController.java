package com.back.article;


import com.back.user.SiteUser;
import com.back.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RequestMapping("/article")
@RequiredArgsConstructor
@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final UserService userService;
    // 현재 로그인한 사용자 정보 조회를 위해 UserService 추가

    // GET /article/list — 게시글 목록 (검색 포함)
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(value = "keyword", defaultValue = "") String keyword) {
        // @RequestParam(defaultValue=""): keyword 파라미터가 없으면 빈 문자열로 처리
        // /article/list           → keyword = "" → 전체 목록
        // /article/list?keyword=스프링 → keyword = "스프링" → 검색 결과

        List<Article> articleList = articleService.getList(keyword);
        model.addAttribute("articleList", articleList);
        model.addAttribute("keyword", keyword);
        // keyword를 model에 담아 HTML 검색 input에 현재 검색어를 유지
        return "article_list";
    }

    // GET /article/detail/{id} — 게시글 상세
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable Integer id) {
        Article article = articleService.getArticle(id);
        model.addAttribute("article", article);
        return "article_detail";
    }

    // GET /article/create — 게시글 등록 폼
    @GetMapping("/create")
    public String create(ArticleForm articleForm, Principal principal) {
        // Principal: 현재 로그인한 사용자 정보. 로그인 안 하면 null
        if (principal == null) {
            return "redirect:/user/login";  // 로그인 페이지로 이동
        }
        return "article_create";
    }

    // POST /article/create — 게시글 등록 처리
    @PostMapping("/create")
    public String create(@Valid ArticleForm articleForm,
                         BindingResult bindingResult,
                         Principal principal) {

        if (principal == null) {
            return "redirect:/user/login";
        }

        if (bindingResult.hasErrors()) {
            return "article_create";  // 검증 실패 시 폼으로 돌아감
        }

        // 현재 로그인 사용자를 작성자로 설정
        SiteUser author = userService.getUser(principal.getName());
        // principal.getName() → 로그인한 사용자의 username 반환

        articleService.create(articleForm.getTitle(), articleForm.getContent(), author);
        return "redirect:/article/list";
    }

    // GET /article/modify/{id} — 게시글 수정 폼
    @GetMapping("/modify/{id}")
    public String modify(ArticleForm articleForm,
                         @PathVariable Integer id,
                         Principal principal,
                         Model model) {

        if (principal == null) {
            return "redirect:/user/login";
        }

        Article article = articleService.getArticle(id);

        // 작성자 본인 확인
        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
            // ResponseStatusException: HTTP 400 오류를 던짐 → 오류 페이지 표시
        }

        // 폼에 기존 데이터를 채워서 보여줌
        articleForm.setTitle(article.getTitle());
        articleForm.setContent(article.getContent());
        model.addAttribute("article", article);  // 수정 폼 th:action에 id가 필요
        return "article_modify";
    }

    // POST /article/modify/{id} — 게시글 수정 처리
    @PostMapping("/modify/{id}")
    public String modify(@Valid ArticleForm articleForm,
                         BindingResult bindingResult,
                         @PathVariable Integer id,
                         Principal principal) {

        if (principal == null) {
            return "redirect:/user/login";
        }

        if (bindingResult.hasErrors()) {
            return "article_modify";
        }

        Article article = articleService.getArticle(id);

        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }

        articleService.modify(article, articleForm.getTitle(), articleForm.getContent());
        return "redirect:/article/detail/%d".formatted(id);
        // 수정 완료 후 해당 게시글 상세 페이지로 이동
    }

    // POST /article/delete/{id} — 게시글 삭제 처리
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, Principal principal) {

        if (principal == null) {
            return "redirect:/user/login";
        }

        Article article = articleService.getArticle(id);

        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제 권한이 없습니다.");
        }

        articleService.delete(article);
        return "redirect:/article/list";  // 삭제 후 목록으로 이동
    }
}