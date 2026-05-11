package com.example.board.controller;

import com.example.board.entity.Article;
import com.example.board.entity.SiteUser;
import com.example.board.service.ArticleService;
import com.example.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;
    private final UserService userService;

    // 루트 → 리스트 리다이렉트
    @GetMapping("/")
    public String index() {
        return "redirect:/article/list";
    }

    // 게시글 리스트
    @GetMapping("/article/list")
    public String list(@RequestParam(value = "keyword", defaultValue = "") String keyword,
                       Model model) {
        List<Article> articles;
        if (keyword.isBlank()) {
            articles = articleService.findAll();
        } else {
            articles = articleService.search(keyword);
        }
        model.addAttribute("articles", articles);
        model.addAttribute("keyword", keyword);
        return "article/list";
    }

    // 게시글 등록 폼
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/article/create")
    public String createForm() {
        return "article/create";
    }

    // 게시글 등록 처리
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/article/create")
    public String create(@RequestParam String title,
                         @RequestParam String content,
                         Principal principal) {
        SiteUser author = userService.findByUsername(principal.getName());
        articleService.save(title, content, author);
        return "redirect:/article/list";
    }

    // 게시글 상세
    @GetMapping("/article/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Article article = articleService.findById(id);
        model.addAttribute("article", article);
        return "article/detail";
    }

    // 게시글 수정 폼
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/article/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, Principal principal) {
        Article article = articleService.findById(id);
        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            return "redirect:/article/detail/" + id;
        }
        model.addAttribute("article", article);
        return "article/edit";
    }

    // 게시글 수정 처리
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/article/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String title,
                       @RequestParam String content,
                       Principal principal) {
        Article article = articleService.findById(id);
        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            return "redirect:/article/detail/" + id;
        }
        articleService.update(id, title, content);
        return "redirect:/article/detail/" + id;
    }

    // 게시글 삭제
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/article/delete/{id}")
    public String delete(@PathVariable Long id, Principal principal) {
        Article article = articleService.findById(id);
        if (!article.getAuthor().getUsername().equals(principal.getName())) {
            return "redirect:/article/detail/" + id;
        }
        articleService.delete(id);
        return "redirect:/article/list";
    }
}