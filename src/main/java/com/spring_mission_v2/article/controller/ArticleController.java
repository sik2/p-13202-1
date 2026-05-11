package com.spring_mission_v2.article.controller;

import com.spring_mission_v2.article.entity.Article;
import com.spring_mission_v2.article.service.ArticleService;
import com.spring_mission_v2.global.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/")
    public String home() {
        return "redirect:/article/list";
    }

    @GetMapping("/article/list")
    public String list(@RequestParam(value="keyword", defaultValue="")String keyword, Model model) {


        List<Article> articleList = keyword.isBlank() ? articleService.findAll() : articleService.findByKeyword(keyword);

        model.addAttribute("articleList", articleList);
        model.addAttribute("keyword", keyword);

        return "/article/article_list";
    }

    @GetMapping("/article/create")
    public String createForm() {
        return "/article/article_create";
    }

    @PostMapping("/article/write")
    public String create(@RequestParam("content")String content,
                         @RequestParam("author") String author,
                         @AuthenticationPrincipal CustomUserDetails userDetails) {
        articleService.create(content,author, userDetails.getMember());
        return "redirect:/article/list";
    }

    @GetMapping("/article/detail/{id}")
    public String detail(@PathVariable long id, Model model) {

        Article article = articleService.findById(id);

        model.addAttribute("article", article);

        return "/article/article_detail";
    }

    @GetMapping("/article/modify/{id}")
    public String modifiedForm(@PathVariable long id, Model model) {

        Article article = articleService.findById(id);

        model.addAttribute("article", article);

        return "/article/article_modify";
    }

    @PostMapping("/article/update/{id}")
    public String modify(@AuthenticationPrincipal CustomUserDetails userDetails,
                         @PathVariable long id,
                         @RequestParam("content") String content,
                         @RequestParam("author") String author) {

        Article article = articleService.findById(id);
        articleService.update(article, content, author, userDetails.getMember());
        return "redirect:/article/detail/%d".formatted(id);
    }

    @PostMapping("/article/delete/{id}")
    public String delete(@AuthenticationPrincipal CustomUserDetails userDetails,
                         @PathVariable long id) {
        Article article = articleService.findById(id);

        articleService.delete(article, userDetails.getMember());

        return "redirect:/article/list";
    }




}
